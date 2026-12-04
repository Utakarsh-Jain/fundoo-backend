package com.fundoo.notes.service;

/*
 * Class Name  : UserServiceTest
 * Description : Tests UserService behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.dto.request.LoginRequestDto;
import com.fundoo.notes.dto.request.UserRegisterRequestDto;
import com.fundoo.notes.dto.response.LoginResponseDto;
import com.fundoo.notes.dto.response.UserProfileResponseDto;
import com.fundoo.notes.dto.response.UserResponseDto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class UserServiceTest {

    // Verifies is interface with three declared methods.
    @Test
    void isInterfaceWithThreeDeclaredMethods() {
        assertTrue(UserService.class.isInterface());
        assertEquals(3, UserService.class.getDeclaredMethods().length);
    }

    // Verifies register contract.
    @Test
    void registerContract() {
        UserService service = mock(UserService.class);
        UserRegisterRequestDto req = new UserRegisterRequestDto();
        UserResponseDto res = new UserResponseDto();
        when(service.register(req)).thenReturn(res);

        assertEquals(res, service.register(req));
    }

    // Verifies login contract.
    @Test
    void loginContract() {
        UserService service = mock(UserService.class);
        LoginRequestDto req = new LoginRequestDto();
        LoginResponseDto res = new LoginResponseDto();
        when(service.login(req)).thenReturn(res);

        assertEquals(res, service.login(req));
    }

    // Verifies get profile contract.
    @Test
    void getProfileContract() {
        UserService service = mock(UserService.class);
        UserProfileResponseDto res = new UserProfileResponseDto();
        when(service.getProfile("token")).thenReturn(res);

        assertEquals(res, service.getProfile("token"));
    }

    // Verifies declares expected method names.
    @Test
    void declaresExpectedMethodNames() throws NoSuchMethodException {
        assertEquals(UserResponseDto.class, UserService.class.getMethod("register", UserRegisterRequestDto.class).getReturnType());
        assertEquals(LoginResponseDto.class, UserService.class.getMethod("login", LoginRequestDto.class).getReturnType());
        assertEquals(UserProfileResponseDto.class, UserService.class.getMethod("getProfile", String.class).getReturnType());
    }
}

