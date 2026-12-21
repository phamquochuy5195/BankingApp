package com.BankingApp.service.validation;

import com.BankingApp.dto.authUser.CreateAuthUserRequest;
import com.BankingApp.exceptions.BusinessException;
import com.BankingApp.repository.AuthUserRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AuthUserValidation {

    private final AuthUserRepository authUserRepository;

    public void validateCreateAuthUser(CreateAuthUserRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null");
        }

        validateUsernameUnique(request.getUsername());
    }

    public void validateUpdateUsername(String username) {
        validateUsernameUnique(username);
    }

    private void validateUsernameUnique(String username) {
        if(authUserRepository.existsByUsername(username)) {
            throw new BusinessException("Username already exists");
        }
    }

}
