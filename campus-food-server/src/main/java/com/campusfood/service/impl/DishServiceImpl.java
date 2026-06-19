package com.campusfood.service.impl;

import com.campusfood.common.Result;
import com.campusfood.entity.Category;
import com.campusfood.entity.Dish;
import com.campusfood.mapper.CategoryMapper;
import com.campusfood.mapper.DishMapper;
import com.campusfood.service.DishService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DishServiceImpl implements DishService {
    private final DishMapper dishMapper;
    private final CategoryMapper categoryMapper;

    @Override
    public Result<List<Dish>> listByMerchant(Long merchantId) {
        return Result.success(dishMapper.selectByMerchantId(merchantId));
    }

    @Override
    public Result<List<Category>> categoryList(Long merchantId) {
        return Result.success(categoryMapper.selectByMerchantId(merchantId));
    }
}
