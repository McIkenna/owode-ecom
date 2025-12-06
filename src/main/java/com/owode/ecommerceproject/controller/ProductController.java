package com.owode.ecommerceproject.controller;


import com.owode.ecommerceproject.exception.ExceptionHandlerMapping;
import com.owode.ecommerceproject.dto.Product;
import com.owode.ecommerceproject.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@SpringBootApplication
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    ProductService productService;

    @Autowired
    ExceptionHandlerMapping errorMapping;
    @PostMapping("/addProduct/{catId}/{sellerId}")
    public ResponseEntity<?> addProduct(@ModelAttribute Product product, MultipartFile[] files, @PathVariable String catId, @PathVariable String sellerId, BindingResult result) throws Exception {
        ResponseEntity<?> errorMap = errorMapping.ExceptionMappingService(result);
        if(errorMap != null){
            return errorMap;
        }
           Product product1 = productService.save(product, files, catId, sellerId);
        return new ResponseEntity<Product>(product1, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public List<Product> productList(){
        return productService.getAllProduct();
        // this has to be paginated
    }

    @GetMapping("/productList/{categoryId}")
    public List<Product> productCategoryList(@PathVariable String categoryId) throws Exception{
        List<Product> prod = productService.getProductByCategory(categoryId);
        return prod;
    }

    @GetMapping("/productList/seller/{sellerId}")
    public List<Product> productSellerList(@PathVariable String sellerId) throws Exception{
        return productService.getProductBySeller(sellerId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable String id) throws Exception{
       Product prod = productService.getProductById(id);
        return new ResponseEntity<Product>(prod, HttpStatus.OK);
    }

    @GetMapping("/{name}")
    public ResponseEntity<Product> getProductByName(@PathVariable String name) throws Exception{
        Product prod = productService.getByProductName(name);
        return new ResponseEntity<Product>(prod, HttpStatus.OK);
    }

//    @PutMapping("/updateProduct")
//    public ResponseEntity<Product> updateProduct(@RequestBody Product product){
//        return ResponseEntity.status(HttpStatus.OK).body(product);
//    }

    @GetMapping("/{brand}")
    public List<Product> getBrandName(@PathVariable String brand) throws Exception {
        return productService.getByBrand(brand.toUpperCase());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id) throws Exception {
        productService.deleteProductById(id);
        return new ResponseEntity<String>("User with ID: " + id + " was deleted", HttpStatus.OK);
    }

}
