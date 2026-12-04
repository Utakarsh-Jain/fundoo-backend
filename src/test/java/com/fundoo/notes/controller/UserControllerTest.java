
package com.fundoo.notes.controller;

import com.fundoo.notes.dto.request.LoginRequestDto;
import com.fundoo.notes.dto.request.UserRegisterRequestDto;
import com.fundoo.notes.dto.response.LoginResponseDto;
import com.fundoo.notes.dto.response.UserProfileResponseDto;
import com.fundoo.notes.dto.response.UserResponseDto;
import com.fundoo.notes.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/*
 * Class Name  : UserControllerTest
 * Description : Tests REST controller responses for registration
 *               and login operations.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    // Verifies should return created when registration succeeds.
    @Test
    void shouldReturnCreatedWhenRegistrationSucceeds() {

        UserRegisterRequestDto request = new UserRegisterRequestDto();

        UserResponseDto response =
                new UserResponseDto(
                        1L, "Utakarsh", "utakarsh@example.com"
                );

        when(userService.register(request)).thenReturn(response);

        ResponseEntity<UserResponseDto> result =
                userController.register(request);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertNotNull(result.getBody());
        assertEquals(1L, result.getBody().getId());
    }

    // Verifies should return ok when login succeeds.
    @Test
    void shouldReturnOkWhenLoginSucceeds() {

        LoginRequestDto request = new LoginRequestDto();

        LoginResponseDto response =
                new LoginResponseDto(
                        "sample.jwt.token", "Login successful"
                );

        when(userService.login(request)).thenReturn(response);

        ResponseEntity<LoginResponseDto> result =
                userController.login(request);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertNotNull(result.getBody());
        assertEquals("sample.jwt.token", result.getBody().getToken());
    }

    // Verifies should return ok when profile fetched.
    @Test
    void shouldReturnOkWhenProfileFetched() {

        String token = "Bearer sample.jwt.token";

        UserProfileResponseDto response =
                new UserProfileResponseDto(
                        "Utakarsh", "utakarsh@example.com"
                );

        when(userService.getProfile(token)).thenReturn(response);

        ResponseEntity<UserProfileResponseDto> result =
                userController.getProfile(token);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertNotNull(result.getBody());
        assertEquals("Utakarsh", result.getBody().getFirstName());
        assertEquals("utakarsh@example.com", result.getBody().getEmail());
        verify(userService).getProfile(token);
    }

    // Verifies should delegate register request to service.
    @Test
    void shouldDelegateRegisterRequestToService() {
        UserRegisterRequestDto request = new UserRegisterRequestDto();
        request.setFirstName("Utkarsh");
        request.setEmail("utkarsh@example.com");
        request.setPassword("Password123");

        when(userService.register(request))
                .thenReturn(new UserResponseDto(2L, "Utkarsh", "utkarsh@example.com"));

        ResponseEntity<UserResponseDto> result = userController.register(request);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        verify(userService).register(request);
    }

    // Verifies should delegate login request to service.
    @Test
    void shouldDelegateLoginRequestToService() {
        LoginRequestDto request = new LoginRequestDto();
        request.setEmail("utkarsh@example.com");
        request.setPassword("Password123");

        when(userService.login(request))
                .thenReturn(new LoginResponseDto("jwt-token", "Login successful"));

        ResponseEntity<LoginResponseDto> result = userController.login(request);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals("Login successful", result.getBody().getMessage());
        verify(userService).login(request);
    }
}

