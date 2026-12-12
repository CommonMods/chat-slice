package org.commonmods.chatslice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class HistorySnapshotTest {
    @TempDir Path directory;

    @Test void savesOnlyOnRequestAndReplacesPreviousSnapshot() throws IOException {
        var history = new HistorySnapshot(directory);
        Path file = directory.resolve("chat-slice-history.txt");
        assertFalse(Files.exists(file));
        history.save("old message");
        history.save("チャット\n🌎");
        assertEquals("チャット\n🌎", Files.readString(file));
        assertThrows(IOException.class, () -> history.save(""));
        assertEquals("チャット\n🌎", Files.readString(file));
        assertTrue(history.delete());
        assertFalse(history.delete());
    }

    @Test void neverRemovesDirectoryInPlaceOfAFile() throws IOException {
        var history = new HistorySnapshot(directory);
        Path file = Files.createDirectory(directory.resolve("chat-slice-history.txt"));
        assertThrows(IOException.class, () -> history.save("example"));
        assertThrows(IOException.class, history::delete);
        assertTrue(Files.isDirectory(file));
    }
}
