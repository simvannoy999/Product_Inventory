package com.Inventory.Exception;

public class InventoryExceptionNotFound extends RuntimeException {

    public InventoryExceptionNotFound(String message) {
        super(message);
    }
    public InventoryExceptionNotFound(String message, Throwable cause) {
        super(message, cause);
    }
}
