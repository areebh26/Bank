package com.areeb.bank.authusers.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdatePasswordRequest {

    @NotBlank(message = "Password is required")
    private String password;
    @NotBlank(message = "New password is required")
    private String newPassword;
}
