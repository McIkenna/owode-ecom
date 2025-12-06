package com.owode.ecommerceproject.controller;

import com.owode.ecommerceproject.dto.Product;
import com.owode.ecommerceproject.dto.Seller;
import com.owode.ecommerceproject.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api/seller")
@RestController
public class SellerController {
    @Autowired
    SellerService sellerService;
    @PostMapping("/addSeller")
    public ResponseEntity<Seller> addSeller(@RequestBody Seller seller) throws Exception {
        try{
            Seller seller1 = sellerService.save(seller);
            return ResponseEntity.status(HttpStatus.CREATED).body(seller1);
        }catch(Exception ex){
            throw new Exception(ex.getMessage());
        }

    }

    @GetMapping("/all")
    public List<Seller> sellerList(){
        return sellerService.getAllSeller();
        // this has to be paginated
    }

    @GetMapping("/{id}")
    public ResponseEntity<Seller> getSellerById(@PathVariable String id) throws Exception{
        Seller seller = sellerService.getSellerById(id);
        return new ResponseEntity<Seller>(seller, HttpStatus.OK);
    }

    @DeleteMapping("/deleteSeller/{id}")
    public ResponseEntity<String> deleteSellerById(@PathVariable("id") String sellerId) throws Exception {
        sellerService.deleteSeller(sellerId);
        return ResponseEntity.status(HttpStatus.OK).body("Seller with id " + sellerId + " deleted successfully");
    }

}
