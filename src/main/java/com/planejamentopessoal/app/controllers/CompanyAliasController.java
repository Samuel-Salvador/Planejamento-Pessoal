package com.planejamentopessoal.app.controllers;

import com.planejamentopessoal.app.domains.alias.CompanyAlias;
import com.planejamentopessoal.app.domains.alias.CompanyAliasService;
import com.planejamentopessoal.app.domains.alias.dto.CompanyAliasCreationDTO;
import com.planejamentopessoal.app.domains.alias.dto.CompanyAliasDTO;
import com.planejamentopessoal.app.domains.alias.dto.CompanyAliasUpdateDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/company-aliases")
public class CompanyAliasController {

    @Autowired
    private CompanyAliasService service;

    @GetMapping("/{userId}")
    public ResponseEntity<List<CompanyAliasDTO>> findByUserId(@PathVariable Long userId) {
        List<CompanyAliasDTO> list = service.findByUserId(userId).stream()
                .map(CompanyAliasDTO::new)
                .toList();
        return ResponseEntity.ok(list);
    }

    @PostMapping
    public ResponseEntity<CompanyAliasDTO> insert(
            @RequestBody @Valid CompanyAliasCreationDTO dto,
            UriComponentsBuilder uriBuilder
    ) {
        CompanyAlias alias = service.insert(dto);
        URI uri = uriBuilder.path("/company-aliases/{id}").buildAndExpand(alias.getId()).toUri();
        return ResponseEntity.created(uri).body(new CompanyAliasDTO(alias));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompanyAliasDTO> update(
            @PathVariable Long id,
            @RequestBody @Valid CompanyAliasUpdateDTO dto
    ) {
        CompanyAlias alias = service.update(id, dto);
        return ResponseEntity.ok(new CompanyAliasDTO(alias));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
