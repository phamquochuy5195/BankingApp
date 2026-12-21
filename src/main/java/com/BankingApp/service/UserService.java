package com.BankingApp.service;

import com.BankingApp.dto.user.CreateUserRequest;
import com.BankingApp.dto.user.UpdateUserRequest;
import com.BankingApp.dto.user.UserResponse;
import com.BankingApp.entities.Users;

import java.util.List;
import java.util.Optional;

public interface UserService {
    UserResponse createUser(CreateUserRequest request);

    UserResponse getUserById(Long id);

    List<UserResponse> getAllUsers();

    UserResponse updateUser(Long id, UpdateUserRequest request);

    void deleteUser(Long id);

}
