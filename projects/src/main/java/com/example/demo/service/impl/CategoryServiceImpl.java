package com.example.demo.service.impl;

import com.example.demo.exception.CategoryNotFoundException;
import com.example.demo.model.dto.category.CategoryCreateRequest;
import com.example.demo.model.dto.category.CategoryDTO;
import com.example.demo.model.dto.category.CategoryUpdateRequest;
import com.example.demo.model.entity.Category;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.service.interfaces.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public CategoryDTO createCategory(CategoryCreateRequest request) {
        Category category = new Category();
        category.setName(request.getName());

        Category saved = categoryRepository.save(category);

        return mapToCategoryDto(saved);
    }


    @Override
    public CategoryDTO getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Category doesnt exists"));
        return mapToCategoryDto(category);
    }

    @Override
    public CategoryDTO updateCategory(Long id, CategoryUpdateRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Not Found"));

        category.setName(request.getName());

        Category updated = categoryRepository.save(category);

        return mapToCategoryDto(updated);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Book Not found"));

        categoryRepository.delete(category);
    }

    private CategoryDTO mapToCategoryDto(Category category) {
        CategoryDTO dto = new CategoryDTO();

        dto.setId(category.getId());
        dto.setName(category.getName());
        return dto;
    }
}
