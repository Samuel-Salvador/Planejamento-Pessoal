package com.planejamentopessoal.app.domains.alias.dto;

import jakarta.validation.constraints.NotBlank;

public record CompanyAliasUpdateDTO(
        @NotBlank
        String rawName,
        @NotBlank
        String displayName,
        String defaultCategory
) {
}
