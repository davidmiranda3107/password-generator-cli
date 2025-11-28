package com.david.test;

import com.david.passwordgen.PasswordValidator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    @Test
    void validPasswordPasses() {
        PasswordValidator v = new PasswordValidator(8);
        PasswordValidator.Result res = v.validate("Abcdef1!");
        assertTrue(res.isValid());
    }

    @Test
    void shortPasswordFails() {
        PasswordValidator v = new PasswordValidator(10);
        PasswordValidator.Result res = v.validate("Ab1!");
        assertFalse(res.isValid());
        assertTrue(res.getMessages().stream().anyMatch(m -> m.contains("at least")));
    }

    @Test
    void commonPasswordFails() {
        PasswordValidator v = new PasswordValidator(6);
        PasswordValidator.Result res = v.validate("Password123!");
        assertFalse(res.isValid());
        assertTrue(res.getMessages().stream().anyMatch(m -> m.toLowerCase().contains("common")));
    }
}