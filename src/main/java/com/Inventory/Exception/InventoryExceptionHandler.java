package com.Inventory.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class InventoryExceptionHandler {

    @ExceptionHandler(value = {InventoryExceptionNotFound.class})
    public ResponseEntity<Object>responseEntity(InventoryExceptionNotFound inventoryExceptionNotFound)
    {
        InventoryException inventoryException = new InventoryException(inventoryExceptionNotFound.getMessage(),inventoryExceptionNotFound.getCause(),HttpStatus.NOT_FOUND);
        return new  ResponseEntity<>(inventoryException,HttpStatus.NOT_FOUND);
    }
}
