package com.Inventory.Exception;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class InventoryException {

    private String message;
    private Throwable throwable;
    private HttpStatus httpStatus;

    public InventoryException(String message, Throwable throwable, HttpStatus httpStatus) {
        this.message = message;
        this.throwable = throwable;
        this.httpStatus = httpStatus;
    }



}
