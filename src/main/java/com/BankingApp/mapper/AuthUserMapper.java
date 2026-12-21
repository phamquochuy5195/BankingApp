package com.BankingApp.mapper;

import com.BankingApp.dto.authUser.AuthUserResponse;
import com.BankingApp.dto.authUser.CreateAuthUserRequest;
import com.BankingApp.entities.AuthUser;
import org.springframework.stereotype.Component;

@Component
public class AuthUserMapper {

    public AuthUser toEntity(CreateAuthUserRequest request) {
        return  AuthUser.builder()
                .username(request.getUsername())
                .password(request.getPassword())
                .build();
    }

    public AuthUserResponse toResponse(AuthUser authUser) {
        return AuthUserResponse.builder()
                .id(authUser.getId())
                .username(authUser.getUsername())
                .userId(authUser.getUserId())
                .lastLogin(authUser.getLastLogin())
                .build();
    }

}
