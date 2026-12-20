package com.planejamentopessoal.app.domains.transaction;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.planejamentopessoal.app.domains.transaction.dto.TransactionCreationDTO;
import com.planejamentopessoal.app.domains.transaction.dto.TransactionDTO;
import com.planejamentopessoal.app.domains.transaction.dto.TransactionUpdateDTO;
import com.planejamentopessoal.app.domains.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = "id")
@Table(name="transactions")
@Entity
public class Transaction{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String description;
	private String company;
	
	private LocalDate date;
	private Double price;
	private Integer installments;
	private String category;
	private String type;

	@Column(name="group_name")
	private String group;
	
	private Integer currentInstallment;

    private Long userId;

    public Transaction(TransactionCreationDTO transactionDTO){
        this.description = transactionDTO.description();
        this.company = (transactionDTO.company() == null || transactionDTO.company().isBlank()) ? null : transactionDTO.company().trim();
        this.date = transactionDTO.date();
        this.price = transactionDTO.price();
        this.installments = transactionDTO.installments();
        this.category = (transactionDTO.category() == null || transactionDTO.category().isBlank()) ? "Sem categoria" : transactionDTO.category();
        this.type = transactionDTO.type();
        this.group = transactionDTO.group();
        this.userId = transactionDTO.userId();
    }

    public static List<Transaction> generateInstallments(TransactionCreationDTO transactionDTO){
        List<Transaction> transactionList = new ArrayList<>();
        String category = (transactionDTO.category() == null || transactionDTO.category().isBlank()) ? "Sem categoria" : transactionDTO.category();
        String company = (transactionDTO.company() == null || transactionDTO.company().isBlank()) ? null : transactionDTO.company().trim();

        for(int i = 1 ; i <= transactionDTO.installments() ; i++) {
            Transaction installment = new Transaction(
                    null,
                    transactionDTO.description(),
                    company,
                    transactionDTO.date().plusMonths(i-1),
                    transactionDTO.price() / transactionDTO.installments(),
                    transactionDTO.installments(),
                    category,
                    transactionDTO.type(),
                    transactionDTO.group(),
                    i,
                    transactionDTO.userId()
            );
            transactionList.add(installment);

        }
        return transactionList;
    }

    public void update(TransactionUpdateDTO dto) {
        if (dto.description() != null && !dto.description().isBlank()) {
            this.description = dto.description().trim();
        }
        if (dto.company() != null) {
            this.company = dto.company().isBlank() ? null : dto.company().trim();
        }
        if (dto.category() != null) {
            this.category = dto.category().isBlank() ? "Sem categoria" : dto.category().trim();
        }
    }

}
