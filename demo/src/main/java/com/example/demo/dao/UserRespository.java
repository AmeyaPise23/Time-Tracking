package com.example.demo.dao;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.UserReqestDto;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.model.User;

public interface UserRespository {
	public Optional<UserResponseDto> findById(int id);
	
	public List<UserResponseDto> findAllPaginated(int page, int size);
	
	public List<UserResponseDto> findByIds(List<Integer> ids) ;
	
	public void batchInsert(List<UserReqestDto> users);
	
	public long countAll();
	
	void streamAllUsers(Consumer<User> userConsumer);	
	
	public Optional<UserResponseDto> findByUsername(String username);
	
	public boolean checkUsernameIsPresent(String username);
	
	public ApiResponse<String> save(UserReqestDto user);
	
	public Optional<UserResponseDto> getUserByEmail(String Username);
	
	public Optional<UserResponseDto> getUserByContactNo(String contactNo);

}
