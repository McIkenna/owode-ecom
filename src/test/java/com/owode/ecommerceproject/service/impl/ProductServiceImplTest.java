package com.owode.ecommerceproject.service.impl;

import com.owode.ecommerceproject.dto.Category;
import com.owode.ecommerceproject.dto.Product;
import com.owode.ecommerceproject.dto.Seller;
import com.owode.ecommerceproject.repository.CategoryRepository;
import com.owode.ecommerceproject.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;
    @Mock
    private CategoryServiceImpl categoryService;
    @Mock
    private SellerServiceImpl sellerService;
    private Product product;
    private Category category;
    private Seller seller;
    @Mock
    MongoOperations mongoOperations;

    @BeforeEach
    void init() {

        product = new Product();
        product.setProductId("456");
        product.setDiscount(10);
        product.setDiscountDescription("Free promo price");
        product.setDescription("product test description");
        product.setPrice(450);
        product.setName("Test product");

    }
    @Test
    @DisplayName("Should save product service")
    void save() throws Exception {
        MockMultipartFile file1 = new MockMultipartFile(
                "file",
                "test-image.jpg",
                "image/jpeg",
                "test data".getBytes());
        MockMultipartFile file2 = new MockMultipartFile(
                "file",
                "test-image2.jpg",
                "image/jpeg",
                "test data2".getBytes());
        MultipartFile[] files = new MultipartFile[2];
        files[0] = file1;
        files[1] = file2;

        String categoryId = "123";
        category = new Category();
        category.setCategoryId(categoryId);
        category.setCategoryName("Test category");
        category.setCategoryDescription("Test description");

        String sellerId = "456";
        seller = new Seller();
        seller.setSellerId(sellerId);
        seller.setBusinessName("ikenna kiosk");


        when(categoryService.getByCategoryId(categoryId))
                .thenReturn(category);
        when(sellerService.getSellerById(sellerId))
                .thenReturn(seller);
        when(productRepository.save(any(Product.class)))
                .thenReturn(product);

        Product savedProduct = productService.save(product, files, categoryId, sellerId);

        // Verify results
        assertNotNull(savedProduct);
        assertEquals(categoryId, savedProduct.getCategoryId());
        assertEquals(450.0, savedProduct.getPrice());
        assertEquals(10, savedProduct.getDiscount());
        assertEquals(405.0, savedProduct.getDiscountedPrice());
        assertEquals(category.getCategoryName(), savedProduct.getCategoryName());
        assertEquals(2, savedProduct.getImageUrl().size());
    }

    @Test
    @DisplayName("Should get product by id")
    void getProductById() throws Exception {
        when(productRepository.findByProductId(any())).thenReturn(product);

        Product existingProduct = productService.getProductById("456");

        assertNotNull(existingProduct);
        assertEquals("456", existingProduct.getProductId());
    }

    @Test
    @DisplayName("Should get product by id exeption handling")
    void getByProductIdThrowException(){
        when(productRepository.findByProductId("456")).thenReturn(product);

        assertThrows(Exception.class, () -> {
            productService.getProductById("45");
        });
    }

    @Test
    void getAllProduct() {
        Product prod2 = new Product();
        prod2.setProductId("234");
        prod2.setCategoryId("123");
        prod2.setDiscount(5);
        prod2.setDiscountDescription("Discount Promo");
        prod2.setDescription("product test description for me");
        prod2.setPrice(90);
        prod2.setName("Test product 2");
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "test.png",
                "image/png",
                "test data".getBytes()
        );


        List<Product> newProdList = new ArrayList<>();
        newProdList.add(prod2);
        newProdList.add(product);

        when(productRepository.findAll()).thenReturn(newProdList);

        List<Product> foundProducts = productService.getAllProduct();

        assertEquals(2, foundProducts.size());
    }

    @Test
    void getProductByCategory() throws Exception {
        String categoryId = "123";
        product.setCategoryId(categoryId);
        Product prod2 = new Product();
        prod2.setProductId("234");
        prod2.setCategoryId("123");
        prod2.setDiscount(5);
        prod2.setDiscountDescription("Discount Promo");
        prod2.setDescription("product test description for me");
        prod2.setPrice(90);
        prod2.setName("Test product 2");
        List<Product> products = new ArrayList<>();
        products.add(product);
        products.add(prod2);
        when(productRepository.findAllByCategoryId(categoryId)).thenReturn(products);
        List<Product> foundProducts = productService.getProductByCategory(categoryId);
        verify(productRepository, times(1)).findAllByCategoryId(categoryId);
        assertEquals(2, foundProducts.size());
    }

    @Test
    @DisplayName("Delete product from database")
    void deleteProductById() throws Exception {

        String productId = "456";
        when(productRepository.findByProductId(any())).thenReturn(product);
        doNothing().when(productRepository).delete(any(Product.class));
        productService.deleteProductById(productId);
        verify(productRepository, times(1)).delete(product);
    }
}