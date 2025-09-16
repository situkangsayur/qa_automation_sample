package com.carbon.carbonbackend.registerservice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull; // Added import
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never; // Added import
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;

import com.carbon.carbonbackend.model.Register;
import com.carbon.carbonbackend.repository.RegisterRepository;

class RegisterServiceImplTest {

    @Mock
    private RegisterRepository registerRepository;

    @InjectMocks
    private RegisterServiceImpl registerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegisterUser_Success() {
        Register register = new Register("Test User", "test@example.com", "password123");
        when(registerRepository.findByEmail(register.getEmail())).thenReturn(null);
        when(registerRepository.save(any(Register.class))).thenReturn(register);

        Register result = registerService.registerUser(register);

        assertNotNull(result);
        assertEquals("test@example.com", result.getEmail());
        verify(registerRepository, times(1)).findByEmail(register.getEmail());
        verify(registerRepository, times(1)).save(any(Register.class));
    }

    @Test
    void testRegisterUser_UserAlreadyExists() {
        Register existingRegister = new Register("Existing User", "test@example.com", "password123");
        Register newRegister = new Register("New User", "test@example.com", "newpassword");

        when(registerRepository.findByEmail(newRegister.getEmail())).thenReturn(existingRegister);

        Register result = registerService.registerUser(newRegister);

        assertNull(result);
        verify(registerRepository, times(1)).findByEmail(newRegister.getEmail());
        verify(registerRepository, never()).save(any(Register.class));
    }

    @Test
    void testRegisterUser_InvalidEmailFormat() {
        Register register = new Register("Test User", "invalid-email", "password123");

        Register result = registerService.registerUser(register);

        assertNull(result);
        verify(registerRepository, never()).findByEmail(any(String.class));
        verify(registerRepository, never()).save(any(Register.class));
    }

    @Test
    void testRegisterUser_PasswordTooShort() {
        Register register = new Register("Test User", "test@example.com", "short"); // Assuming min length > 5

        Register result = registerService.registerUser(register);

        assertNull(result);
        verify(registerRepository, never()).findByEmail(any(String.class));
        verify(registerRepository, never()).save(any(Register.class));
    }

    @Test
    void testRegisterUser_EmptyUsername() {
        Register register = new Register("", "test@example.com", "password123");

        Register result = registerService.registerUser(register);

        assertNull(result);
        verify(registerRepository, never()).findByEmail(any(String.class));
        verify(registerRepository, never()).save(any(Register.class));
    }

    @Test
    void testRegisterUser_EmptyEmail() {
        Register register = new Register("Test User", "", "password123");

        Register result = registerService.registerUser(register);

        assertNull(result);
        verify(registerRepository, never()).findByEmail(any(String.class));
        verify(registerRepository, never()).save(any(Register.class));
    }

    @Test
    void testRegisterUser_EmptyPassword() {
        Register register = new Register("Test User", "test@example.com", "");

        Register result = registerService.registerUser(register);

        assertNull(result);
        verify(registerRepository, never()).findByEmail(any(String.class));
        verify(registerRepository, never()).save(any(Register.class));
    }
}