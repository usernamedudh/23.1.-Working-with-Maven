package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {

    @Test
    public void testPasswordLength() {
        String pwd = PasswordGenerator.generatePassword(10);
        assertEquals(10, pwd.length());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPasswordZeroLength() {
        PasswordGenerator.generatePassword(0);
    }
}
