package com.BankingApp.service.impl;

import com.BankingApp.dto.authUser.AuthUserResponse;
import com.BankingApp.dto.authUser.ChangePasswordRequest;
import com.BankingApp.dto.authUser.CreateAuthUserRequest;
import com.BankingApp.dto.authUser.UpdateAuthUserRequest;
import com.BankingApp.entities.AuthUser;
import com.BankingApp.mapper.AuthUserMapper;
import com.BankingApp.repository.AuthUserRepository;
import com.BankingApp.service.AuthUserService;
import com.BankingApp.service.validation.AuthUserValidation;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthUserServiceImpl implements AuthUserService {

    private final AuthUserRepository authUserRepository;
    private final AuthUserMapper authUserMapper;
    private final AuthUserValidation authUserValidation;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthUserResponse createAuthUser(CreateAuthUserRequest request) {

        authUserValidation.validateCreateAuthUser(request);

        AuthUser authUser = authUserMapper.toEntity(request);

        authUser.setPassword(
                passwordEncoder.encode(authUser.getPassword())
        );

        AuthUser saved = authUserRepository.save(authUser);

        return authUserMapper.toResponse(saved);
    }

    @Override
    public AuthUserResponse getAuthUserById(Long id) {
        Optional<AuthUser> optional = authUserRepository.findById(id);

        if (optional.isPresent()) {
            AuthUser authUser = optional.get();
            return authUserMapper.toResponse(authUser);
        } else {
            throw new RuntimeException("Auth user not found");
        }

    }

    @Override
    public List<AuthUserResponse> getAllAuthUser() {

        List<AuthUser> authUserList = authUserRepository.findAll();

        List<AuthUserResponse> responseList = new ArrayList<>();

        for(AuthUser authUser : authUserList) {
            responseList.add(authUserMapper.toResponse(authUser));
        }

        return responseList;

    }

    @Override
    public AuthUserResponse updateAuthUser(Long id, UpdateAuthUserRequest request) {
        Optional<AuthUser> optional = authUserRepository.findById(id);

        if (optional.isPresent()) {
            AuthUser authUser = optional.get();

            if (request.getUsername() != null && !request.getUsername().equals(authUser.getUsername())) {
                authUserValidation.validateUpdateUsername(request.getUsername());
                authUser.setUsername(request.getUsername());
            }

            AuthUser saveAuthUser = authUserRepository.save(authUser);

            return authUserMapper.toResponse(saveAuthUser);

        } else {
            throw new RuntimeException("Auth user not found");
        }

    }

    @Override
    public void deleteAuthUser(Long id) {
        authUserRepository.deleteById(id);
    }

    @Override
    public void changePassword(Long id, ChangePasswordRequest request) {
        AuthUser authUser = authUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Auth user not found"));

        if (!passwordEncoder.matches(request.getOldPassword(), authUser.getPassword())) {
            throw new RuntimeException("Old password is incorrect");
        }

        authUser.setPassword(passwordEncoder.encode(request.getNewPassword()));

        authUserRepository.save(authUser);

    }

}
