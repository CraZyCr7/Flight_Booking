package com.skylink.demo.service;

import com.skylink.demo.dto.UserDto;

public interface UserService {
    UserDto register(UserDto dto);
    UserDto getById(Long id);
    UserDto update(Long id, UserDto dto);
    UserDto login(String email, String password);
}
