package com.campusfood.service;

import com.campusfood.common.Result;
import com.campusfood.entity.Merchant;
import java.util.List;

public interface MerchantService {
    Result<List<Merchant>> list();
    Result<Merchant> detail(Long id);
}
