package com.portfolio.backend.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.portfolio.backend.dto.UserRequestDto;
import com.portfolio.backend.dto.UserResponseDto;
import com.portfolio.backend.entity.User;


public interface UserService {
	User save(User user);
	UserResponseDto createUser(UserRequestDto dto);
	List<UserResponseDto> getAllUsers();
	UserResponseDto getUserById(Long id);
	
	UserResponseDto updateUser(Long id, UserRequestDto dto);

    void deleteUser(Long id);
    
    UserResponseDto patchUser(Long id, UserRequestDto dto);
    
    Page<UserResponseDto> getUsers(int page, int size, String sortBy);


}
