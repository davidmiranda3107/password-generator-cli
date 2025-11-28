package com.david.test;

import com.david.passwordgen.PasswordGenerator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordGeneratorTest {

    PasswordGenerator generator = new PasswordGenerator();

    @Test
    void generatedLengthAndClasses() {
        String pw = generator.generate(12, true, true, true, true);
        assertNotNull(pw);
        assertEquals(12, pw.length());
        assertTrue(pw.matches(".*[A-Z].*"));
        assertTrue(pw.matches(".*[a-z].*"));
        assertTrue(pw.matches(".*\\d.*"));
        assertTrue(pw.matches(".*[!@#$%^&*()\\-_=+\\[\\]{}|;:,.<>?].*"));
    }

    @Test
    void generateMinLengthWhenLessGuaranteed() {
        // If guaranteed classes > length, it will truncate to requested length
        String pw = generator.generate(2, true, true, true, true);
        assertNotNull(pw);
        assertEquals(2, pw.length());
    }
}