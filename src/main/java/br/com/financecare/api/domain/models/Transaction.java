package br.com.financecare.api.domain.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "TB_TRANSACTION")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "UUID")
    private UUID uuid;

    @Column(name = "POSTING_DATE")
    private LocalDate postingDate;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "TRANSACTIONAL_VALUE")
    private BigDecimal value;

    @Column(name = "AMOUNT")
    private BigDecimal amount;

    @Column(name = "SOURCE")
    private String source;
}
