package org.commonmods.chatslice;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/** Only the user's explicit Save action creates a file. Keep one replaceable snapshot per instance. */
public final class HistorySnapshot {
    private final Path file;

    public HistorySnapshot(Path gameDirectory) {
        this.file = gameDirectory.resolve("chat-slice-history.txt");
    }

    public void save(String text) throws IOException {
        if (text.isEmpty()) throw new IOException("Nothing to save");
        if (Files.exists(file, LinkOption.NOFOLLOW_LINKS)
                && !Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS)) {
            throw new IOException("Unsafe history destination");
        }
        Path temporary = Files.createTempFile(file.getParent(), ".chat-slice-", ".tmp");
        try {
            Files.writeString(temporary, text, StandardCharsets.UTF_8);
            try {
                Files.move(temporary, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException unsupported) {
                Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporary);
        }
    }

    public boolean delete() throws IOException {
        if (!Files.exists(file, LinkOption.NOFOLLOW_LINKS)) return false;
        if (!Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS)) throw new IOException("Unsafe history file");
        return Files.deleteIfExists(file);
    }
}
