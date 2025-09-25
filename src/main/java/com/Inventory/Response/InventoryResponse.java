package com.Inventory.Response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

public class InventoryResponse {

    public static ResponseEntity<Object> responseEntity(String message , HttpStatus httpStatus, Object responseObject)
    {
        Map<String,Object>response = new HashMap<>();
        response.put("Messages",message);
        response.put("HttpStatus",httpStatus);
        response.put("Data",responseObject);
        return new ResponseEntity<>(response,httpStatus);
    }

}
