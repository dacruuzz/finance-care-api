package br.com.financecare.api.application.transaction.ports.in;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

public interface UploadTransactionPortIn {
    Integer upload(InputStream file) throws IOException;
}
