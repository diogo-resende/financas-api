package com.projeto.financas.domain.transaction;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class TransactionDTO {

    public record Request(
            @NotBlank(message = "Descrição é obrigatória")
            String description,

            @NotNull(message = "Valor é obrigatório")
            @Positive(message = "Valor deve ser positivo")
            BigDecimal amount,

            @NotNull(message = "Tipo é obrigatório")
            TransactionType type,

            @NotNull(message = "Data é obrigatória")
            LocalDate date,

            @NotNull(message = "Categoria é obrigatória")
            UUID categoryId
    ) {}

    public record Response(
            UUID id,
            String description,
            BigDecimal amount,
            TransactionType type,
            LocalDate date,
            UUID categoryId,
            String categoryName
    ) {
        public static Response from(Transaction transaction) {
            return new Response(
                    transaction.getId(),
                    transaction.getDescription(),
                    transaction.getAmount(),
                    transaction.getType(),
                    transaction.getDate(),
                    transaction.getCategory().getId(),
                    transaction.getCategory().getName()
            );
        }
    }
}