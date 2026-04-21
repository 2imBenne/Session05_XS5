package com.restaurant.bai5.repository;

import com.restaurant.bai5.model.Dish;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryOrderRepository implements OrderRepository {
    private final Map<Long, Dish> dishStore = new LinkedHashMap<>();

    public InMemoryOrderRepository() {
        dishStore.put(1L, new Dish(
                1L,
                "Pho Bo Signature",
                "Nuoc dung trong, thit bo mem, banh pho tuoi",
                "Mon nuoc",
                "Mild",
                8,
                new BigDecimal("85000")
        ));
        dishStore.put(2L, new Dish(
                2L,
                "Bun Cha Ha Noi",
                "Cha nuong than hoa, nuoc mam toi ot, bun tuoi",
                "Mon kho",
                "Medium",
                12,
                new BigDecimal("92000")
        ));
        dishStore.put(3L, new Dish(
                3L,
                "Com Ga Nuong Sa",
                "Ga nuong sa, com nong, salad dua leo",
                "Com",
                "Mild",
                10,
                new BigDecimal("78000")
        ));
        dishStore.put(4L, new Dish(
                4L,
                "Lau Thai Mini",
                "Lau thai tom muc, vi chua cay dac trung",
                "Lau",
                "Hot",
                14,
                new BigDecimal("145000")
        ));
        dishStore.put(5L, new Dish(
                5L,
                "Tra Dao Cam Sa",
                "Tra dao mat lanh, huong sa thanh",
                "Do uong",
                "None",
                3,
                new BigDecimal("39000")
        ));
    }

    @Override
    public List<Dish> findAllDishes() {
        return new ArrayList<>(dishStore.values());
    }

    @Override
    public Optional<Dish> findDishById(long dishId) {
        return Optional.ofNullable(dishStore.get(dishId));
    }
}
