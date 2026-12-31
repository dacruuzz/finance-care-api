package br.com.financecare.api.application.transaction.ports.in;

import java.io.InputStream;

public interface UploadTransactionPortIn {
    Integer upload(InputStream file);
}
