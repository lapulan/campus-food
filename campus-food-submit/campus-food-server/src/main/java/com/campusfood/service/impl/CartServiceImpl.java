package com.campusfood.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.campusfood.common.Result;
import com.campusfood.entity.Cart;
import com.campusfood.entity.Dish;
import com.campusfood.mapper.CartMapper;
import com.campusfood.mapper.DishMapper;
import com.campusfood.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {
    private final CartMapper cartMapper;
    private final DishMapper dishMapper;

    @Override
    @Transactional
    public Result<String> add(Long userId, Long dishId, Integer quantity) {
        Dish dish = dishMapper.selectById(dishId);
        if (dish == null || dish.getStatus() != 1) {
            return Result.error("菜品不存在或已下架");
        }
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, userId).eq(Cart::getDishId, dishId);
        Cart exist = cartMapper.selectOne(wrapper);
        if (exist != null) {
            exist.setQuantity(exist.getQuantity() + quantity);
            cartMapper.updateById(exist);
        } else {
            Cart cart = new Cart();
            cart.setUserId(userId);
            cart.setMerchantId(dish.getMerchantId());
            cart.setDishId(dishId);
            cart.setQuantity(quantity);
            cartMapper.insert(cart);
        }
        return Result.success("添加成功");
    }

    @Override
    public Result<Map<String, Object>> list(Long userId) {
        List<Cart> carts = cartMapper.selectByUserId(userId);
        List<Map<String, Object>> items = new ArrayList<>();
        for (Cart cart : carts) {
            Dish dish = dishMapper.selectById(cart.getDishId());
            if (dish != null) {
                Map<String, Object> item = new HashMap<>();
                item.put("cartId", cart.getId());
                item.put("dishId", dish.getId());
                item.put("dishName", dish.getName());
                item.put("price", dish.getPrice());
                item.put("image", dish.getImage());
                item.put("quantity", cart.getQuantity());
                item.put("merchantId", cart.getMerchantId());
                items.add(item);
            }
        }
        Map<String, Object> result = new HashMap<>();
        result.put("items", items);
        result.put("total", items.stream().mapToInt(i -> (Integer)i.get("quantity")).sum());
        return Result.success(result);
    }

    @Override
    public Result<String> updateQuantity(Long userId, Long cartId, Integer quantity) {
        if (quantity <= 0) {
            cartMapper.deleteById(cartId);
            return Result.success("已移除");
        }
        Cart cart = cartMapper.selectById(cartId);
        if (cart == null || !cart.getUserId().equals(userId)) {
            return Result.error("无权限");
        }
        cart.setQuantity(quantity);
        cartMapper.updateById(cart);
        return Result.success("更新成功");
    }

    @Override
    public Result<String> remove(Long userId, Long cartId) {
        Cart cart = cartMapper.selectById(cartId);
        if (cart == null || !cart.getUserId().equals(userId)) {
            return Result.error("无权限");
        }
        cartMapper.deleteById(cartId);
        return Result.success("移除成功");
    }

    @Override
    public Result<String> clear(Long userId) {
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, userId);
        cartMapper.delete(wrapper);
        return Result.success("清空成功");
    }
}
