package com.example.demo.dao;

import java.util.List;
import java.util.Optional;
import java.time.Instant;
import java.util.Collections;
import java.util.function.Consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.UserReqestDto;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.exception.GlobalExceptionHandler;
import com.example.demo.mapper.UserEntityRowMapper;
import com.example.demo.mapper.UserRowMapper;
import com.example.demo.model.User;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Repository
@Slf4j
@RequiredArgsConstructor
public class UserRepositoryImp implements UserRespository {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);


	private static final int ApiResponse = 0;


    private final NamedParameterJdbcTemplate jdbc;
    private final UserRowMapper userRowMapper;    
    private final UserEntityRowMapper userEntityRowMapper;     
    
    
    public UserRepositoryImp(NamedParameterJdbcTemplate jdbc, UserRowMapper userRowMapper,
    		UserEntityRowMapper userEntityRowMapper) {
    	super();
    	this.jdbc = jdbc;
    	this.userRowMapper = userRowMapper;
    	this.userEntityRowMapper = userEntityRowMapper;
    }
    
    // ────────────────────────────────────────
    // PATTERN 1: Single record fetch
    // ────────────────────────────────────────
    @Override
	public Optional<UserResponseDto> findById(int id) {
    	String sql = "SELECT id, name, username, email, contact_no, enabled "
    			+ "FROM `user` "
    			+ "WHERE id = :id";
    	MapSqlParameterSource params = new MapSqlParameterSource()
    			.addValue("id", id);
    	try {
    		 UserResponseDto user = jdbc.queryForObject(sql, params, userRowMapper);
    		 return Optional.ofNullable(user);
    	}catch(EmptyResultDataAccessException e) {
    		return Optional.empty();
    	}
	}    
    

    // ────────────────────────────────────────
    // PATTERN 2: Paginated list
    // ────────────────────────────────────────
    @Override
    public List<UserResponseDto> findAllPaginated(int page, int size) {

        long offset = (long) page * size;

        String sql = """
            SELECT id, name, username, email, contact_no 
            FROM `user` 
            WHERE enabled = 0 
            ORDER BY id 
            LIMIT :limit OFFSET :offset
            """;

        MapSqlParameterSource params = new MapSqlParameterSource()
            .addValue("limit", size)
            .addValue("offset", offset);

        return jdbc.query(sql, params, userRowMapper);
    }
    
    // ────────────────────────────────────────
    // PATTERN 3: Batch fetch by IDs
    // ────────────────────────────────────────
    @Override
    public List<UserResponseDto> findByIds(List<Integer> ids) {

        String sql = """
            SELECT id, name, username, email, contact_no
            FROM `user`
            WHERE id IN (:ids) AND enabled = 0
            """;

        MapSqlParameterSource params = new MapSqlParameterSource("ids", ids);

        return jdbc.query(sql, params, userRowMapper);
    }

    // ────────────────────────────────────────
    // PATTERN 4: Count query
    // ────────────────────────────────────────
    @Override
    public long countAll() {
        String sql = "SELECT COUNT(*) FROM `user` WHERE enabled=0";

        Long count = jdbc.queryForObject(sql, new MapSqlParameterSource(), Long.class);

        return count != null ? count : 0L;
    }

    // ────────────────────────────────────────
    // PATTERN 5: Batch insert
    // ────────────────────────────────────────
    @Override
    public void batchInsert(List<UserReqestDto> users) {

        String sql = """
            INSERT INTO `user` (username, email, status, created_at)
            VALUES (:username, :email, :status, :createdAt)
            """;

        SqlParameterSource[] batchParams = users.stream()
            .map((UserReqestDto user) -> new MapSqlParameterSource()
            	.addValue("id", user.getId())
                .addValue("username",  user.getUsername())
                .addValue("email",     user.getEmail())
                .addValue("name",    user.getName())
                .addValue("contactNo", user.getContactNo()))
            .toArray(SqlParameterSource[]::new);

        jdbc.batchUpdate(sql, batchParams);

        log.info("Batch inserted {} users", users.size());
    }

    // ────────────────────────────────────────
    // PATTERN 6: Streaming large result set
    // ────────────────────────────────────────
    
    @Override
    public void streamAllUsers(Consumer<User> userConsumer) {
        String sql = """
            SELECT id, name, username, email, contact_no,
            FROM `user`
            WHERE enabled = 0
            """;

        jdbc.query(sql, new MapSqlParameterSource(), (ResultSetExtractor<Void>) rs -> {
            while (rs.next()) {
				userConsumer.accept(userEntityRowMapper.mapRow(rs, rs.getRow())); // ✅
            }
            return null;
        });
    }

	@Override
	public Optional<UserResponseDto> findByUsername(String username) {
		String sql = "SELECT id, name, username, email, contact_no"
				+ " FROM `user` "
				+ "WHERE username = :username";
	    MapSqlParameterSource params = new MapSqlParameterSource("username",username);
	    
	    try {
	    	 UserResponseDto user = jdbc.queryForObject(sql, params, userRowMapper);
	         return Optional.ofNullable(user);
	     } catch (EmptyResultDataAccessException e) {
	         return Optional.empty();
	     }
	}

	@Override
	public boolean checkUsernameIsPresent(String username) {

	    String sql = "SELECT COUNT(*) FROM `user` WHERE username = :username and enabled = 0";

	    MapSqlParameterSource params = new MapSqlParameterSource("username", username);

	    Integer count = jdbc.queryForObject(sql, params, Integer.class);

	    return count != null && count > 1;
	}

	@Override
	public ApiResponse<String> save(UserReqestDto user) {
		String sql = "INSERT INTO `user` (name, username, email,contact_no, user_type)\r\n"
				+ " VALUES (:name ,:username, :email, :contactNo, :user_type)";
		
	    MapSqlParameterSource Params = new MapSqlParameterSource()
	    		.addValue("name", user.getName())
	    		.addValue("username", user.getUsername())
	    		.addValue("email", user.getEmail())
	    		.addValue("contactNo", user.getContactNo())
	    		.addValue("user_type", user.getUser_type())
	    		.addValue("password", user.getPassword());
	    
	    jdbc.update(sql, Params);
        
	    return ApiResponse.builder()
	            .success(true)
	            .message("User saved successfully")
	            .timestamp(Instant.now())
	            .build();
	    		
	}

	@Override
	public Optional<UserResponseDto> getUserByEmail(String email) {
		String sql = "SELECT id, name, username, email, contact_no " +
                "FROM user " +
                "WHERE email = :email";
		
		MapSqlParameterSource params = new MapSqlParameterSource().addValue("email", email);
		
		try {
	        UserResponseDto user = jdbc.queryForObject(sql, params, userRowMapper);
	        return Optional.ofNullable(user);

	    } catch (EmptyResultDataAccessException e) {
	        return Optional.empty();
	    }
	}

	@Override
	public Optional<UserResponseDto> getUserByContactNo(String contactNo) {
		 String sql = "SELECT id, name, username, email, contact_no " +
                 "FROM user " +
                 "WHERE contact_no = :contactNo";

    MapSqlParameterSource params =
            new MapSqlParameterSource()
                    .addValue("contactNo", contactNo);

    try {

        UserResponseDto user = jdbc.queryForObject(sql, params, userRowMapper);

        return Optional.ofNullable(user);

    } catch (EmptyResultDataAccessException e) {

        return Optional.empty();
    }
	}
	
    
}
