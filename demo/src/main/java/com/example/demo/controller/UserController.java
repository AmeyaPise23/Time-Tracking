package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.UserReqestDto;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;
	
    public UserController(UserService userService) {
        this.userService = userService;
    }

	@GetMapping("/getUsers.json")
	public ResponseEntity<ApiResponse<List<UserResponseDto>>> userList(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size){
		
		ApiResponse<List<UserResponseDto>> response = userService.getUsers(page, size);
		return ResponseEntity.ok(response);
	}
	
	@PostMapping("/save")
	public ResponseEntity<ApiResponse<String>> saveUser(
	        @RequestBody UserReqestDto requestDto) {

	    ApiResponse<String> response =
	            userService.registerUser(requestDto);

	    return ResponseEntity.ok(response);
	}
}
