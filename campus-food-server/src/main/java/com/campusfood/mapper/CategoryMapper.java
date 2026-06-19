package com.campusfood.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.campusfood.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface CategoryMapper extends BaseMapper<Category> {
    @Select("SELECT * FROM category WHERE merchant_id = #{merchantId} ORDER BY sort_order")
    List<Category> selectByMerchantId(Long merchantId);
}
