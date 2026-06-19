package com.campusfood.controller;

import com.campusfood.common.Result;
import com.campusfood.entity.Merchant;
import com.campusfood.service.MerchantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/merchant")
@RequiredArgsConstructor
public class MerchantController {
    private final MerchantService merchantService;

    @GetMapping("/list")
    public Result<List<Merchant>> list() {
        return merchantService.list();
    }

    @GetMapping("/detail/{id}")
    public Result<Merchant> detail(@PathVariable Long id) {
        return merchantService.detail(id);
    }
}
