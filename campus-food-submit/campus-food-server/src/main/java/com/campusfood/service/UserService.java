package com.campusfood.service;

import com.campusfood.common.Result;
import com.campusfood.dto.LoginDTO;
import com.campusfood.dto.RegisterDTO;
import com.campusfood.vo.UserVO;

public interface UserService {
    Result<String> register(RegisterDTO dto);
    Result<UserVO> login(LoginDTO dto);
    Result<UserVO> getUserInfo(Long userId);
}
