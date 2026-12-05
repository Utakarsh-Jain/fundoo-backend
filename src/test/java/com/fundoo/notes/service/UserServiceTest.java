package com.fundoo.notes.service;

import com.fundoo.notes.dto.request.LoginRequestDto;
import com.fundoo.notes.dto.request.UserRegisterRequestDto;
import com.fundoo.notes.dto.response.LoginResponseDto;
import com.fundoo.notes.dto.response.UserResponseDto;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : UserServiceTest
 * Description : Verifies UserService contract for register and login.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class UserServiceTest {
    // Confirms contract is an interface.
    @Test void shouldBeAnInterface() { assertTrue(UserService.class.isInterface()); }

    // Ensures register method signature is correct.
    @Test void shouldDeclareRegisterMethod() throws Exception {
        var m = UserService.class.getMethod("register", UserRegisterRequestDto.class);
        assertEquals(UserResponseDto.class, m.getReturnType());
    }

    /* Ensures login method signature is correct. */
    @Test void shouldDeclareLoginMethod() throws Exception {
        var m = UserService.class.getMethod("login", LoginRequestDto.class);
        assertEquals(LoginResponseDto.class, m.getReturnType());
    }

    // Verifies only two methods are declared.
    @Test void shouldDeclareExactlyTwoMethods() {
        assertEquals(2, UserService.class.getDeclaredMethods().length); // inline: focused API
    }

    /* Confirms declared methods are public abstract. */
    @Test void shouldExposePublicAbstractMethods() throws Exception {
        var m = UserService.class.getMethod("register", UserRegisterRequestDto.class);
        assertTrue(Modifier.isPublic(m.getModifiers()));
        assertTrue(Modifier.isAbstract(m.getModifiers()));
    }
}