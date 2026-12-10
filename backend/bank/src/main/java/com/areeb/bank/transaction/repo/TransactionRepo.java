package com.areeb.bank.transaction.repo;

import com.areeb.bank.transaction.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepo extends JpaRepository<Transaction, Long> {

    Page<Transaction> findByAccountNumber(String accountNumber, Pageable pageable);

    List<Transaction> findByAccountNumber(String accountNumber);
}
