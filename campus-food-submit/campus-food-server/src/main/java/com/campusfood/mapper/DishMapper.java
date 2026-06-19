package com.campusfood.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.campusfood.entity.Dish;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface DishMapper extends BaseMapper<Dish> {
    @Select("SELECT * FROM dish WHERE merchant_id = #{merchantId} AND status = 1")
    List<Dish> selectByMerchantId(Long merchantId);
}
