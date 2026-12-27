package br.com.financecare.api.application.transaction.usecases;

import br.com.financecare.api.application.transaction.adapters.in.dtos.response.TransactionResponseDTO;
import br.com.financecare.api.application.transaction.mappers.TransactionMapper;
import br.com.financecare.api.application.transaction.ports.in.FindTransactionPortIn;
import br.com.financecare.api.application.transaction.ports.out.FindTransactionPortOut;
import br.com.financecare.api.domain.exceptions.NotFoundException;
import br.com.financecare.api.domain.models.Transaction;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class FindTransactionUseCase implements FindTransactionPortIn {

    private final TransactionMapper mapper;
    private final FindTransactionPortOut findTransactionPortOut;

    @Override
    public TransactionResponseDTO findByUuid(UUID uuid) {
        log.info("Searching transaction | uuid: {}", uuid);

        Transaction transaction = findTransactionPortOut.findByUuid(uuid)
                .orElseThrow(() -> new NotFoundException("Transaction not found"));

        log.info("Transaction found | uuid: {}", uuid);
        return mapper.toDto(transaction);
    }

    @Override
    public List<TransactionResponseDTO> findAll() {
        log.info("Searching all transactions");

        List<Transaction> transactionList = findTransactionPortOut.findAll();

        log.info("Transaction list found. Elements found: {}", transactionList.size());
        return transactionList.stream()
                .map(mapper::toDto)
                .toList();
    }
}
