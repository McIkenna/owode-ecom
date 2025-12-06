package com.owode.ecommerceproject.service;

import com.owode.ecommerceproject.dto.Seller;

import java.util.List;


public interface SellerService {
    Seller save(Seller seller) throws Exception;
    void deleteSeller(String sellerId) throws Exception;
    Seller getSellerById(String sellerId) throws Exception;
    List<Seller> getAllSeller();

}
