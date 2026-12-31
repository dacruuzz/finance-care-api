package br.com.financecare.api.application.transaction.adapters.in;

import br.com.financecare.api.application.transaction.ports.in.FindTransactionPortIn;
import br.com.financecare.api.application.transaction.ports.in.UploadTransactionPortIn;
import br.com.financecare.infra.shared.ApiResponseBuilder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final ApiResponseBuilder apiResponseBuilder;
    private final UploadTransactionPortIn uploadTransactionPortIn;
    private final FindTransactionPortIn findTransactionPortIn;

    @PostMapping(value = "/upload", consumes = {"multipart/form-data"})
    public ResponseEntity<?> upload(
            @RequestPart("file") MultipartFile file
    ) throws IOException {
        log.info("Starting upload file process");

        var size     = uploadTransactionPortIn.upload(file.getInputStream());
        var response = "Transactions file uploaded successfully! " + size + " lines recorded";

        log.info("Transactions uploaded | size: {}", size);
        return apiResponseBuilder.buildAccepted(response);
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<?> findByUuid(
            @PathVariable("uuid") UUID uuid
    ) {
        log.info("Starting find transaction | uuid: {}", uuid);

        var response = findTransactionPortIn.findByUuid(uuid);

        log.info("Transaction retrieved | uuid: {}", uuid);
        return apiResponseBuilder.buildSuccess(response);
    }

    @GetMapping()
    public ResponseEntity<?> findAll() {
        log.info("Starting find all transactions");

        var response = findTransactionPortIn.findAll();

        log.info("Transaction list retrieved");
        return apiResponseBuilder.buildList(response);
    }
}
