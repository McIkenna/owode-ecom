package com.owode.ecommerceproject.repository;

import com.owode.ecommerceproject.dto.Seller;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SellerRepository extends MongoRepository<Seller,String> {

    Seller findBySellerId(String sellerId);
    List<Seller> findAll();
}
