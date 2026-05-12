package com.example.demo.validator;

import com.example.demo.dto.UserReqestDto;

public class UserValidation {

	    public static boolean isUserValid(UserReqestDto user) {

	        if (user == null) {
	            return false;
	        }

	        return isValidName(user.getName()) &&
	               isValidUsername(user.getUsername()) &&
	               isValidContactNo(user.getContactNo());
	    }

	    public static boolean isValidName(String name) {

	        if (name == null) {
	            return false;
	        }

	        String regex = "^[A-Za-z ]{2,50}$";

	        return name.matches(regex);
	    }

	    public static boolean isValidUsername(String username) {

	        if (username == null) {
	            return false;
	        }

	        String regex = "^[a-zA-Z0-9_]{4,20}$";

	        return username.matches(regex);
	    }

	    public static void validateEmail(String email) {

	        if (email == null || email.isBlank()) {
	            throw new IllegalArgumentException("Email cannot be empty");
	        }

	        if (email.length() > 100) {
	            throw new IllegalArgumentException(
	                    "Email cannot exceed 100 characters"
	            );
	        }

	        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

	        if (!email.matches(regex)) {
	            throw new IllegalArgumentException(
	                    "Invalid email format"
	            );
	        }
	    }

	    public static boolean isValidContactNo(String contactNo) {

	        if (contactNo == null) {
	            return false;
	        }

	        // Indian mobile number validation
	        // Starts with 6-9 and total 10 digits
	        String regex = "^[6-9][0-9]{9}$";

	        return contactNo.matches(regex);
	    }
}
