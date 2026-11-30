package com.fstechspace.fsstore.category.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.fstechspace.fsstore.category.dto.CategoryRequest;
import com.fstechspace.fsstore.category.dto.CategoryResponse;
import com.fstechspace.fsstore.category.entity.Category;
import com.fstechspace.fsstore.category.repository.CategoryRepository;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // Create a category
    @Override
    public CategoryResponse createCategory(CategoryRequest request) {

        String name = request.getName().trim();

        if (categoryRepository.existsByNameIgnoreCase(name)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Category already exists with name: " + name
            );
        }

        Category category = new Category(
            name,
            request.getDescription() == null
                ? null
                : request.getDescription().trim()
        );

        Category savedCategory = categoryRepository.save(category);

        return mapToResponse(savedCategory);
    }

    // Get all categories
    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponse> getAllCategories() {

        return categoryRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get one category by ID
    @Override
    @Transactional(readOnly = true)
    public CategoryResponse getCategoryById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Category not found with id: " + id
                ));

        return mapToResponse(category);
    }

    // Update a category
    @Override
    public CategoryResponse updateCategory(Long id, CategoryRequest request) {

        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Category not found with id: " + id
                ));

        String name = request.getName().trim();

        if (categoryRepository.existsByNameIgnoreCaseAndIdNot(name, id)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Category already exists with name: " + name
            );
        }

        existingCategory.updateName(name);

        existingCategory.updateDescription(
            request.getDescription() == null
                ? null
                : request.getDescription().trim()
        );

        Category updatedCategory = categoryRepository.save(existingCategory);

        return mapToResponse(updatedCategory);
    }

    // Delete a category
    @Override
    public void deleteCategory(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Category not found with id: " + id
                ));

        categoryRepository.delete(category);
    }

    // Convert Category entity to CategoryResponse DTO
    private CategoryResponse mapToResponse(Category category) {

        return new CategoryResponse(
            category.getId(),
            category.getName(),
            category.getDescription(),
            category.getVersion(),
            category.getCreatedAt(),
            category.getUpdatedAt()
        );
    }

}
