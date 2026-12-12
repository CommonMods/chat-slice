package org.commonmods.chatslice;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.ChatVisiblity;
import org.commonmods.chatslice.ChatDocument.Range;
import org.commonmods.chatslice.mixin.ChatAccess;

/** Per-screen state. The original input box and its draft never contain the search query. */
public final class ChatSession {
    private final Minecraft client = Minecraft.getInstance();
    private final ChatScreen screen;
    private final EditBox input;
    private final Selection selection = new Selection();
    private ChatRows rows;
    private EditBox query;
    private List<Range> matches = List.of();
    private int match;
    private int fieldEnd;
    private int saveX;
    private int deleteX;
    private String status;
    private long statusUntil;
    private boolean deleting;
    private static CompletableFuture<String> pending;

    public ChatSession(ChatScreen screen, EditBox input) {
        this.screen = screen;
        this.input = input;
    }

    public boolean searching() { return query != null; }

    private boolean available() {
        return input != null && client.options.chatVisibility().get() != ChatVisiblity.HIDDEN;
    }

    private void snapshot() {
        var access = (ChatAccess) ClientBridge.chat(client);
        if (rows != null && rows.isCurrent(access)) return;
        selection.clear();
        rows = new ChatRows(access);
        if (searching()) find(query.getValue());
    }

    public void select(double x, double y, boolean handled) {
        selection.clear();
        if (handled || searching() || !available() || y > screen.height - 40) {
            if (!searching()) rows = null;
            return;
        }
        snapshot();
        selection.begin(client, rows, screen.height, x, y);
    }

    private void openSearch() {
        snapshot();
        int right = Math.min(screen.width - 3, 410);
        deleteX = right - buttonWidth("delete", "confirm");
        saveX = deleteX - buttonWidth("save", "save") - 2;
        fieldEnd = Math.max(48, saveX - 64);
        Component label = message("find");
        query = new EditBox(client.font, 3, screen.height - 39, fieldEnd - 3, 18, label);
        query.setMaxLength(128);
        query.setHint(label);
        query.setResponder(this::find);
        selection.clear();
        input.setCanLoseFocus(true);
        screen.setFocused(query);
    }

    private int buttonWidth(String primary, String alternate) {
        return Math.max(client.font.width(message(primary)), client.font.width(message(alternate))) + 12;
    }

    private void closeSearch() {
        screen.setFocused(input);
        input.setCanLoseFocus(false);
        query = null;
        rows = null;
        status = null;
        deleting = false;
        matches = List.of();
    }

    private void find(String text) {
        matches = rows.document.find(text);
        match = matches.size() - 1;
        reveal();
    }

    private void reveal() {
        if (matches.isEmpty()) return;
        var chat = ClientBridge.chat(client);
        int position = rows.document.lineAt(matches.get(match).start());
        int target = Math.max(0, position - chat.getLinesPerPage() / 2);
        chat.scrollChat(target - ((ChatAccess) chat).chatSlice$scroll());
    }

    public boolean key(int key, boolean shortcut, boolean shift, Consumer<EditBox> forward) {
        if (!available()) return false;
        if (shortcut && key == Keys.F) {
            if (searching()) closeSearch();
            else openSearch();
            return true;
        }
        if (searching()) {
            switch (key) {
                case Keys.ESCAPE -> closeSearch();
                case Keys.ENTER, Keys.KP_ENTER, Keys.UP, Keys.DOWN -> {
                    if (!matches.isEmpty()) {
                        int direction = key == Keys.DOWN || (shift && key != Keys.UP) ? 1 : -1;
                        match = Math.floorMod(match + direction, matches.size());
                        reveal();
                    }
                }
                default -> {
                    if (shortcut && shift && key == Keys.S) saveOrDelete(false);
                    else if (shortcut && shift && key == Keys.DELETE) saveOrDelete(true);
                    else forward.accept(query);
                }
            }
            return true;
        }
        if (rows == null) return false;
        if (shortcut && key == Keys.C) {
            snapshot();
            Range range = selection.range();
            if (range != null && !range.isEmpty()) {
                client.keyboardHandler.setClipboard(rows.document.slice(range));
                return true;
            }
        } else if (key != Keys.LEFT_CONTROL && key != Keys.RIGHT_CONTROL
                && key != Keys.LEFT_SUPER && key != Keys.RIGHT_SUPER) {
            selection.clear();
            rows = null;
        }
        return false;
    }

    public boolean click(double x, double y, Consumer<EditBox> forward) {
        if (!searching()) return false;
        if (y >= screen.height - 39 && y < screen.height - 21 && x >= 3 && x < Math.min(screen.width - 3, 410)) {
            if (x >= deleteX) saveOrDelete(true);
            else if (x >= saveX) saveOrDelete(false);
            else if (x < fieldEnd) forward.accept(query);
            return true;
        }
        closeSearch();
        return false;
    }

    private void saveOrDelete(boolean remove) {
        if (pending != null) return;
        if (remove && (!deleting || System.nanoTime() >= statusUntil)) {
            deleting = true;
            statusUntil = System.nanoTime() + 4_000_000_000L;
            return;
        }
        deleting = false;
        snapshot();
        String text = rows.document.text();
        HistorySnapshot file = new HistorySnapshot(client.gameDirectory.toPath());
        pending = CompletableFuture.supplyAsync(() -> {
            try {
                if (remove) return file.delete() ? "deleted" : "missing";
                file.save(text);
                return "saved";
            } catch (IOException | SecurityException failure) {
                return "failed";
            }
        });
    }

    public void draw(View view, int x, int y) {
        if (rows == null || !available()) return;
        snapshot();
        Range current = matches.isEmpty() ? null : matches.get(match);
        selection.draw(client, rows, screen.height, x, y, view, current);
        if (!searching()) return;
        long now = System.nanoTime();
        if (pending != null && pending.isDone()) {
            status = pending.isCompletedExceptionally() ? "failed" : pending.getNow("failed");
            statusUntil = now + 2_000_000_000L;
            pending = null;
        }
        if (now >= statusUntil) {
            status = null;
            deleting = false;
        }
        int top = screen.height - 39;
        view.field(query);
        view.fill(fieldEnd, top, saveX, top + 18, 0xCC000000);
        String count = matches.isEmpty() ? "0" : (matches.size() - match) + "/" + matches.size();
        view.text(count, fieldEnd + 3, top + 5, 0xFFFFFFFF);
        drawAction(view, x, y, saveX, deleteX - 2, "save");
        drawAction(view, x, y, deleteX, Math.min(screen.width - 3, 410), deleting ? "confirm" : "delete");
        if (status != null) {
            String result = message(status).getString();
            view.fill(3, top - 13, 9 + client.font.width(result), top - 1, 0xCC000000);
            view.text(result, 6, top - 11, "failed".equals(status) ? 0xFFFF8888 : 0xFFFFFFFF);
        }
    }

    private void drawAction(View view, int x, int y, int left, int right, String action) {
        int top = screen.height - 39;
        boolean hover = x >= left && x < right && y >= top && y < top + 18;
        String label = message(action).getString();
        view.fill(left, top, right, top + 18, hover ? 0xFF606060 : 0xEE303030);
        view.text(label, (left + right - client.font.width(label)) / 2, top + 5,
                "confirm".equals(action) ? 0xFFFF8888 : 0xFFFFFFFF);
    }

    private static Component message(String name) {
        return Component.translatable("chat_slice." + name);
    }
}
