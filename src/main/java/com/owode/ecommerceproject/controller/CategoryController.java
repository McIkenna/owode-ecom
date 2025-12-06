package com.owode.ecommerceproject.controller;

import com.owode.ecommerceproject.exception.ExceptionHandlerMapping;
import com.owode.ecommerceproject.dto.Category;
import com.owode.ecommerceproject.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/category")
public class CategoryController {
    @Autowired
    CategoryService categoryService;
    @Autowired
    ExceptionHandlerMapping errorMapping;
    @PostMapping("/addCategory")
    public ResponseEntity<?> addCategory(@ModelAttribute Category category, MultipartFile file, BindingResult result) throws Exception {
        ResponseEntity<?> errorMap = errorMapping.ExceptionMappingService(result);
        if(errorMap != null){
            return errorMap;
        }
        Category category1 = categoryService.save(category);
        return new ResponseEntity<Category>(category1, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public Category getCategoryById(@PathVariable String id) throws Exception {
        return categoryService.getByCategoryId(id);
    }

    @GetMapping("/name/{categoryName}")
    public ResponseEntity<?> getCategoryByName(@PathVariable String categoryName) throws Exception{
        Category Cat1 = categoryService.getByCategoryName(categoryName);
        return new ResponseEntity<Category>(Cat1, HttpStatus.OK);
    }

    @GetMapping("/all")
    public List<Category> getAllCategory(){
        return categoryService.getAllCategory();
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable String id){
        categoryService.deleteCategory(id);
        return new ResponseEntity<String>("User with ID: " + id + " was deleted", HttpStatus.OK);
    }
}