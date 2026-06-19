package com.campusfood.common;

import org.apache.commons.codec.digest.DigestUtils;

public class MD5Util {
    private static final String SALT = "campus_food_2024";

    public static String encrypt(String password) {
        return DigestUtils.md5Hex(password + SALT);
    }
}
