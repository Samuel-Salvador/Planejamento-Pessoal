package com.planejamentopessoal.app.domains.alias;

import com.planejamentopessoal.app.domains.alias.dto.CompanyAliasCreationDTO;
import com.planejamentopessoal.app.domains.alias.dto.CompanyAliasUpdateDTO;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = "id")
@Table(name = "company_aliases")
@Entity
public class CompanyAlias {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "raw_name", nullable = false)
    private String rawName;

    @Column(name = "display_name", nullable = false)
    private String displayName;

    public CompanyAlias(CompanyAliasCreationDTO dto) {
        this.userId = dto.userId();
        this.rawName = dto.rawName().trim();
        this.displayName = dto.displayName().trim();
    }

    public void update(CompanyAliasUpdateDTO dto) {
        this.rawName = dto.rawName().trim();
        this.displayName = dto.displayName().trim();
    }
}
