package all_tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Basetest;
import all_pages.Login_page;

public class Login_tests extends Basetest {
	Login_page p;

	private String INVENTORY_PAGE_URL = "https://www.saucedemo.com/inventory.html";

	@Test(priority = 0)
	public void ValidLogin() {
		p = new Login_page(driver);
		Assert.assertTrue(p.isLoginPageDisplayed(), "Login page - FAILED: login form should be visible before login");
		logAssertionSuccess("Login page displayed - SUCCESS");
		p.loginToInventory("standard_user", "secret_sauce");
		Assert.assertEquals(p.getLoginStatus(), INVENTORY_PAGE_URL, "Valid login - FAILED: URL should be inventory page");
		logAssertionSuccess("Valid login - SUCCESS");
	}

	@Test(priority = 1)
	public void InValidLogin() {
		p = new Login_page(driver);
		Assert.assertTrue(p.isLoginPageDisplayed(), "Login page - FAILED: login form should be visible before login");
		logAssertionSuccess("Login page displayed - SUCCESS");
		p.loginToInventory("standard_user122", "secret_sauce");
		Assert.assertEquals(p.getErrorMessage(),
				"Epic sadface: Username and password do not match any user in this service",
				"Invalid login - FAILED: expected username/password mismatch error text");
		logAssertionSuccess("Invalid login (error message shown) - SUCCESS");
	}
}
