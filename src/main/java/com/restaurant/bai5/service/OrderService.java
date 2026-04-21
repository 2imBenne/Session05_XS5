package com.restaurant.bai5.service;

import com.restaurant.bai5.model.Dish;
import com.restaurant.bai5.model.OrderPreview;

import java.util.List;

public interface OrderService {
    List<Dish> getMenu();

    OrderPreview previewOrder(List<Long> selectedDishIds);

    Dish getDishDetail(long dishId);
}
