package com.owode.ecommerceproject.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    private Long addressId;
    private String streetAddress;
    private String zipcode;
    private String state;
    private String country;
}
