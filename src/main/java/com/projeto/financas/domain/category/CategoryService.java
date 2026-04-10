package com.projeto.financas.domain.category;

import com.projeto.financas.domain.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryDTO.Response create(CategoryDTO.Request dto, User user) {
        Category category = Category.builder()
                .name(dto.name())
                .type(dto.type())
                .user(user)
                .build();

        return CategoryDTO.Response.from(categoryRepository.save(category));
    }

    public List<CategoryDTO.Response> findAll(User user) {
        return categoryRepository.findAllByUserId(user.getId())
                .stream()
                .map(CategoryDTO.Response::from)
                .toList();
    }

    public CategoryDTO.Response update(UUID id, CategoryDTO.Request dto, User user) {
        Category category = categoryRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new IllegalArgumentException("Categoria não encontrada"));

        category.setName(dto.name());
        category.setType(dto.type());

        return CategoryDTO.Response.from(categoryRepository.save(category));
    }

    public void delete(UUID id, User user) {
        Category category = categoryRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new IllegalArgumentException("Categoria não encontrada"));

        categoryRepository.delete(category);
    }
}