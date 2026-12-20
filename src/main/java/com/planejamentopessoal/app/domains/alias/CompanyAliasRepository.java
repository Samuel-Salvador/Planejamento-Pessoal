package com.planejamentopessoal.app.domains.alias;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompanyAliasRepository extends JpaRepository<CompanyAlias, Long> {

    List<CompanyAlias> findByUserIdOrderByDisplayNameAsc(Long userId);

    boolean existsByUserIdAndRawNameIgnoreCase(Long userId, String rawName);

    boolean existsByUserIdAndRawNameIgnoreCaseAndIdNot(Long userId, String rawName, Long id);
}
