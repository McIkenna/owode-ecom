package com.owode.ecommerceproject.service;

import com.owode.ecommerceproject.dto.Product;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Component
public interface ProductService {
    Product save(Product product, MultipartFile[] files, String categoryId, String sellerId) throws Exception;
    Product getProductById(String id) throws Exception;
    List<Product> getAllProduct();
    Product getByProductName(String productName) throws Exception;
    List<Product> getProductByCategory(String categoryId) throws Exception;
    List<Product> getByBrand(String brand) throws Exception;
    List<Product> getProductBySeller(String sellerId) throws Exception;
    void deleteProductById(String id) throws Exception;
}
