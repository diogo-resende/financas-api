package com.projeto.financas.domain.category;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import com.projeto.financas.domain.user.User;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<CategoryDTO.Response> create(
            @RequestBody @Valid CategoryDTO.Request dto,
            @AuthenticationPrincipal User user
    ) {
        return ResponseEntity.status(201).body(categoryService.create(dto, user));
    }

    @GetMapping
    public ResponseEntity<List<CategoryDTO.Response>> findAll(
            @AuthenticationPrincipal User user
    ) {
        return ResponseEntity.ok(categoryService.findAll(user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryDTO.Response> update(
            @PathVariable UUID id,
            @RequestBody @Valid CategoryDTO.Request dto,
            @AuthenticationPrincipal User user
    ) {
        return ResponseEntity.ok(categoryService.update(id, dto, user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID id,
            @AuthenticationPrincipal User user
    ) {
        categoryService.delete(id, user);
        return ResponseEntity.noContent().build();
    }
}