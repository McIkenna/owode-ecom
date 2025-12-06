package com.owode.ecommerceproject.dto;


import lombok.*;
import org.bson.types.Binary;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Document
public class Product {

    @Id
    private String productId;
    private String categoryId;
    private String sellerId;
    private String sellerName;
    private String categoryName;
    private String name;
    private double price;
    private double discount;
    private double discountedPrice;
    private String discountDescription;
    private String description;
    private String Brand;
    private List<Binary> imageUrl = new ArrayList<>();
    //@DBRef
    //private Category category;
    private Date dateCreated;

    public Product(Date dateCreated){
        this.dateCreated = new Date();
    }
    //private Seller seller;

    // todo: end point to create category, update and get all categories  // sylvester
    // todo: end point to create sellers -> Olasupo  -> seller should be able to create and update, delete
    // todo: product we should be able to create product, update, delete, getAllProduct and set up docker
    // todo: spring security ->



}
