package com.fstechspace.fsstore.category.service;

import java.util.List;

import com.fstechspace.fsstore.category.dto.CategoryRequest;
import com.fstechspace.fsstore.category.dto.CategoryResponse;

public interface CategoryService {

    CategoryResponse createCategory(CategoryRequest request);

    List<CategoryResponse> getAllCategories();

    CategoryResponse getCategoryById(Long id);

    CategoryResponse updateCategory(Long id, CategoryRequest request);

    void deleteCategory(Long id);

}
