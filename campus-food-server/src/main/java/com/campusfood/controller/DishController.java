package com.campusfood.controller;

import com.campusfood.common.Result;
import com.campusfood.entity.Category;
import com.campusfood.entity.Dish;
import com.campusfood.service.DishService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/dish")
@RequiredArgsConstructor
public class DishController {
    private final DishService dishService;

    @GetMapping("/list/{merchantId}")
    public Result<List<Dish>> listByMerchant(@PathVariable Long merchantId) {
        return dishService.listByMerchant(merchantId);
    }

    @GetMapping("/category/{merchantId}")
    public Result<List<Category>> categoryList(@PathVariable Long merchantId) {
        return dishService.categoryList(merchantId);
    }
}
