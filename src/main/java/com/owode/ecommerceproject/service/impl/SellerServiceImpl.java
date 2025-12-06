package com.owode.ecommerceproject.service.impl;

import com.owode.ecommerceproject.dto.Seller;
import com.owode.ecommerceproject.repository.SellerRepository;
import com.owode.ecommerceproject.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SellerServiceImpl implements SellerService {

    @Autowired
    private SellerRepository sellerRepository;

    Seller newSeller;
    @Override
    public Seller save(Seller seller) throws Exception {
        try {
            newSeller = sellerRepository.save(seller);
            return newSeller;
        } catch (Exception ex) {
            throw new Exception(ex.getMessage());
        }

    }

    @Override
    public void deleteSeller(String sellerId) throws Exception {
        try{
            Seller optionalSeller = sellerRepository.findBySellerId(sellerId);
            sellerRepository.delete(optionalSeller);
        }catch (Exception ex){
            throw new Exception("User not Found");
        }

    }


    @Override
    public Seller getSellerById(String sellerId) throws Exception {
        try{
            return sellerRepository.findBySellerId(sellerId);
        }
        catch(Exception ex){
            throw new Exception("Seller with id " + sellerId + "not Found");
        }

    }

    @Override
    public List<Seller> getAllSeller() {
        return sellerRepository.findAll();
    }
}

