package br.com.financecare.api.application.transaction.ports.out;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface SaveTransactionPortOut {
    Integer save(MultipartFile file) throws IOException;
}
