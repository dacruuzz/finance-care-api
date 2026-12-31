package br.com.financecare.api.application.transaction.ports.out;

import br.com.financecare.api.domain.models.Transaction;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FindTransactionPortOut {
    Optional<Transaction> findByUuid(UUID uuid);

    List<Transaction> findAll();
}
