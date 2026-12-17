package br.com.financecare.api.application.transaction.adapters.out;

import br.com.financecare.api.application.transaction.adapters.out.repositories.TransactionJpaRepository;
import br.com.financecare.api.application.transaction.ports.out.SaveTransactionPortOut;
import br.com.financecare.api.domain.models.Transaction;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.opencsv.bean.HeaderColumnNameMappingStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class SaveTransactionAdapter implements SaveTransactionPortOut {

    private final TransactionJpaRepository repository;

    @Override
    public Integer save(MultipartFile file) throws IOException {
        List<Transaction> transactions = parseCsv(file);
        repository.saveAll(transactions);
        return transactions.size();
    }

    private List<Transaction> parseCsv(MultipartFile file) throws IOException {
        try(Reader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            HeaderColumnNameMappingStrategy<TransactionCsvRepresentation> strategy =
                    new HeaderColumnNameMappingStrategy<>();

            strategy.setType(TransactionCsvRepresentation.class);

            CsvToBean<TransactionCsvRepresentation> csvToBean = new CsvToBeanBuilder<TransactionCsvRepresentation>(reader)
                    .withMappingStrategy(strategy)
                    .withSkipLines(5) // title lines before the header
                    .withSeparator(';')
                    .withIgnoreEmptyLine(true)
                    .withIgnoreLeadingWhiteSpace(true)
                    .build();

            return csvToBean.parse()
                    .stream()
                    .map(csvLine -> Transaction.builder()
                            .postingDate(csvLine.getPostingDate())
                            .description(csvLine.getDescription())
                            .value(csvLine.getValue())
                            .amount(csvLine.getAmount())
                            .source(csvLine.getSource())
                            .build()
                    )
                    .collect(Collectors.toList());
        }
    }
}
