package br.com.financecare.api.application.transaction.ports.out;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

public interface SaveTransactionPortOut {
    Integer save(InputStream file) throws IOException;
}
