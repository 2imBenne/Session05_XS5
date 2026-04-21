package com.restaurant.bai5.controller;

import com.restaurant.bai5.model.OrderPreview;
import com.restaurant.bai5.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/bai5")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping({"", "/"})
    public String redirectToQuickOrder() {
        return "redirect:/bai5/quick-order";
    }

    @GetMapping("/quick-order")
    public String showQuickOrder(
            @RequestParam(name = "selected", required = false) List<Long> selectedDishIds,
            Model model
    ) {
        OrderPreview preview = orderService.previewOrder(selectedDishIds);
        model.addAttribute("pageTitle", "SMART-ORDER | Dat mon nhanh");
        model.addAttribute("menu", orderService.getMenu());
        model.addAttribute("preview", preview);
        model.addAttribute("selectedDishIds", preview.getSelectedDishIds());
        return "bai5/quick-order";
    }
}
