package com.restaurant.bai5.exception;

public class DishNotFoundException extends RuntimeException {
    public DishNotFoundException(long dishId) {
        super("Khong tim thay mon an co id = " + dishId);
    }
}
