package all_tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.Basetest;
import all_pages.Cart_page;
import all_pages.Inventory;
import all_pages.Login_page;

public class AddandRemoveProduct extends Basetest {
	Inventory i;
	Login_page p;
	Cart_page c;

	@BeforeMethod
	public void initPages() {
		p = new Login_page(driver);
		i = new Inventory(driver);
		c = new Cart_page(driver);
	}

	@Test
	public void addproduct() {
		p.loginToInventory("standard_user", "secret_sauce");
		i.sortBy("Price (low to high)");
		Assert.assertTrue(i.isInventorySorted("Price (low to high)"),
				"Inventory sort (low to high) - FAILED: prices not in expected order");
		logAssertionSuccess("Inventory sort (low to high) - SUCCESS");
		i.addToCart("Sauce Labs Bike Light");
		Assert.assertEquals(i.getAddStatus(), "Remove",
				"Add Sauce Labs Bike Light - FAILED: button should show 'Remove'");
		logAssertionSuccess("Add Sauce Labs Bike Light - SUCCESS");
	}

	@Test
	public void removeproduct() {
		p.loginToInventory("standard_user", "secret_sauce");
		i.sortBy("Price (low to high)");
		i.addToCart("Sauce Labs Bike Light");
		Assert.assertEquals(i.getAddStatus(), "Remove",
				"Add Sauce Labs Bike Light - FAILED: button should show 'Remove'");
		logAssertionSuccess("Add Sauce Labs Bike Light - SUCCESS");
		i.backToProductList();
		i.addToCart("Sauce Labs Backpack");
		Assert.assertEquals(i.getAddStatus(), "Remove",
				"Add Sauce Labs Backpack - FAILED: button should show 'Remove'");
		logAssertionSuccess("Add Sauce Labs Backpack - SUCCESS");
		i.backToProductList();
		i.addToCart("Sauce Labs Fleece Jacket");
		Assert.assertEquals(i.getAddStatus(), "Remove",
				"Add Sauce Labs Fleece Jacket - FAILED: button should show 'Remove'");
		logAssertionSuccess("Add Sauce Labs Fleece Jacket - SUCCESS");
		i.backToProductList();
		c.goToCart();
		c.removeItem("Sauce Labs Bike Light");
	}
}
