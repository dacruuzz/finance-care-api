package br.com.financecare.api.application.transaction.mappers;

import br.com.financecare.api.application.transaction.adapters.in.dtos.response.TransactionResponseDTO;
import br.com.financecare.api.domain.models.Transaction;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    Transaction toEntity(TransactionResponseDTO dto);

    TransactionResponseDTO toDto(Transaction transaction);
}
