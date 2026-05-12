package com.example.demo.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.example.demo.dto.UserResponseDto;
import com.example.demo.model.User;
//mapper/UserRowMapper.java — ALWAYS use a dedicated RowMapper, never inline lambdas for complex objects
@Component
public class UserRowMapper implements RowMapper<UserResponseDto> {

	@Override
    public UserResponseDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        UserResponseDto user = new UserResponseDto();
        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setEmail(rs.getString("email"));
        return user;
    }
}