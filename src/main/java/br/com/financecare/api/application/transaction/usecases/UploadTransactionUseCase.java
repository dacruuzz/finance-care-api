package br.com.financecare.api.application.transaction.usecases;

import br.com.financecare.api.application.transaction.ports.in.UploadTransactionPortIn;
import br.com.financecare.api.application.transaction.ports.out.ParseTransactionPortOut;
import br.com.financecare.api.application.transaction.ports.out.SaveTransactionPortOut;
import br.com.financecare.api.domain.models.Transaction;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UploadTransactionUseCase implements UploadTransactionPortIn {

    private final ParseTransactionPortOut parseTransactionPortOut;
    private final SaveTransactionPortOut saveTransactionPortOut;

    @Override
    public Integer upload(InputStream file) {
        List<Transaction> transactions = parseTransactionPortOut.parse(file);
        return saveTransactionPortOut.saveAll(file, transactions);
    }
}
