package com.Selenium.AutomationExercise.Utility;

public class SignupTestData 
{
		public static String userName;
		public static String password;
		public static String dayIndex;
		public static String month;
		public static String year;
		public static String lastName;
		public static String companyDomainName;
		public static String address;
		public static String country;
		public static String stateName;
		public static String cityName;
		public static String zipCodeValue;
		public static String mobileNumber;

		public SignupTestData(String userName, String password, String dayIndex, String month, String year, String lastName,
				String companyDomainName, String address, String country, String stateName, String cityName,
				String zipCodeValue, String mobileNumber) {
			this.userName = userName;
			this.password = password;
			this.dayIndex = dayIndex;
			this.month = month;
			this.year = year;
			this.lastName = lastName;
			this.companyDomainName = companyDomainName;
			this.address = address;
			this.country = country;
			this.stateName = stateName;
			this.cityName = cityName;
			this.zipCodeValue = zipCodeValue;
			this.mobileNumber = mobileNumber;
		}
}
