package com.owode.ecommerceproject.service;

import com.owode.ecommerceproject.dto.Category;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Component
public interface CategoryService {
    Category save(Category category) throws Exception;
    Category getByCategoryId(String id) throws Exception;
    Category getByCategoryName(String name) throws Exception;
    void deleteCategory(String id);
    List<Category> getAllCategory();
}
