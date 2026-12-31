package br.com.financecare.api.application.transaction.ports.in;

import br.com.financecare.api.application.transaction.adapters.in.dtos.response.TransactionResponseDTO;

import java.util.List;
import java.util.UUID;

public interface FindTransactionPortIn {
    TransactionResponseDTO findByUuid(UUID uuid);

    List<TransactionResponseDTO> findAll();
}
