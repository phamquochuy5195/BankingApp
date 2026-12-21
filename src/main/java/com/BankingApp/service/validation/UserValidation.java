package com.BankingApp.service.validation;

import com.BankingApp.dto.user.CreateUserRequest;
import com.BankingApp.entities.Users;
import com.BankingApp.enums.UserStatus;
import com.BankingApp.exceptions.BusinessException;
import com.BankingApp.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.regex.Pattern;

public class UserValidation {

    private final UserRepository userRepository;

    public UserValidation(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void validateCreateUser(CreateUserRequest request) {

        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null");
        }

        validateEmailUnique(request.getEmail());
        validatePhoneNumberUnique(request.getPhoneNumber());

    }

    private void validateEmailUnique(String email) {
        if (userRepository.existsByEmail(email)) {
            throw new BusinessException("Email already exists");
        }
    }

    private void validatePhoneNumberUnique(String phoneNumber) {
        if (userRepository.existsByPhoneNumber(phoneNumber)) {
            throw new BusinessException(("Phone number already exists"));
        }
    }

}
