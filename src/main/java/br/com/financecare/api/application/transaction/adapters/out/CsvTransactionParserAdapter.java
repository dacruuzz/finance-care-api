package br.com.financecare.api.application.transaction.adapters.out;

import br.com.financecare.api.application.transaction.ports.out.ParseTransactionPortOut;
import br.com.financecare.api.domain.exceptions.InvalidCsvException;
import br.com.financecare.api.domain.models.Transaction;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.opencsv.bean.HeaderColumnNameMappingStrategy;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class CsvTransactionParserAdapter implements ParseTransactionPortOut {

    private final Validator validator;

    @Override
    public List<Transaction> parse(InputStream file) {
        try(Reader reader = new BufferedReader(new InputStreamReader(file))) {
            HeaderColumnNameMappingStrategy<TransactionCsvRepresentation> strategy =
                    new HeaderColumnNameMappingStrategy<>();
            strategy.setType(TransactionCsvRepresentation.class);

            CsvToBean<TransactionCsvRepresentation> csvToBean = buildCsvToBean(reader, strategy);
            List<TransactionCsvRepresentation> rows = csvToBean.parse();

            validate(csvToBean, rows);

            return rows.stream().map(toTransaction()).toList();

        } catch (IOException e) {
            throw new UncheckedIOException("File read failed", e);
        } catch (InvalidCsvException e) {
            throw e;
        } catch (RuntimeException e) {
            throw new InvalidCsvException("Invalid CSV: " + e.getMessage());
        }
    }

    private CsvToBean<TransactionCsvRepresentation> buildCsvToBean(Reader reader, HeaderColumnNameMappingStrategy<TransactionCsvRepresentation> strategy) {
        return new CsvToBeanBuilder<TransactionCsvRepresentation>(reader)
                .withMappingStrategy(strategy)
                .withSkipLines(5) // title lines before the header
                .withSeparator(';')
                .withIgnoreEmptyLine(true)
                .withIgnoreLeadingWhiteSpace(true)
                .withThrowExceptions(false)
                .build();
    }

    private Function<TransactionCsvRepresentation, Transaction> toTransaction() {
        return csvLine -> Transaction.builder()
                .postingDate(csvLine.getPostingDate())
                .description(csvLine.getDescription())
                .value(csvLine.getValue())
                .amount(csvLine.getAmount())
                .source(csvLine.getSource())
                .build();
    }

    private void validate(CsvToBean<TransactionCsvRepresentation> csvToBean,
                          List<TransactionCsvRepresentation> rows) {
        List<String> errors = new ArrayList<>();

        csvToBean.getCapturedExceptions().forEach(e ->
                errors.add("Line " + e.getLineNumber() + ": " + e.getMessage()));
        throwIfAny(errors);

        if (rows.isEmpty()) {
            throw new InvalidCsvException("CSV has no transactions");
        }

        for (int i = 0; i < rows.size(); i++) {
            int record = i + 1;
            validator.validate(rows.get(i)).forEach(v -> errors.add(
                    "Record " + record + ", " + v.getPropertyPath() + ": " + v.getMessage()));
        }
        throwIfAny(errors);
    }

    private void throwIfAny(List<String> errors) {
        if (!errors.isEmpty()) {
            throw new InvalidCsvException(String.join("; ", errors));
        }
    }
}
