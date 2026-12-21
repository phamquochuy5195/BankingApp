package com.BankingApp.dto.authUser;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class AuthUserResponse {

    private Long id;
    private String username;
    private String password;
    private Long userId;
    private LocalDateTime lastLogin;
}
