package com.BankingApp.service;

import com.BankingApp.dto.authUser.AuthUserResponse;
import com.BankingApp.dto.authUser.ChangePasswordRequest;
import com.BankingApp.dto.authUser.CreateAuthUserRequest;
import com.BankingApp.dto.authUser.UpdateAuthUserRequest;
import com.BankingApp.entities.AuthUser;

import java.util.List;
import java.util.Optional;

public interface AuthUserService {
    AuthUserResponse createAuthUser(CreateAuthUserRequest request);

    AuthUserResponse getAuthUserById(Long id);

    List<AuthUserResponse> getAllAuthUser();

    AuthUserResponse updateAuthUser(Long id, UpdateAuthUserRequest request);

    void deleteAuthUser(Long id);

    void changePassword(Long id, ChangePasswordRequest request);

}
