package com.projeto.financas.domain.transaction;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import com.projeto.financas.domain.user.User;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionDTO.Response> create(
            @RequestBody @Valid TransactionDTO.Request dto,
            @AuthenticationPrincipal User user
    ) {
        return ResponseEntity.status(201).body(transactionService.create(dto, user));
    }

    @GetMapping
    public ResponseEntity<List<TransactionDTO.Response>> findAll(
            @AuthenticationPrincipal User user
    ) {
        return ResponseEntity.ok(transactionService.findAll(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionDTO.Response> findById(
            @PathVariable UUID id,
            @AuthenticationPrincipal User user
    ) {
        return ResponseEntity.ok(transactionService.findById(id, user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransactionDTO.Response> update(
            @PathVariable UUID id,
            @RequestBody @Valid TransactionDTO.Request dto,
            @AuthenticationPrincipal User user
    ) {
        return ResponseEntity.ok(transactionService.update(id, dto, user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID id,
            @AuthenticationPrincipal User user
    ) {
        transactionService.delete(id, user);
        return ResponseEntity.noContent().build();
    }
}