package com.example.demo.service.interfaces;

import com.example.demo.model.dto.category.CategoryCreateRequest;
import com.example.demo.model.dto.category.CategoryDTO;
import com.example.demo.model.dto.category.CategoryUpdateRequest;
import org.springframework.data.domain.Page;


public interface CategoryService {
    CategoryDTO createCategory(CategoryCreateRequest request);

    CategoryDTO getCategoryById(Long id);

    CategoryDTO updateCategory(Long id, CategoryUpdateRequest request);

    void deleteCategory(Long id);
}
