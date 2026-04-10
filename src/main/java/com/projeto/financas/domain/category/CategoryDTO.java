package com.projeto.financas.domain.category;

import com.projeto.financas.domain.transaction.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class CategoryDTO {

    public record Request(
            @NotBlank(message = "Nome é obrigatório")
            String name,

            @NotNull(message = "Tipo é obrigatório")
            TransactionType type
    ) {}

    public record Response(
            UUID id,
            String name,
            TransactionType type
    ) {
        public static Response from(Category category) {
            return new Response(
                    category.getId(),
                    category.getName(),
                    category.getType()
            );
        }
    }
}