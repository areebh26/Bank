package com.areeb.bank.accounts.dto;

import com.areeb.bank.authusers.dto.UserDetail;
import com.areeb.bank.enums.AccountStatus;
import com.areeb.bank.enums.AccountType;
import com.areeb.bank.enums.Currency;
import com.areeb.bank.transaction.dto.TransactionDto;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AccountDto {

    private String accountNumber;
    private AccountType accountType;
    private Currency currency;
    private AccountStatus accountStatus;
    @JsonBackReference
    private UserDetail user;
    @JsonManagedReference("account")
    private List<TransactionDto> transactions;

    private LocalDateTime closedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
