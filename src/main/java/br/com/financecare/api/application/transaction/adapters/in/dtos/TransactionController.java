package br.com.financecare.api.application.transaction.adapters.in.dtos;

import br.com.financecare.api.application.transaction.ports.in.UploadTransactionPortIn;
import br.com.financecare.infra.shared.ApiResponseBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final ApiResponseBuilder apiResponseBuilder;
    private final UploadTransactionPortIn uploadTransactionPortIn;

    @PostMapping(value = "/upload", consumes = {"multipart/form-data"})
    public ResponseEntity<?> upload(
            @RequestPart("file") MultipartFile file
    ) throws IOException {
        var size = uploadTransactionPortIn.upload(file);
        var response = "Transactions file uploaded successfully! " + size + " lines recorded";

        return apiResponseBuilder.buildAccepted(response);
    }
}
