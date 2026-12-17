package br.com.financecare.api.application.transaction.adapters.in.dtos.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record TransactionResponseDTO(
        UUID uuid,
        LocalDate postingDate,
        String description,
        BigDecimal value,
        BigDecimal amount,
        String source
) {
}
