package com.owode.ecommerceproject.service.impl;

import com.owode.ecommerceproject.dto.Category;
import com.owode.ecommerceproject.dto.Product;
import com.owode.ecommerceproject.repository.CategoryRepository;
import com.owode.ecommerceproject.repository.ProductRepository;
import com.owode.ecommerceproject.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.bson.BsonBinarySubType;
import org.bson.types.Binary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    CategoryRepository categoryRepository;
    @Autowired
    ProductRepository productRepository;
    @Autowired
    MongoOperations mongoOperations;
    @Override
    public Category save(Category category) throws Exception {
        try{

            Query query = new Query();
            query.addCriteria(Criteria.where("_id").is(category.getCategoryId()));
            Category category1 = mongoOperations.findOne(query, Category.class);
            if(category1 == null){
//                category.setCategoryImage(new Binary(BsonBinarySubType.MD5, file.getBytes()));
                return categoryRepository.save(category);
            }else{
                category1.setCategoryName(category.getCategoryName());
                category1.setCategoryDescription(category.getCategoryDescription());
//                category1.setCategoryImage(new Binary(BsonBinarySubType.MD5, file.getBytes()));
                return categoryRepository.save(category1);
            }
        }catch (Exception e){
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public Category getByCategoryId(String id) throws Exception {
        Category category = categoryRepository.findByCategoryId(id);
        if(category == null){
            throw new Exception("Category with id " + id + " does not exist");
        }
     /* Query query = new Query(Criteria.where("id").is(new ObjectId(id)));
        Category category = mongoTemplate.findOne(query, Category.class);
*/
        return category;
    }

    @Override
    public void deleteCategory(String id) {
        Query query = new Query();
        query.addCriteria(Criteria.where("categoryId").is(id));
        List<Product> product1= mongoOperations.find(query, Product.class);
        productRepository.deleteAll(product1);
        categoryRepository.deleteByCategoryId(id);
    }

    @Override
    public Category getByCategoryName(String categoryName) {
        return categoryRepository.findByCategoryName(categoryName);
    }

    @Override
    public List<Category> getAllCategory() {
        return categoryRepository.findAll();
    }

}