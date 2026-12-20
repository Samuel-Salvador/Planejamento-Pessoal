package com.planejamentopessoal.app.domains.alias.dto;

import com.planejamentopessoal.app.domains.alias.CompanyAlias;

public record CompanyAliasDTO(
        Long id,
        Long userId,
        String rawName,
        String displayName,
        String defaultCategory
) {
    public CompanyAliasDTO(CompanyAlias alias) {
        this(alias.getId(), alias.getUserId(), alias.getRawName(), alias.getDisplayName(), alias.getDefaultCategory());
    }
}
