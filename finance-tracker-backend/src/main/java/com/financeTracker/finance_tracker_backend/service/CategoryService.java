package com.financeTracker.finance_tracker_backend.service;

import com.financeTracker.finance_tracker_backend.dto.CategoryDTO;
import com.financeTracker.finance_tracker_backend.model.Category;
import com.financeTracker.finance_tracker_backend.model.CategoryType;
import com.financeTracker.finance_tracker_backend.repository.CategoryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class CategoryService {
	@Autowired
    private CategoryRepository categoryRepository;

    public List<CategoryDTO> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public CategoryDTO createCategory(CategoryDTO dto) {
        Category category = new Category();
        category.setName(dto.getName());
        category.setType(CategoryType.valueOf(dto.getType()));

        Category saved = categoryRepository.save(category);
        return convertToDTO(saved);
    }

    private CategoryDTO convertToDTO(Category c) {
        CategoryDTO dto = new CategoryDTO();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setType(c.getType().name());
        return dto;
    }
}
