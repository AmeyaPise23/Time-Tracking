package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.TaskRequestDto;
import com.example.demo.dto.TaskResponseDto;
import com.example.demo.model.User;

@RestController
@RequestMapping("/task")
public class TaskController {

	@PostMapping("/create")
	public ResponseEntity<ApiResponse<String>> create(@RequestBody TaskRequestDto task){
		return null;
	}
	
	@GetMapping("/task-list.json")
	public ResponseEntity<ApiResponse<List<TaskResponseDto>>> getAllTask() {

		//taskService.getAllTasks();
	    List<TaskResponseDto> tasks = null; // fetch from service
	    return ResponseEntity.ok(ApiResponse.ok(tasks));
	}
	
	@GetMapping("/assigned-task.json")
	public ResponseEntity<ApiResponse<List<TaskResponseDto>>> getAssignedTask(@AuthenticationPrincipal User userDetails){
		int userId = 0;//userDetails.getId();
		return null;
	}
}
