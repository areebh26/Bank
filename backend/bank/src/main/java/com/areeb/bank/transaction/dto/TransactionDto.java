package com.areeb.bank.transaction.dto;

import com.areeb.bank.accounts.dto.AccountDto;
import com.areeb.bank.enums.TransactionStatus;
import com.areeb.bank.enums.TransactionType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class TransactionDto {

    private Long id;
    private BigDecimal amount;
    private TransactionType transactionType;
    private LocalDateTime transactionDate;
    private String description;
    private TransactionStatus status;

    @JsonBackReference("account")
    private AccountDto account;

    private String sourceAccount;
    private String destinationAccount;
}
