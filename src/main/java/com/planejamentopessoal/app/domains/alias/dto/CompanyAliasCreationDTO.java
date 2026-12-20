package com.planejamentopessoal.app.domains.alias.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CompanyAliasCreationDTO(
        @NotNull
        Long userId,
        @NotBlank
        String rawName,
        @NotBlank
        String displayName,
        String defaultCategory
) {
}
