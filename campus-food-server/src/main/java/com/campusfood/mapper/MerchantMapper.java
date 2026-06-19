package com.campusfood.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.campusfood.entity.Merchant;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface MerchantMapper extends BaseMapper<Merchant> {
    @Select("SELECT * FROM merchant WHERE status = 1 ORDER BY rating DESC")
    List<Merchant> selectActiveList();
}
