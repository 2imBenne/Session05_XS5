package com.restaurant.bai5.service;

import com.restaurant.bai5.exception.DishNotFoundException;
import com.restaurant.bai5.model.Dish;
import com.restaurant.bai5.model.OrderLine;
import com.restaurant.bai5.model.OrderPreview;
import com.restaurant.bai5.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {
    private static final BigDecimal TAX_RATE = new BigDecimal("0.08");
    private static final BigDecimal SERVICE_FEE_RATE = new BigDecimal("0.05");
    private static final List<Long> DEFAULT_SELECTION = List.of(1L, 3L, 5L);

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public List<Dish> getMenu() {
        return orderRepository.findAllDishes();
    }

    @Override
    public OrderPreview previewOrder(List<Long> selectedDishIds) {
        List<Long> effectiveSelection = normalizeSelection(selectedDishIds);

        List<OrderLine> lines = effectiveSelection.stream()
                .map(orderRepository::findDishById)
                .flatMap(java.util.Optional::stream)
                .map(this::toOrderLine)
                .toList();

        if (lines.isEmpty()) {
            lines = DEFAULT_SELECTION.stream()
                    .map(this::getDishDetail)
                    .map(this::toOrderLine)
                    .toList();
        }

        BigDecimal subtotal = lines.stream()
                .map(OrderLine::getLineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal tax = subtotal.multiply(TAX_RATE).setScale(0, RoundingMode.HALF_UP);
        BigDecimal serviceFee = subtotal.multiply(SERVICE_FEE_RATE).setScale(0, RoundingMode.HALF_UP);
        BigDecimal total = subtotal.add(tax).add(serviceFee);

        Set<Long> selected = lines.stream()
                .map(line -> line.getDish().getId())
                .collect(Collectors.toCollection(LinkedHashSet::new));

        return new OrderPreview(
                lines,
                selected,
                subtotal,
                tax,
                serviceFee,
                total,
                formatCurrency(subtotal),
                formatCurrency(tax),
                formatCurrency(serviceFee),
                formatCurrency(total)
        );
    }

    @Override
    public Dish getDishDetail(long dishId) {
        return orderRepository.findDishById(dishId)
                .orElseThrow(() -> new DishNotFoundException(dishId));
    }

    private List<Long> normalizeSelection(List<Long> selectedDishIds) {
        if (selectedDishIds == null || selectedDishIds.isEmpty()) {
            return DEFAULT_SELECTION;
        }
        List<Long> normalized = selectedDishIds.stream()
                .filter(Objects::nonNull)
                .distinct()
                .toList();
        return normalized.isEmpty() ? DEFAULT_SELECTION : normalized;
    }

    private OrderLine toOrderLine(Dish dish) {
        BigDecimal lineTotal = dish.getUnitPrice();
        return new OrderLine(dish, 1, lineTotal, formatCurrency(lineTotal));
    }

    private String formatCurrency(BigDecimal value) {
        NumberFormat numberFormat = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        return numberFormat.format(value);
    }
}
