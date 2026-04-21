package com.restaurant.bai5.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Dish {
    private final long id;
    private final String name;
    private final String description;
    private final String category;
    private final String spicyLevel;
    private final int prepMinutes;
    private final BigDecimal unitPrice;

    public Dish(long id, String name, String description, String category, String spicyLevel, int prepMinutes, BigDecimal unitPrice) {
        this.id = id;
        this.name = Objects.requireNonNull(name);
        this.description = Objects.requireNonNull(description);
        this.category = Objects.requireNonNull(category);
        this.spicyLevel = Objects.requireNonNull(spicyLevel);
        this.prepMinutes = prepMinutes;
        this.unitPrice = Objects.requireNonNull(unitPrice);
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getSpicyLevel() {
        return spicyLevel;
    }

    public int getPrepMinutes() {
        return prepMinutes;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public String getUnitPriceText() {
        return unitPrice.toPlainString() + " VND";
    }
}
