package com.restaurant.bai5.model;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class OrderPreview {
    private final List<OrderLine> lines;
    private final Set<Long> selectedDishIds;
    private final BigDecimal subtotal;
    private final BigDecimal tax;
    private final BigDecimal serviceFee;
    private final BigDecimal total;
    private final String subtotalText;
    private final String taxText;
    private final String serviceFeeText;
    private final String totalText;

    public OrderPreview(
            List<OrderLine> lines,
            Set<Long> selectedDishIds,
            BigDecimal subtotal,
            BigDecimal tax,
            BigDecimal serviceFee,
            BigDecimal total,
            String subtotalText,
            String taxText,
            String serviceFeeText,
            String totalText
    ) {
        this.lines = List.copyOf(lines);
        this.selectedDishIds = Set.copyOf(selectedDishIds);
        this.subtotal = subtotal;
        this.tax = tax;
        this.serviceFee = serviceFee;
        this.total = total;
        this.subtotalText = subtotalText;
        this.taxText = taxText;
        this.serviceFeeText = serviceFeeText;
        this.totalText = totalText;
    }

    public List<OrderLine> getLines() {
        return Collections.unmodifiableList(lines);
    }

    public Set<Long> getSelectedDishIds() {
        return Collections.unmodifiableSet(selectedDishIds);
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getTax() {
        return tax;
    }

    public BigDecimal getServiceFee() {
        return serviceFee;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public String getSubtotalText() {
        return subtotalText;
    }

    public String getTaxText() {
        return taxText;
    }

    public String getServiceFeeText() {
        return serviceFeeText;
    }

    public String getTotalText() {
        return totalText;
    }
}
