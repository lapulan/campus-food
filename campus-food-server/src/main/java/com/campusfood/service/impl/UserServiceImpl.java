package com.campusfood.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.campusfood.common.JwtUtil;
import com.campusfood.common.MD5Util;
import com.campusfood.common.Result;
import com.campusfood.dto.LoginDTO;
import com.campusfood.dto.RegisterDTO;
import com.campusfood.entity.User;
import com.campusfood.mapper.UserMapper;
import com.campusfood.service.UserService;
import com.campusfood.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;

    @Override
    public Result<String> register(RegisterDTO dto) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getPhone, dto.getPhone());
        if (userMapper.selectCount(wrapper) > 0) {
            return Result.error("手机号已注册");
        }
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPhone(dto.getPhone());
        user.setPassword(MD5Util.encrypt(dto.getPassword()));
        user.setRole(0);
        user.setStatus(1);
        userMapper.insert(user);
        return Result.success("注册成功");
    }

    @Override
    public Result<UserVO> login(LoginDTO dto) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getPhone, dto.getPhone());
        User user = userMapper.selectOne(wrapper);
        if (user == null) {
            return Result.error("用户不存在");
        }
        if (!MD5Util.encrypt(dto.getPassword()).equals(user.getPassword())) {
            return Result.error("密码错误");
        }
        if (user.getStatus() == 0) {
            return Result.error("账号已被禁用");
        }
        UserVO vo = new UserVO();
        BeanUtils.copyProperties(user, vo);
        vo.setToken(JwtUtil.generateToken(user.getId(), user.getUsername()));
        return Result.success(vo);
    }

    @Override
    public Result<UserVO> getUserInfo(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) return Result.error("用户不存在");
        UserVO vo = new UserVO();
        BeanUtils.copyProperties(user, vo);
        return Result.success(vo);
    }
}
