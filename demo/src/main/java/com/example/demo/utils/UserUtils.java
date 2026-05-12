package com.example.demo.utils;

import com.example.demo.dto.UserReqestDto;

public class UserUtils {
	
	public static String removeWhiteSpaceFromString(String str) {
		String result = str.trim();
		return result;
	}

	public static boolean isCorrectLengthOfString(String str) {
		if (str.length() <= 100) {
			return true;
		}
		return false;
	}
}
