package com.restaurant.bai5.model;

import java.math.BigDecimal;
import java.util.Objects;

public class OrderLine {
    private final Dish dish;
    private final int quantity;
    private final BigDecimal lineTotal;
    private final String lineTotalText;

    public OrderLine(Dish dish, int quantity, BigDecimal lineTotal, String lineTotalText) {
        this.dish = Objects.requireNonNull(dish);
        this.quantity = quantity;
        this.lineTotal = Objects.requireNonNull(lineTotal);
        this.lineTotalText = Objects.requireNonNull(lineTotalText);
    }

    public Dish getDish() {
        return dish;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getLineTotal() {
        return lineTotal;
    }

    public String getLineTotalText() {
        return lineTotalText;
    }
}
