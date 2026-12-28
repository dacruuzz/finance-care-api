package br.com.financecare.api.application.transaction.adapters.out;

import br.com.financecare.api.application.transaction.adapters.out.repositories.TransactionJpaRepository;
import br.com.financecare.api.application.transaction.ports.out.ParseTransactionPortOut;
import br.com.financecare.api.application.transaction.ports.out.SaveTransactionPortOut;
import br.com.financecare.api.domain.models.Transaction;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Component
@RequiredArgsConstructor
public class SaveTransactionAdapter implements SaveTransactionPortOut {

    private final ParseTransactionPortOut parseTransactionPortOut;
    private final TransactionJpaRepository repository;

    @Override
    public Integer save(InputStream file) throws IOException {
        List<Transaction> transactions = parseTransactionPortOut.parse(file);
        repository.saveAll(transactions);
        return transactions.size();
    }


}
