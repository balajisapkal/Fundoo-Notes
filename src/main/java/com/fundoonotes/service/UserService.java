package com.fundoonotes.service;

import com.fundoonotes.dto.request.ForgotPasswordRequestDto;
import com.fundoonotes.dto.request.LoginRequestDto;
import com.fundoonotes.dto.request.ResetPasswordRequestDto;
import com.fundoonotes.dto.request.UserRegisterRequestDto;
import com.fundoonotes.dto.response.LoginResponseDto;
import com.fundoonotes.dto.response.MessageResponseDto;
import com.fundoonotes.dto.response.UserResponseDto;

/**
 * Service interface for user-related operations.
 */
public interface UserService {

    UserResponseDto register(UserRegisterRequestDto dto);

    LoginResponseDto login(LoginRequestDto dto);

    MessageResponseDto forgotPassword(ForgotPasswordRequestDto dto);

    MessageResponseDto resetPassword(ResetPasswordRequestDto dto);

    MessageResponseDto logout(String token);
}
