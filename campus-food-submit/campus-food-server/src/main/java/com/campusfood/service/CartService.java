package com.campusfood.service;

import com.campusfood.common.Result;
import java.util.Map;

public interface CartService {
    Result<String> add(Long userId, Long dishId, Integer quantity);
    Result<Map<String, Object>> list(Long userId);
    Result<String> updateQuantity(Long userId, Long cartId, Integer quantity);
    Result<String> remove(Long userId, Long cartId);
    Result<String> clear(Long userId);
}
