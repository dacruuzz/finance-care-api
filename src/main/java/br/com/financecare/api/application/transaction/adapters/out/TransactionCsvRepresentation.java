package br.com.financecare.api.application.transaction.adapters.out;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvDate;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TransactionCsvRepresentation {

    @CsvBindByName(column = "Data Lançamento")
    @CsvDate("dd/MM/yyyy")
    private LocalDate postingDate;

    @CsvBindByName(column = "Histórico")
    private String source;

    @CsvBindByName(column = "Descrição")
    private String description;

    @CsvBindByName(column = "Valor", locale = "pt-BR")
    private BigDecimal value;

    @CsvBindByName(column = "Saldo", locale = "pt-BR")
    private BigDecimal amount;
}
