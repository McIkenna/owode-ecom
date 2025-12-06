package com.owode.ecommerceproject.configuration;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.stereotype.Component;

@Component
@Endpoint(id = "customActuator")
public class CustomActuator {

    @ReadOperation
    public String currentDbDetails(){
        return "MongoDB current status";
    }
    
}
