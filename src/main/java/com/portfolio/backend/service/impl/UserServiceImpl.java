package com.portfolio.backend.service.impl;


//import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.portfolio.backend.dto.UserRequestDto;
import com.portfolio.backend.dto.UserResponseDto;
import com.portfolio.backend.entity.User;
import com.portfolio.backend.exception.ResourceNotFoundException;
import com.portfolio.backend.exception.UserNotFoundException;
import com.portfolio.backend.repository.UserRepository;
import com.portfolio.backend.service.UserService;

import jakarta.transaction.Transactional;

@Service
public class UserServiceImpl implements UserService{
	
	
	private final UserRepository repo;
	
	public UserServiceImpl(UserRepository repo) {
		this.repo=repo;
	}

	@Override
	public User save(User user) {
		return repo.save(user);
	}

	@Override
	public UserResponseDto createUser(UserRequestDto dto) {
		User user =new User();
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		
		User saved = repo.save(user);
		
		UserResponseDto responseDto =new UserResponseDto();
		
		responseDto.setId(saved.getId());
		responseDto.setName(saved.getName());
		responseDto.setEmail(saved.getEmail());
		
		return responseDto;
		
	}

	@Override
	public List<UserResponseDto> getAllUsers() {
		
		return repo.findAll()
				.stream()
				.map(user -> {
                    UserResponseDto dto = new UserResponseDto();
                    dto.setId(user.getId());
                    dto.setName(user.getName());
                    dto.setEmail(user.getEmail());
                    return dto;
                })
                .toList();
				
	}

	@Override
	public UserResponseDto getUserById(Long id) {
	    User user = repo.findById(id)
	        .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id)
	                );

	    return new UserResponseDto(
	        user.getId(),
	        user.getName(),
	        user.getEmail()
	    );
	}

	@Transactional
	@Override
	public UserResponseDto updateUser(Long id, UserRequestDto dto) {
		
		User user =repo.findById(id).orElseThrow(()->
		new UsernameNotFoundException("User not found with id: " + id));
		
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		
		User updatedUser = repo.save(user);
		
		
		return new UserResponseDto(
				updatedUser.getId(),
				updatedUser.getName(),
				updatedUser.getEmail()
				);
	}

	@Override
	public void deleteUser(Long id) {
		User user =repo.findById(id).orElseThrow(()->
			new UserNotFoundException("User not found with id: "+id));
		
		repo.delete(user);
		
	}

	@Override
	public UserResponseDto patchUser(Long id, UserRequestDto dto) {
		User user = repo.findById(id)
	            .orElseThrow(() ->
	                new UserNotFoundException("User not found with id: " + id));

		if(dto.getName()!= null)
			user.setName(dto.getName());
		
		if (dto.getEmail() != null)
	        user.setEmail(dto.getEmail());
		return new UserResponseDto(
	            user.getId(),
	            user.getName(),
	            user.getEmail()
	    );
	}

	@Override
	public Page<UserResponseDto> getUsers(int page, int size, String sortBy) {

	    Sort sort = Sort.by(Sort.Direction.ASC, sortBy);
	    Pageable pageable = PageRequest.of(page, size, sort);

	    return repo.findAll(pageable)
	            .map(user -> new UserResponseDto(
	                    user.getId(),
	                    user.getName(),
	                    user.getEmail()
	            ));
	}


}
