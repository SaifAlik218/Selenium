package com.gofood.TestCases;

import org.testng.annotations.Test;

import com.gofood.BaseTest.BaseTest;
import com.gofood.PageUtility.LoginPage;
import com.gofood.PageUtility.SearchLocationPage;
import com.gofood.PageUtility.SearchRestroPage;
import com.gofood.PageUtility.SelectDishPage;
import com.gofood.Utility.CommonFlowUtils;
import com.gofood.Utility.TestDataUtils;

public class SearchPlaceAndSelectRestroTest extends BaseTest {

	@Test(priority = 1)
	public void searchPlace() {
		CommonFlowUtils.searchAndSelectLocation(TestDataUtils.getJakartaArea());
	}

	@Test(priority = 2)
	public void selectRestro() {
		CommonFlowUtils.selectRestroAndDish();
//		new LoginPage().clickAcceptCookies();
		new SelectDishPage().addToCart().loginToButton();
		
	}

	@Test(priority = 3)
	public void loginToAccount() {
		CommonFlowUtils.loginToAccount(TestDataUtils.getPhoneNumber(),
				TestDataUtils.getOTP());
	}
}
