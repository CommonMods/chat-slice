package org.commonmods.chatslice;

import org.commonmods.chatslice.ChatDocument.Range;
import org.commonmods.chatslice.ChatDocument.Row;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class ChatDocumentTest {
    @Test void restoresOnlyTrueWhitespaceAcrossWrappedMessages() {
        var rows = List.of(new Row("世界", true), new Row("こんにちは", false),
                new Row(" baz", true), new Row(" bar", false), new Row("foo", false));
        var doc = new ChatDocument(rows, List.of("こんにちは世界", "foo  bar\nbaz"));
        assertEquals("foo  bar\nbaz\nこんにちは世界", doc.text());
        assertEquals("bar\nbaz\nこん", doc.slice(new Range(doc.line(3).offset(1), doc.line(1).offset(2))));
        assertEquals(1, doc.line(3).column(doc.line(3).start()));
        assertEquals(3, doc.lineAt(doc.line(3).start()));
    }

    @Test void matchesAcrossWrapsWithoutExposingHiddenText() {
        var doc = new ChatDocument(List.of(new Row(" rld", true), new Row("Wo", false)),
                List.of("World"));
        assertEquals(List.of(new Range(0, 5)), doc.find("wORLD"));
        assertEquals("World", doc.slice(doc.word(2, Locale.ENGLISH)));
        var modified = new ChatDocument(List.of(new Row("public", true)), List.of("secret public"));
        assertEquals("public", modified.text());
        assertTrue(modified.find("secret").isEmpty());
        assertTrue(modified.find("").isEmpty());
    }

    @Test void indexesUnicodeAndRepeatedMatchesByOriginalOffsets() {
        var doc = new ChatDocument(List.of(new Row("İ🙌 ABC abc", true)), List.of());
        assertEquals(List.of(new Range(4, 7), new Range(8, 11)), doc.find("abc"));
        assertEquals("🙌", doc.slice(doc.word(1, Locale.ENGLISH)));
        assertEquals("abc", doc.slice(doc.word(11, Locale.ENGLISH)));
    }

    @Test void neverPlacesCaretInsideGraphemes() {
        var pos = new GlyphPositions("a\u0301👨‍💻!", new float[]{0, 6, 6, 6, 12, 12, 12, 18, 22});
        assertEquals(0, pos.columnAt(-1, true));
        assertEquals(2, pos.columnAt(5, true));
        assertEquals(2, pos.columnAt(13, false));
        assertEquals(7, pos.columnAt(13, true));
        assertEquals(8, pos.columnAt(90, true));
    }

    @Test void emptyChatIsSafe() {
        var doc = new ChatDocument(List.of(), List.of());
        assertTrue(doc.find("text").isEmpty());
        assertTrue(doc.word(0, Locale.JAPANESE).isEmpty());
    }
}
