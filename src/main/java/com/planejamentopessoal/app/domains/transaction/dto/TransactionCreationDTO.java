package com.planejamentopessoal.app.domains.transaction.dto;

import com.planejamentopessoal.app.domains.transaction.Transaction;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record TransactionCreationDTO(
        @NotBlank
        String description,

        String company,

        @NotNull
        LocalDate date,
        @NotNull
        Double price,
        @NotNull
        Integer installments,
        String category,

        @NotBlank
        String type,

        @NotBlank
        String group,
        @NotNull
        Long userId

) {

    public TransactionCreationDTO(Transaction transaction){
        this(transaction.getDescription(),transaction.getCompany(),transaction.getDate(),transaction.getPrice(), transaction.getInstallments(), transaction.getCategory(), transaction.getType(), transaction.getGroup(), transaction.getUserId());
    }
}
