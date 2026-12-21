package com.BankingApp.service.impl;

import com.BankingApp.dto.user.CreateUserRequest;
import com.BankingApp.dto.user.UpdateUserRequest;
import com.BankingApp.dto.user.UserResponse;
import com.BankingApp.entities.Users;
import com.BankingApp.enums.UserStatus;
import com.BankingApp.mapper.UserMapper;
import com.BankingApp.repository.UserRepository;
import com.BankingApp.service.UserService;
import com.BankingApp.service.validation.UserValidation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.BankingApp.service.UserService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final UserValidation userValidation;

    @Override
    public UserResponse createUser(CreateUserRequest request) {

        userValidation.validateCreateUser(request);

        Users users = userMapper.toEntity(request);

        users.setStatus(UserStatus.ACTIVE);
        users.setCreatedTime(LocalDateTime.now());

        return userMapper.toResponse(userRepository.save(users));
    }

    @Override
    public UserResponse getUserById(Long id) {

        Optional<Users> optional = userRepository.findById(id);

        if (optional.isPresent()) {
            Users users = optional.get();
            return userMapper.toResponse(users);

        } else {
            throw new RuntimeException("User not found");
        }

    }

    @Override
    public List<UserResponse> getAllUsers() {

        List<Users> usersList = userRepository.findAll();

        List<UserResponse> responseList = new ArrayList<>();

        for(Users users : usersList) {
            responseList.add(userMapper.toResponse(users));
        }

        return responseList;

    }

    @Override
    public UserResponse updateUser(Long id, UpdateUserRequest request) {

        Optional<Users> optional = userRepository.findById(id);

        if (optional.isPresent()) {
            Users users = optional.get();

            if (request.getFullName() != null) {
                users.setFullName(request.getFullName());
            }

            if (request.getPhoneNumber() != null) {
                users.setPhoneNumber(request.getPhoneNumber());
            }

            Users saveUsers = userRepository.save(users);

            return userMapper.toResponse(saveUsers);

        } else {
            throw new RuntimeException("User not found");
        }

    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

}
