package com.planejamentopessoal.app.domains.transaction.dto;

public record TransactionUpdateDTO(
        String description,
        String company,
        String category
) {
}
