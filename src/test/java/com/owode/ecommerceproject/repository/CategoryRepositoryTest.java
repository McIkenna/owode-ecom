package com.owode.ecommerceproject.repository;

import com.owode.ecommerceproject.dto.Category;
import org.bson.BsonBinarySubType;
import org.bson.types.Binary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    private Category category;
    private Category electronic;

    @BeforeEach
    void init(){
        category = new Category();
        category.setCategoryId("1");
        category.setCategoryName("Test Category");
        category.setCategoryDescription("This is a test category");
//        category.setCategoryImage(new Binary(BsonBinarySubType.MD5, "Test Image".getBytes()));
        categoryRepository.save(category);

        electronic = new Category();
        electronic.setCategoryId("2");
        electronic.setCategoryName("electronics");
        electronic.setCategoryDescription("A world of electronic equipment");
//        electronic.setCategoryImage(new Binary(BsonBinarySubType.MD5, "Test Image 3".getBytes()));
        categoryRepository.save(electronic);
    }

    @Test
    @DisplayName("It should save category in database")
    void isSaveCategory() {


        Category savedCategory = categoryRepository.save(category);
        assertNotNull(savedCategory);
        assertNotEquals(null, savedCategory.getCategoryId());
        assertEquals(savedCategory.getCategoryId(), "1");
        assertEquals(savedCategory.getCategoryName(), "Test Category");
        assertEquals(savedCategory.getCategoryDescription(), "This is a test category");
//        assertEquals(savedCategory.getCategoryImage(), new Binary(BsonBinarySubType.MD5, "Test Image".getBytes()));
    }
    @Test
    @DisplayName("Should find a particular category by Name")
    void findByCategoryName() {
        Category existingCategory = categoryRepository.findByCategoryName("Electronics");
        assertNotNull(existingCategory);
        assertNotEquals(existingCategory.getCategoryName(), "electronics");
        assertNotNull(existingCategory.getCategoryDescription());
//        assertNotNull(existingCategory.getCategoryImage().getData());
    }

    @Test
    @DisplayName("Delete movie by Id")
    void deleteByCategoryId() {
        categoryRepository.deleteByCategoryId("2");
        Category deletedMovie = categoryRepository.findByCategoryId("2");
        assertNull(deletedMovie);

    }

    @Test
    @DisplayName("Should find a particular category by Id")
    void findByCategoryId() {
        Category existingCategory = categoryRepository.findByCategoryId("2");
        assertNotNull(existingCategory);
        assertEquals(existingCategory.getCategoryName(), "electronics");
        assertNotNull(existingCategory.getCategoryDescription());
//        assertNotNull(existingCategory.getCategoryImage().getData());
    }

    @Test
    @DisplayName(" It should return all catorgories")
    void findAll() {
        List<Category> list = categoryRepository.findAll();
        assertNotNull(list);
        assertEquals(7, list.size());
    }
}