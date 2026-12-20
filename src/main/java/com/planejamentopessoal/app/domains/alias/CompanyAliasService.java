package com.planejamentopessoal.app.domains.alias;

import com.planejamentopessoal.app.domains.alias.dto.CompanyAliasCreationDTO;
import com.planejamentopessoal.app.domains.alias.dto.CompanyAliasUpdateDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyAliasService {

    @Autowired
    private CompanyAliasRepository repository;

    public List<CompanyAlias> findByUserId(Long userId) {
        return repository.findByUserIdOrderByDisplayNameAsc(userId);
    }

    @Transactional
    public CompanyAlias insert(CompanyAliasCreationDTO dto) {
        String normalizedRawName = dto.rawName().trim();
        if (repository.existsByUserIdAndRawNameIgnoreCase(dto.userId(), normalizedRawName)) {
            throw new IllegalArgumentException("Já existe um apelido cadastrado para este nome.");
        }
        CompanyAlias alias = new CompanyAlias(dto);
        return repository.save(alias);
    }

    @Transactional
    public CompanyAlias update(Long id, CompanyAliasUpdateDTO dto) {
        CompanyAlias alias = repository.getReferenceById(id);
        String normalizedRawName = dto.rawName().trim();
        if (repository.existsByUserIdAndRawNameIgnoreCaseAndIdNot(alias.getUserId(), normalizedRawName, id)) {
            throw new IllegalArgumentException("Já existe um apelido cadastrado para este nome.");
        }
        alias.update(dto);
        return alias;
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
