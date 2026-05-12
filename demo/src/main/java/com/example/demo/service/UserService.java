package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.UserReqestDto;
import com.example.demo.dto.UserResponseDto;

public interface UserService {

	ApiResponse<List<UserResponseDto>> getUsers(int page, int size);

	ApiResponse<UserResponseDto> getUserById(int id);

	ApiResponse<Void> batchCreateUsers(List<UserReqestDto> dtos);

	ApiResponse<UserResponseDto> getUserByUsername(String username);
	
	ApiResponse<String> registerUser(UserReqestDto user);
	
	ApiResponse<UserResponseDto> getUserByEmail(String email);
	
	ApiResponse<UserResponseDto> getUserByContactNo(String contactNo);

}
