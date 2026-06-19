package com.campusfood.service;

import com.campusfood.common.Result;
import java.util.List;
import java.util.Map;

public interface OrderService {
    Result<String> create(Long userId, String address, String remark);
    Result<List<Map<String, Object>>> list(Long userId);
    Result<Map<String, Object>> detail(Long userId, Long orderId);
    Result<String> updateStatus(Long orderId, Integer status);
}
