package br.com.financecare.api.application.transaction.adapters.out;

import br.com.financecare.api.application.transaction.adapters.out.repositories.TransactionJpaRepository;
import br.com.financecare.api.application.transaction.ports.out.FindTransactionPortOut;
import br.com.financecare.api.domain.models.Transaction;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class FindTransactionAdapter implements FindTransactionPortOut {

    private final TransactionJpaRepository repository;

    @Override
    public Optional<Transaction> findByUuid(UUID uuid) {
        return repository.findById(uuid);
    }

    @Override
    public List<Transaction> findAll() {
        return repository.findAll();
    }
}
