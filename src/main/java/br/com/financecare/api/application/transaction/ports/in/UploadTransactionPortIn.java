package br.com.financecare.api.application.transaction.ports.in;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface UploadTransactionPortIn {
    Integer upload(MultipartFile file) throws IOException;
}
