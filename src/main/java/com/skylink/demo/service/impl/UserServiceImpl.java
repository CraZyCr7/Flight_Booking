package com.skylink.demo.service.impl;

import com.skylink.demo.dto.UserDto;
import com.skylink.demo.entity.User;
import com.skylink.demo.exception.BadRequestException;
import com.skylink.demo.exception.ResourceNotFoundException;
import com.skylink.demo.repository.UserRepository;
import com.skylink.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserDto register(UserDto dto) {
        userRepository.findByEmail(dto.getEmail()).ifPresent(u -> {
            throw new BadRequestException("Email already exists");
        });

        User user = User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .phone(dto.getPhone())
                .role(User.Role.CUSTOMER)
                .build();

        User saved = userRepository.save(user);
        dto.setId(saved.getId());
        dto.setPassword(null); // do not return password
        return dto;
    }

    @Override
    public UserDto getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        return dto;
    }

    @Override
    public UserDto update(Long id, UserDto dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setName(dto.getName());
        user.setPhone(dto.getPhone());
        User updated = userRepository.save(user);

        UserDto res = new UserDto();
        res.setId(updated.getId());
        res.setName(updated.getName());
        res.setEmail(updated.getEmail());
        res.setPhone(updated.getPhone());
        return res;
    }

    @Override
    public UserDto login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BadRequestException("Invalid credentials"));
        if (!user.getPassword().equals(password)) {
            throw new BadRequestException("Invalid credentials");
        }
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        return dto;
    }
}
