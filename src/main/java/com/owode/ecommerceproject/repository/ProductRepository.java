package com.owode.ecommerceproject.repository;

import com.owode.ecommerceproject.dto.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface ProductRepository extends MongoRepository<Product,String> {

    List<Product> findAllByCategoryId(String categoryId);
    List<Product> findAllBySellerId(String sellerId);
    Product findByProductId(String id);
    List<Product> findAll();
    List<Product> findByBrand(String brand);
    Product findByName(String productName);
}
