package com.campusfood.service;

import com.campusfood.common.Result;
import com.campusfood.entity.Category;
import com.campusfood.entity.Dish;
import java.util.List;

public interface DishService {
    Result<List<Dish>> listByMerchant(Long merchantId);
    Result<List<Category>> categoryList(Long merchantId);
}
