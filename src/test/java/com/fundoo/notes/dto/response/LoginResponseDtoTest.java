package com.fundoo.notes.dto.response;

/*
 * Class Name  : LoginResponseDtoTest
 * Description : Tests LoginResponseDto behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class LoginResponseDtoTest {

    // Verifies initializes fields via parameterized constructor.
    @Test
    void initializesFieldsViaParameterizedConstructor() {
        LoginResponseDto dto = new LoginResponseDto("jwt-token", "Login successful");
        assertEquals("jwt-token", dto.getToken());
        assertEquals("Login successful", dto.getMessage());
    }

    // Verifies defaults to null with no arg constructor.
    @Test
    void defaultsToNullWithNoArgConstructor() {
        LoginResponseDto empty = new LoginResponseDto();
        assertNull(empty.getToken());
        assertNull(empty.getMessage());
    }

    // Verifies updates token via setter.
    @Test
    void updatesTokenViaSetter() {
        LoginResponseDto dto = new LoginResponseDto();
        dto.setToken("new-token");
        assertEquals("new-token", dto.getToken());
    }

    // Verifies updates message via setter.
    @Test
    void updatesMessageViaSetter() {
        LoginResponseDto dto = new LoginResponseDto();
        dto.setMessage("Ok");
        assertEquals("Ok", dto.getMessage());
    }

    // Verifies overwrites token and message.
    @Test
    void overwritesTokenAndMessage() {
        LoginResponseDto dto = new LoginResponseDto("t1", "m1");
        dto.setToken("t2");
        dto.setMessage("m2");
        assertEquals("t2", dto.getToken());
        assertEquals("m2", dto.getMessage());
    }
}

