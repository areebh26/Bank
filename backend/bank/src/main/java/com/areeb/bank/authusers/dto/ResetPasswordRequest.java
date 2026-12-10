package com.areeb.bank.authusers.dto;

import lombok.Data;

@Data
public class ResetPasswordRequest {

    private String code;
    private String newPassword;
}
