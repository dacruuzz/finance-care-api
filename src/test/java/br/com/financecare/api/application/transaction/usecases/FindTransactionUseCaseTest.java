package br.com.financecare.api.application.transaction.usecases;

import br.com.financecare.api.application.transaction.adapters.in.dtos.response.TransactionResponseDTO;
import br.com.financecare.api.application.transaction.mappers.TransactionMapper;
import br.com.financecare.api.application.transaction.ports.out.FindTransactionPortOut;
import br.com.financecare.api.domain.exceptions.NotFoundException;
import br.com.financecare.api.domain.models.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindTransactionUseCaseTest {

    @Mock private TransactionMapper mapper;
    @Mock private FindTransactionPortOut findTransactionPortOut;

    @InjectMocks
    private FindTransactionUseCase useCase;

    private UUID uuid;
    private Transaction transaction;
    private TransactionResponseDTO expectedDto;
    private List<Transaction> transactionList;
    private List<TransactionResponseDTO> expectedResponseList;

    @BeforeEach
    void setUp() {
        uuid = UUID.randomUUID();
        transaction = mock(Transaction.class);
        expectedDto = mock(TransactionResponseDTO.class);
        transactionList      = new ArrayList<>();
        expectedResponseList = new ArrayList<>();

        transactionList.add(transaction);
        expectedResponseList.add(expectedDto);
    }

    @Test
    void shouldFindTransactionByUuid() {
        when(findTransactionPortOut.findByUuid(uuid)).thenReturn(Optional.ofNullable(transaction));
        when(mapper.toDto(transaction)).thenReturn(expectedDto);

        TransactionResponseDTO result = useCase.findByUuid(uuid);

        assertEquals(expectedDto, result);
        verify(findTransactionPortOut).findByUuid(uuid);
        verify(mapper).toDto(transaction);
    }

    @Test
    void shouldThrowNotFoundExceptionWhenTransactionDoNotExists() {
        when(findTransactionPortOut.findByUuid(uuid)).thenThrow(new NotFoundException("Transaction not found"));

        NotFoundException e = assertThrows(NotFoundException.class, () -> useCase.findByUuid(uuid));

        assertEquals("Transaction not found", e.getMessage());
        verify(findTransactionPortOut).findByUuid(any());
        verify(mapper, never()).toDto(any());
    }

    @Test
    void shouldFindAllTransactions() {
        when(findTransactionPortOut.findAll()).thenReturn(transactionList);
        when(mapper.toDto(transaction)).thenReturn(expectedDto);

        List<TransactionResponseDTO> result = useCase.findAll();

        assertEquals(expectedResponseList, result);
        verify(findTransactionPortOut).findAll();
        verify(mapper).toDto(transaction);
    }
}