package com.owode.ecommerceproject.service.impl;

import com.owode.ecommerceproject.dto.Category;
import com.owode.ecommerceproject.dto.Product;
import com.owode.ecommerceproject.dto.Seller;
import com.owode.ecommerceproject.repository.CategoryRepository;
import com.owode.ecommerceproject.repository.ProductRepository;
import com.owode.ecommerceproject.repository.SellerRepository;
import com.owode.ecommerceproject.service.CategoryService;
import com.owode.ecommerceproject.service.ProductService;
import com.owode.ecommerceproject.service.SellerService;

import org.bson.BsonBinarySubType;
import org.bson.types.Binary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.logging.Logger;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRepository productRepository;
    @Autowired
    CategoryService categoryService;
    @Autowired
    SellerService sellerService;
    @Override
    public Product save(Product product, MultipartFile[] files, String categoryId, String sellerId) throws Exception {
        // Logger logger = Logger.getLogger( ProductServiceImpl.class.getName() );
        // logger.info("Saving product: " + product.getName() + " with categoryId: " + categoryId + " and sellerId: " + sellerId);
        try{
            Category category = categoryService.getByCategoryId(categoryId);
            Seller seller = sellerService.getSellerById(sellerId);
            
            for(MultipartFile file: files){
                product.getImageUrl().add(new Binary(BsonBinarySubType.BINARY, file.getBytes()));
            }
            double discountedPrice = product.getPrice()*(1 - product.getDiscount() * 0.01);
            product.setDiscountedPrice(discountedPrice);
            product.setCategoryId(category.getCategoryId());
            product.setCategoryName(category.getCategoryName());
            product.setSellerId(seller.getSellerId());
            product.setSellerName(seller.getBusinessName());
            return productRepository.save(product);

        }catch(Exception ex){
            throw new Exception(ex.getMessage());
        }
    }

    @Override
    public Product getProductById(String prodId) throws Exception {
        try{
            return productRepository.findByProductId(prodId);
        }catch(Exception ex){
            throw new Exception("Product with ID " + prodId + "  does not exist");

        }
    }

    @Override
    public Product getByProductName(String productName) throws Exception {
        try{
            return productRepository.findByName(productName);
        }catch(Exception ex){
            throw new Exception("product with Id "+ productName +" does not exist");
        }
    }

    @Override
    public List<Product> getByBrand(String brand) throws Exception {
        try{
            return productRepository.findByBrand(brand);
        }catch(Exception ex){
            throw new Exception("product with brand: "+ brand +" does not exist");
        }
    }

    @Override
    public List<Product> getProductBySeller(String sellerId) throws Exception {
        try{
            return productRepository.findAllBySellerId(sellerId);
        }catch(Exception ex){
            throw new Exception("product with brand: "+ sellerId +" does not exist");
        }
    }

    @Override
    public List<Product> getAllProduct() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> getProductByCategory(String categoryId) throws Exception {
        try{
            return productRepository.findAllByCategoryId(categoryId);
        }catch(Exception ex){
            throw new Exception("product with Id "+ categoryId +" does not exist");
        }
    }
    @Override
    public void deleteProductById(String id) throws Exception {
        Product product = productRepository.findByProductId(id);
        productRepository.delete(product);
    }
}
