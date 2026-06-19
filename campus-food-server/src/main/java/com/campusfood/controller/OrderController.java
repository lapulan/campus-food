package com.campusfood.controller;

import com.campusfood.common.Result;
import com.campusfood.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/create")
    public Result<String> create(HttpServletRequest request,
                                  @RequestParam String address,
                                  @RequestParam(required = false) String remark) {
        Long userId = (Long) request.getAttribute("userId");
        return orderService.create(userId, address, remark);
    }

    @GetMapping("/list")
    public Result<List<Map<String, Object>>> list(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        return orderService.list(userId);
    }

    @GetMapping("/detail/{orderId}")
    public Result<Map<String, Object>> detail(HttpServletRequest request, @PathVariable Long orderId) {
        Long userId = (Long) request.getAttribute("userId");
        return orderService.detail(userId, orderId);
    }

    @PutMapping("/status/{orderId}")
    public Result<String> updateStatus(@PathVariable Long orderId, @RequestParam Integer status) {
        return orderService.updateStatus(orderId, status);
    }
}
