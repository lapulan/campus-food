package com.campusfood.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.campusfood.common.Result;
import com.campusfood.entity.*;
import com.campusfood.mapper.*;
import com.campusfood.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderMapper orderMapper;
    private final OrderDetailMapper orderDetailMapper;
    private final CartMapper cartMapper;
    private final DishMapper dishMapper;
    private final MerchantMapper merchantMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result<String> create(Long userId, String address, String remark) {
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, userId);
        List<Cart> cartList = cartMapper.selectList(wrapper);
        if (cartList == null || cartList.isEmpty()) {
            return Result.error("购物车为空，无法下单");
        }
        BigDecimal total = BigDecimal.ZERO;
        for (Cart c : cartList) {
            Dish d = dishMapper.selectById(c.getDishId());
            if (d != null) {
                total = total.add(d.getPrice().multiply(new BigDecimal(c.getQuantity())));
            }
        }
        Orders order = new Orders();
        order.setUserId(userId);
        order.setMerchantId(cartList.get(0).getMerchantId());
        order.setOrderNo("CF" + UUID.randomUUID().toString().replace("-", "").substring(0, 16));
        order.setTotalAmount(total);
        order.setStatus(1);
        order.setAddress(address);
        order.setRemark(remark);
        order.setCreateTime(LocalDateTime.now());
        order.setPayTime(LocalDateTime.now());
        orderMapper.insert(order);
        for (Cart c : cartList) {
            Dish d = dishMapper.selectById(c.getDishId());
            OrderDetail detail = new OrderDetail();
            detail.setOrderId(order.getId());
            detail.setDishId(c.getDishId());
            detail.setDishName(d != null ? d.getName() : "");
            detail.setPrice(d != null ? d.getPrice() : BigDecimal.ZERO);
            detail.setQuantity(c.getQuantity());
            orderDetailMapper.insert(detail);
        }
        cartMapper.delete(wrapper);
        return Result.success(order.getOrderNo());
    }

    @Override
    public Result<List<Map<String, Object>>> list(Long userId) {
        List<Orders> orders = orderMapper.selectByUserId(userId);
        List<Map<String, Object>> result = new ArrayList<>();
        for (Orders o : orders) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", o.getId());
            map.put("orderNo", o.getOrderNo());
            map.put("totalAmount", o.getTotalAmount());
            map.put("status", o.getStatus());
            map.put("address", o.getAddress());
            map.put("createTime", o.getCreateTime());
            Merchant m = merchantMapper.selectById(o.getMerchantId());
            map.put("merchantName", m != null ? m.getName() : "");
            List<OrderDetail> details = orderDetailMapper.selectByOrderId(o.getId());
            map.put("details", details);
            result.add(map);
        }
        return Result.success(result);
    }

    @Override
    public Result<Map<String, Object>> detail(Long userId, Long orderId) {
        Orders order = orderMapper.selectById(orderId);
        if (order == null || !order.getUserId().equals(userId)) {
            return Result.error("订单不存在");
        }
        Map<String, Object> map = new HashMap<>();
        map.put("id", order.getId());
        map.put("orderNo", order.getOrderNo());
        map.put("totalAmount", order.getTotalAmount());
        map.put("status", order.getStatus());
        map.put("address", order.getAddress());
        map.put("remark", order.getRemark());
        map.put("createTime", order.getCreateTime());
        Merchant m = merchantMapper.selectById(order.getMerchantId());
        map.put("merchantName", m != null ? m.getName() : "");
        map.put("details", orderDetailMapper.selectByOrderId(order.getId()));
        return Result.success(map);
    }

    @Override
    public Result<String> updateStatus(Long orderId, Integer status) {
        Orders order = orderMapper.selectById(orderId);
        if (order == null) return Result.error("订单不存在");
        order.setStatus(status);
        orderMapper.updateById(order);
        return Result.success("更新成功");
    }
}
