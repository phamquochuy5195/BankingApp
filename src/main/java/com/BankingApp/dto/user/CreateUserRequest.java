package com.BankingApp.dto.user;


import com.BankingApp.enums.UserStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateUserRequest {

    @NotBlank(message = "Full name is required")
    @Size(min = 2, max = 100)
    @Pattern(
            regexp = "^[\\p{L} .'-]+$",
            message = "Full name contains invalid character"
    )
    private String fullName;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    @Pattern(
            regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",
            message = "Email contains invalid character"
    )
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^\\+[1-9]\\d{1,14}$",
            message = "Phone number is invalid format"
    )
    private String phoneNumber;

    @NotBlank(message = "User status is required")
    private UserStatus status;

    @NotBlank(message = "Created location is required")
    @Size(max = 255)
    private String createdLocation;

}
