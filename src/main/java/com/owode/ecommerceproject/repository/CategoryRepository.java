package com.owode.ecommerceproject.repository;

import com.owode.ecommerceproject.dto.Category;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends MongoRepository<Category,String> {
    Category findByCategoryName(String categoryName);
    void deleteByCategoryId(String id);
    Category findByCategoryId(String id);
    List<Category> findAll();
}
