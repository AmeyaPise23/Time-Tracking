package com.example.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dao.UserRespository;          // ✅ inject interface, not implementation
import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.UserReqestDto;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.exception.GlobalExceptionHandler;
import com.example.demo.exception.ResourceNotFoundException; // ✅ missing import added
import com.example.demo.model.User;
import com.example.demo.utils.UserUtils;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImp implements UserService {

    private final UserRespository userRepository;
    private PasswordEncoder passwordEncoder;
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);


    public UserServiceImp(UserRespository userRepository,PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<UserResponseDto> getUserById(int id) {
        // ✅ findById already returns Optional<UserResponseDto> — no toDTO needed
        return userRepository.findById(id)
            .map(ApiResponse::ok)
            .orElseThrow(() -> new ResourceNotFoundException("User", id));
    }
    
    @Override
	@Transactional(readOnly = true)
	public ApiResponse<UserResponseDto> getUserByUsername(String username) {
    	
		String result = UserUtils.removeWhiteSpaceFromString(username);
		
		if(userRepository.checkUsernameIsPresent(result) && UserUtils.isCorrectLengthOfString(result)) {
			return userRepository.findByUsername(result).map(ApiResponse::ok)
				.orElseThrow(() -> new ResourceNotFoundException("User",username));	
		}
		else {
			return  ApiResponse.error("Invalid Username", " Please enter valid username.");
		}
	}

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<List<UserResponseDto>> getUsers(int page, int size) {
        validatePagination(page, size);

        List<UserResponseDto> users = userRepository.findAllPaginated(page, size);
        long total = userRepository.countAll();

        ApiResponse.PageMeta meta = ApiResponse.PageMeta.builder()
            .page(page)
            .size(size)
            .totalElements(total)
            .totalPages((int) Math.ceil((double) total / size))
            .build();

        // ✅ users is already List<UserResponseDto> — no mapping needed
        return ApiResponse.ok(users, meta);
    }

    @Override
    @Transactional(
        rollbackFor = Exception.class,
        timeout = 30
    )
    public ApiResponse<Void> batchCreateUsers(List<UserReqestDto> dtos) { // ✅ correct input type
        if (dtos.size() > 1000) {
            throw new IllegalArgumentException("Batch size cannot exceed 1000");
        }

        userRepository.batchInsert(dtos); // ✅ pass dtos directly, no conversion needed

        log.info("Successfully batch-created {} users", dtos.size());
        return ApiResponse.ok(null);
    }

    private void validatePagination(int page, int size) {
        if (page < 0) throw new IllegalArgumentException("Page cannot be negative");
        if (size < 1 || size > 100) throw new IllegalArgumentException("Size must be between 1 and 100");
    }

   
    
    private UserResponseDto toDTO(User user) {
        return UserResponseDto.builder()
            .id(user.getId())
            .name(user.getName())
            .username(user.getUsername())
            .email(user.getEmail())
				.contactNo(user.getContactNo()).userType(user.getUser_type()).build();
	}

	@Override
	public ApiResponse<String> registerUser(UserReqestDto user) {
		if (userRepository.getUserByEmail(user.getEmail()).isPresent()) {

			return ApiResponse.error("User registration failed", "Email already exists");
		}

		if (userRepository.getUserByContactNo(user.getContactNo()).isPresent()) {

			return ApiResponse.error("User registration failed", "Contact number already exists");
		}
		String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
		userRepository.save(user);

		return ApiResponse.ok("User saved successfully");
	}

	@Override
	public ApiResponse<UserResponseDto> getUserByEmail(String email) {
		Optional<UserResponseDto> userByEmail = userRepository.getUserByEmail(email);
		return ApiResponse.ok(userByEmail.get());
	}

	@Override
	public ApiResponse<UserResponseDto> getUserByContactNo(String contactNo) {
		Optional<UserResponseDto> userByEmail = userRepository.getUserByEmail(contactNo);
		return ApiResponse.ok(userByEmail.get());
	}

}