package br.com.financecare.api.application.transaction.ports.out;

import br.com.financecare.api.domain.models.Transaction;

import java.io.InputStream;
import java.util.List;

public interface SaveTransactionPortOut {
    Integer saveAll(InputStream file, List<Transaction> transactions);
}
