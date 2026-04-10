package com.projeto.financas.domain.transaction;

import com.projeto.financas.domain.category.Category;
import com.projeto.financas.domain.category.CategoryRepository;
import com.projeto.financas.domain.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final CategoryRepository categoryRepository;

    public TransactionDTO.Response create(TransactionDTO.Request dto, User user) {
        Category category = categoryRepository.findByIdAndUserId(dto.categoryId(), user.getId())
                .orElseThrow(() -> new IllegalArgumentException("Categoria não encontrada"));

        Transaction transaction = Transaction.builder()
                .description(dto.description())
                .amount(dto.amount())
                .type(dto.type())
                .date(dto.date())
                .category(category)
                .user(user)
                .build();

        return TransactionDTO.Response.from(transactionRepository.save(transaction));
    }

    public List<TransactionDTO.Response> findAll(User user) {
        return transactionRepository.findAllByUserId(user.getId())
                .stream()
                .map(TransactionDTO.Response::from)
                .toList();
    }

    public TransactionDTO.Response findById(UUID id, User user) {
        Transaction transaction = transactionRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new IllegalArgumentException("Transação não encontrada"));

        return TransactionDTO.Response.from(transaction);
    }

    public TransactionDTO.Response update(UUID id, TransactionDTO.Request dto, User user) {
        Transaction transaction = transactionRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new IllegalArgumentException("Transação não encontrada"));

        Category category = categoryRepository.findByIdAndUserId(dto.categoryId(), user.getId())
                .orElseThrow(() -> new IllegalArgumentException("Categoria não encontrada"));

        transaction.setDescription(dto.description());
        transaction.setAmount(dto.amount());
        transaction.setType(dto.type());
        transaction.setDate(dto.date());
        transaction.setCategory(category);

        return TransactionDTO.Response.from(transactionRepository.save(transaction));
    }

    public void delete(UUID id, User user) {
        Transaction transaction = transactionRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new IllegalArgumentException("Transação não encontrada"));

        transactionRepository.delete(transaction);
    }
}