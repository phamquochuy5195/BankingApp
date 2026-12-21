package com.BankingApp.mapper;

import com.BankingApp.dto.user.CreateUserRequest;
import com.BankingApp.dto.user.UserResponse;
import com.BankingApp.entities.Users;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public Users toEntity(CreateUserRequest request) {
        return Users.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .build();
    }

    public UserResponse toResponse(Users users) {
        return UserResponse.builder()
                .id(users.getId())
                .fullName(users.getFullName())
                .email(users.getEmail())
                .phoneNumber(users.getPhoneNumber())
                .status(users.getStatus())
                .createdTime(users.getCreatedTime())
                .createdLocation(users.getCreatedLocation())
                .build();
    }

}
