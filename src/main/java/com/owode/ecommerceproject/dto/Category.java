package com.owode.ecommerceproject.dto;


import lombok.*;
import org.bson.types.Binary;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document
public class Category {
    @Id
    @Generated
    private String categoryId;
    private String categoryName;
    private String categoryDescription;
//    private Binary categoryImage;

//    @DBRef
//    private List<Product> products = new ArrayList<>();

}
