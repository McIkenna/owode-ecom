package com.owode.ecommerceproject.dto;

import lombok.*;
import org.springframework.data.annotation.Id;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Seller {
    @Id
    @Generated
    private String sellerId;
    private String businessName;

}
