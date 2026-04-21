package com.restaurant.bai5.repository;

import com.restaurant.bai5.model.Dish;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    List<Dish> findAllDishes();

    Optional<Dish> findDishById(long dishId);
}
