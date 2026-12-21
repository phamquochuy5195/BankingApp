package com.BankingApp.controller;

import com.BankingApp.dto.authUser.AuthUserResponse;
import com.BankingApp.dto.authUser.CreateAuthUserRequest;
import com.BankingApp.dto.authUser.UpdateAuthUserRequest;
import com.BankingApp.dto.user.UpdateUserRequest;
import com.BankingApp.service.AuthUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class AuthUserController {

    private final AuthUserService authUserService;

    @PostMapping
    public ResponseEntity<AuthUserResponse> createAuthUser(@Valid @RequestBody CreateAuthUserRequest request) {
        return ResponseEntity.ok(authUserService.createAuthUser(request));
    }

    @GetMapping
    public ResponseEntity<AuthUserResponse> getAuthUserById(@PathVariable Long id) {
        return ResponseEntity.ok(authUserService.getAuthUserById(id));
    }

    @GetMapping
    public ResponseEntity<List<AuthUserResponse>> getAllAuthUser() {
        return ResponseEntity.ok(authUserService.getAllAuthUser());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthUserResponse> updateAuthUser(@PathVariable Long id, @Valid @RequestBody UpdateAuthUserRequest request) {
        return ResponseEntity.ok(authUserService.updateAuthUser(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<AuthUserResponse> deleteAuthUser(@PathVariable Long id) {
        authUserService.deleteAuthUser(id);
        return ResponseEntity.noContent().build();
    }

}
