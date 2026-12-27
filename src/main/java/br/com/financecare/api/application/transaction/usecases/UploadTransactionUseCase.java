package br.com.financecare.api.application.transaction.usecases;

import br.com.financecare.api.application.transaction.ports.in.UploadTransactionPortIn;
import br.com.financecare.api.application.transaction.ports.out.SaveTransactionPortOut;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

@Service
@RequiredArgsConstructor
public class UploadTransactionUseCase implements UploadTransactionPortIn {

    private final SaveTransactionPortOut saveTransactionPortOut;

    @Override
    public Integer upload(InputStream file) throws IOException {
        return saveTransactionPortOut.save(file);
    }
}
