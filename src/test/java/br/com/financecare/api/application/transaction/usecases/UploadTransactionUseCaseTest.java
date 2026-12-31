package br.com.financecare.api.application.transaction.usecases;

import br.com.financecare.api.application.transaction.ports.out.ParseTransactionPortOut;
import br.com.financecare.api.application.transaction.ports.out.SaveTransactionPortOut;
import br.com.financecare.api.domain.exceptions.BusinessException;
import br.com.financecare.api.domain.models.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UploadTransactionUseCaseTest {

    @Mock private ParseTransactionPortOut parseTransactionPortOut;
    @Mock private SaveTransactionPortOut saveTransactionPortOut;

    @InjectMocks
    private UploadTransactionUseCase useCase;

    private InputStream file;
    private Transaction transaction;
    private List<Transaction> transactionList;

    @BeforeEach
    void setUp() {
        file = new ByteArrayInputStream("sample".getBytes(StandardCharsets.UTF_8));
        transaction = mock(Transaction.class);
        transactionList = new ArrayList<>();

        transactionList.add(transaction);
    }

    @Test
    void shouldUploadTransactionsSuccessfully() {
        when(parseTransactionPortOut.parse(file)).thenReturn(transactionList);
        when(saveTransactionPortOut.saveAll(transactionList)).thenReturn(transactionList.size());

        Integer result = useCase.upload(file);

        assertEquals(transactionList.size(), result);
        verify(parseTransactionPortOut).parse(file);
        verify(saveTransactionPortOut).saveAll(transactionList);
    }

    @Test
    void shouldThrowBusinessExceptionWhenFileEqualsEmpty() {
        file = null;

        BusinessException e = assertThrows(BusinessException.class, () -> useCase.upload(file));

        assertEquals("Uploaded file is empty", e.getMessage());
        verify(parseTransactionPortOut, never()).parse(any());
        verify(saveTransactionPortOut, never()).saveAll(any());
    }
}