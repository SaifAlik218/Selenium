package com.gofood.Utility;

import java.util.HashMap;
import java.util.Map;

public class TestDataUtils {
	private static Map<String, String> LOGIN_DATA() {
		Map<String, String> user1 = new HashMap<String, String>();
		user1.put("phoneNumber", "3626483168");
		user1.put("otp", "1234");
		return user1;
	}

	private static Map<String, String> SEARCH_AREA() {
		Map<String, String> area = new HashMap<String, String>();
		area.put("jakarta", "jakarta");
		area.put("bali", "bali");
		area.put("yogyakarta", "yogyakarta");
		return area;
	}

	public static String getPhoneNumber() {
		return LOGIN_DATA().get("phoneNumber");
	}

	public static String getOTP() {
		return LOGIN_DATA().get("otp");
	}

	public static String getJakartaArea() {
		return SEARCH_AREA().get("jakarta");
	}

	public static String getBaliArea() {
		return SEARCH_AREA().get("bali");
	}

	public static String getYogyakartaArea() {
		return SEARCH_AREA().get("yogyakarta");
	}

}
