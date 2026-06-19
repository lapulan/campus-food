package com.campusfood.service.impl;

import com.campusfood.common.Result;
import com.campusfood.entity.Merchant;
import com.campusfood.mapper.MerchantMapper;
import com.campusfood.service.MerchantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantServiceImpl implements MerchantService {
    private final MerchantMapper merchantMapper;

    @Override
    public Result<List<Merchant>> list() {
        return Result.success(merchantMapper.selectActiveList());
    }

    @Override
    public Result<Merchant> detail(Long id) {
        Merchant merchant = merchantMapper.selectById(id);
        if (merchant == null) return Result.error("商家不存在");
        return Result.success(merchant);
    }
}
