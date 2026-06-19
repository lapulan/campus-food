package com.campusfood.controller;

import com.campusfood.common.Result;
import com.campusfood.service.CartService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @PostMapping("/add")
    public Result<String> add(HttpServletRequest request,
                               @RequestParam Long dishId,
                               @RequestParam(defaultValue = "1") Integer quantity) {
        Long userId = (Long) request.getAttribute("userId");
        return cartService.add(userId, dishId, quantity);
    }

    @GetMapping("/list")
    public Result<Map<String, Object>> list(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        return cartService.list(userId);
    }

    @PutMapping("/update/{cartId}")
    public Result<String> updateQuantity(HttpServletRequest request,
                                          @PathVariable Long cartId,
                                          @RequestParam Integer quantity) {
        Long userId = (Long) request.getAttribute("userId");
        return cartService.updateQuantity(userId, cartId, quantity);
    }

    @DeleteMapping("/remove/{cartId}")
    public Result<String> remove(HttpServletRequest request, @PathVariable Long cartId) {
        Long userId = (Long) request.getAttribute("userId");
        return cartService.remove(userId, cartId);
    }

    @DeleteMapping("/clear")
    public Result<String> clear(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        return cartService.clear(userId);
    }
}
