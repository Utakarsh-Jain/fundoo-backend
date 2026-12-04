package com.fundoo.notes.dto.request;

/*
 * Class Name  : NoteExcelRowTest
 * Description : Tests NoteExcelRow behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NoteExcelRowTest {

    // Verifies exposes title and description.
    @Test
    void exposesTitleAndDescription() {
        NoteExcelRow row = new NoteExcelRow("Shopping List", "Milk and Bread");

        assertEquals("Shopping List", row.title());
        assertEquals("Milk and Bread", row.description());
    }

    // Verifies supports value equality for matching rows.
    @Test
    void supportsValueEqualityForMatchingRows() {
        NoteExcelRow r1 = new NoteExcelRow("Title", "Desc");
        NoteExcelRow r2 = new NoteExcelRow("Title", "Desc");

        assertEquals(r1, r2);
        assertEquals(r1.hashCode(), r2.hashCode());
    }

    // Verifies distinguishes rows with different titles.
    @Test
    void distinguishesRowsWithDifferentTitles() {
        NoteExcelRow r1 = new NoteExcelRow("Title A", "Desc");
        NoteExcelRow r2 = new NoteExcelRow("Title B", "Desc");

        assertNotEquals(r1, r2);
    }

    // Verifies allows null fields in record.
    @Test
    void allowsNullFieldsInRecord() {
        NoteExcelRow row = new NoteExcelRow(null, null);

        assertNull(row.title());
        assertNull(row.description());
    }

    // Verifies is java record and formats to string.
    @Test
    void isJavaRecordAndFormatsToString() {
        NoteExcelRow row = new NoteExcelRow("Notes", "Content");

        assertTrue(NoteExcelRow.class.isRecord());
        assertTrue(row.toString().contains("Notes"));
    }
}

