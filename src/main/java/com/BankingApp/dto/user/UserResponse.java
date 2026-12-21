package com.BankingApp.dto.user;

import com.BankingApp.enums.UserStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class UserResponse {

    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private UserStatus status;
    private LocalDateTime createdTime;
    private String createdLocation;

}
