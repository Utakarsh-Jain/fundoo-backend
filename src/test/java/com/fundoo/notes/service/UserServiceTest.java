package com.fundoo.notes.service;

import com.fundoo.notes.dto.request.LoginRequestDto;
import com.fundoo.notes.dto.request.UserRegisterRequestDto;
import com.fundoo.notes.dto.response.LoginResponseDto;
import com.fundoo.notes.dto.response.UserResponseDto;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : UserServiceTest
 * Description : Verifies the UserService contract by checking
 *               registration and login operations are declared.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class UserServiceTest {

    // Confirms the user business contract is modeled as an interface.
    @Test
    void shouldBeAnInterface() {
        assertTrue(UserService.class.isInterface());
    }

    // Ensures registration accepts a request DTO and returns safe user data.
    @Test
    void shouldDeclareRegisterMethod() throws Exception {
        Method method = UserService.class.getMethod("register", UserRegisterRequestDto.class);

        assertEquals(UserResponseDto.class, method.getReturnType());
    }

    // Ensures login accepts credentials and returns a token response.
    @Test
    void shouldDeclareLoginMethod() throws Exception {
        Method method = UserService.class.getMethod("login", LoginRequestDto.class);

        assertEquals(LoginResponseDto.class, method.getReturnType());
    }

    /* 
     * Verifies the contract exposes only the two supported user
     * operations to keep the service API focused.
     */
    @Test
    void shouldDeclareExactlyTwoMethods() {
        Method[] methods = UserService.class.getDeclaredMethods();

        assertEquals(2, methods.length);
    }

    // Confirms interface methods are public abstract declarations.
    @Test
    void shouldExposePublicAbstractMethods() throws Exception {
        Method register = UserService.class.getMethod("register", UserRegisterRequestDto.class);
        Method login = UserService.class.getMethod("login", LoginRequestDto.class);

        assertTrue(Modifier.isPublic(register.getModifiers()));
        assertTrue(Modifier.isAbstract(register.getModifiers()));
        assertTrue(Modifier.isPublic(login.getModifiers()));
        assertTrue(Modifier.isAbstract(login.getModifiers())); // inline: both are contract methods
    }
}
