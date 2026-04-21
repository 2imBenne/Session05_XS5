package com.restaurant.bai5.controller;

import com.restaurant.bai5.exception.DishNotFoundException;
import com.restaurant.bai5.model.Dish;
import com.restaurant.bai5.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@Controller
@RequestMapping("/bai5/dishes")
public class DishDetailController {
    private final OrderService orderService;

    public DishDetailController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public String showDishDetail(@PathVariable("id") long dishId, Model model) {
        Dish dish = orderService.getDishDetail(dishId);
        model.addAttribute("pageTitle", "SMART-ORDER | Chi tiet mon");
        model.addAttribute("dish", dish);
        return "bai5/dish-detail";
    }

    @ExceptionHandler(DishNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleDishNotFound(DishNotFoundException exception, Model model) {
        model.addAttribute("pageTitle", "SMART-ORDER | Loi");
        model.addAttribute("errorTitle", "Dish not found");
        model.addAttribute("errorMessage", exception.getMessage());
        model.addAttribute("backUrl", "/bai5/quick-order");
        return "bai5/error-not-found";
    }
}
