package com.campusfood.vo;

import lombok.Data;

@Data
public class UserVO {
    private Long id;
    private String username;
    private String phone;
    private String avatar;
    private Integer role;
    private String token;
}
