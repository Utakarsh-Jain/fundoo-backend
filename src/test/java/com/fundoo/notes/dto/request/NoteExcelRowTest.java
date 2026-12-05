package com.fundoo.notes.dto.request;
import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : NoteExcelRowTest
 * Description : Verifies NoteExcelRow record stores imported row data.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class NoteExcelRowTest {
    // Stores constructor values.
    @Test void shouldStoreValues(){ NoteExcelRow row=new NoteExcelRow("T","D"); assertEquals("T", row.title()); assertEquals("D", row.description()); }
    /* Handles null description. */
    @Test void shouldAllowNullDescription(){ NoteExcelRow row=new NoteExcelRow("T",null); assertNull(row.description()); }
    // Equality for same values.
    @Test void shouldMatchEqualRows(){ NoteExcelRow a=new NoteExcelRow("T","D"); NoteExcelRow b=new NoteExcelRow("T","D"); assertEquals(a,b); assertEquals(a.hashCode(), b.hashCode()); }
    /* Inequality for different values. */
    @Test void shouldNotMatchDifferentRows(){ assertNotEquals(new NoteExcelRow("A","D"), new NoteExcelRow("B","D")); }
    // Stores title.
    @Test void shouldReturnTitle(){ assertEquals("Hello", new NoteExcelRow("Hello","x").title()); } // inline
}