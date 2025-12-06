package com.owode.ecommerceproject.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.owode.ecommerceproject.controller.CategoryController;
import com.owode.ecommerceproject.dto.Category;
import com.owode.ecommerceproject.dto.Product;
import com.owode.ecommerceproject.repository.CategoryRepository;
import com.owode.ecommerceproject.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.validation.BindingResult;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class CategoryServiceImplTest {

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private MongoOperations mongoOperations;

    @InjectMocks
    private CategoryServiceImpl categoryService;
    private Category category;
    private Category existingCategory;
    @BeforeEach
    void init(){

        category = new Category();
        category.setCategoryId("123");
        category.setCategoryName("Test category");
        category.setCategoryDescription("Test description");
        
        existingCategory = new Category();
        existingCategory.setCategoryId("123");
        existingCategory.setCategoryName("Old name");
        existingCategory.setCategoryDescription("Old description");
    }

    @Test
    @DisplayName("Should save category service")
    void save() throws Exception {
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "test-image.jpg",
                "image/jpeg",
                "test data".getBytes());

        Query query = new Query();
        query.addCriteria(Criteria.where("_id").is(category.getCategoryId()));

        when(mongoOperations.findOne(any(Query.class), eq(Category.class)))
                .thenReturn(null);


        when(categoryRepository.save(any(Category.class)))
                .thenReturn(category);
        // act
        Category savedCategory = categoryService.save(category);
        // assert
        assertEquals(category, savedCategory);
        assertEquals("Test category", savedCategory.getCategoryName());
        assertEquals("Test description", savedCategory.getCategoryDescription());
        verify(mongoOperations, times(1)).findOne(query, Category.class);
        verify(categoryRepository, times(1)).save(category);
    }

    @Test
    public void updateExistingCategory() throws Exception {
        // arrange
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "test.png",
                "image/png",
                "test data".getBytes()
        );

        when(mongoOperations.findOne(any(Query.class), eq(Category.class)))
                .thenReturn(existingCategory);
        //when(file.getBytes()).thenReturn("test data".getBytes());
        when(categoryRepository.save(any(Category.class)))
                .thenReturn(existingCategory);

        // act
        Category updatedCategory = categoryService.save(category);

        // assert
        assertEquals(existingCategory, updatedCategory);
        assertEquals("Test category", updatedCategory.getCategoryName());
        assertEquals("Test description", updatedCategory.getCategoryDescription());
    }

    @Test
    @DisplayName("Should get category by id")
    void getByCategoryId() throws Exception {

        when(categoryRepository.findByCategoryId(any())).thenReturn(category);

        Category existingCategory = categoryService.getByCategoryId("123");

        assertNotNull(existingCategory);
        assertEquals("123", existingCategory.getCategoryId());
    }

    @Test
    @DisplayName("Should get category by id exeption handling")
    void getByCategoryIdThrowException() throws Exception {
        when(categoryRepository.findByCategoryId("123")).thenReturn(category);

        assertThrows(RuntimeException.class, () -> {
            categoryService.getByCategoryId("12");
        });
    }
    @Test
    @DisplayName("should delete category")
    void deleteCategory() {
        String categoryId = "123";
        Query query = new Query();
        query.addCriteria(Criteria.where("categoryId").is(categoryId));
        List<Product> products = Arrays.asList();
        when(mongoOperations.find(query, Product.class)).thenReturn(products);

        categoryService.deleteCategory(categoryId);
        verify(mongoOperations, times(1)).find(query, Product.class);
        verify(productRepository, times(1)).deleteAll(products);
        verify(categoryRepository, times(1)).deleteByCategoryId(categoryId);

    }

    @Test
    @DisplayName("Should return all the list of categories")
    void getAllCategory() throws Exception {
        Category anotherCategory = new Category();
        anotherCategory.setCategoryId("123");
        anotherCategory.setCategoryName("Old name");
        anotherCategory.setCategoryDescription("Old description");

        MockMultipartFile file = new MockMultipartFile(
                "file",
                "test.png",
                "image/png",
                "test data".getBytes()
        );

        // act
//        Category category1 = categoryService.save(category, file);
//        Category category2 = categoryService.save(anotherCategory, file);

        List<Category> newCatList = new ArrayList<>();
        newCatList.add(category);
        newCatList.add(anotherCategory);

        when(categoryRepository.findAll()).thenReturn(newCatList);

        List<Category> categories = categoryService.getAllCategory();

        assertNotNull(categories);
        assertEquals(2, categories.size());


    }
}