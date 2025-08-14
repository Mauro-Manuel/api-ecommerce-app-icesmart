package com.masprog.service;

import com.masprog.model.Category;
import com.masprog.payload.CategoryDTO;
import com.masprog.payload.CategoryResponse;

import java.util.List;

public interface CategoryService {

    CategoryResponse getAllCategories(Integer pageNumber,
                                      Integer pageSize,
                                      String sortBy,
                                      String sortOrder);
    CategoryDTO createCategory(CategoryDTO categoryDTO);

    CategoryDTO deleteCategory(Long categoryId); // para uso no lado do client APP, WEB ...

//    void delete(Long categoryId); // Questões de boa pratica

    CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);


}
