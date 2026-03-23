package all_tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.Basetest;
import DataprovidePackage.Data_Provider;
import all_pages.Cart_page;
import all_pages.Check_out;
import all_pages.Check_out_2;
import all_pages.Inventory;
import all_pages.Login_page;

public class Checkout_test extends Basetest {
	Inventory i;
	Login_page p;
	Cart_page c;
	Check_out ch;
	Check_out_2 ch1;

	@BeforeMethod
	public void initPages() {
		p = new Login_page(driver);
		i = new Inventory(driver);
		c = new Cart_page(driver);
		ch = new Check_out(driver);
		ch1 = new Check_out_2(driver);
	}

	@Test(dataProvider = "Check_out_data", dataProviderClass = Data_Provider.class)
	public void Valid_checkout(String username, String password, String pro, String frst_name, String lst_name,
			String pst_code) {
		p.loginToInventory(username, password);
		i.sortBy("Price (low to high)");
		i.addToCart(pro);
		Assert.assertEquals(i.getAddStatus(), "Remove",
				"Add to cart (" + pro + ") - FAILED: button status should change to  'Remove'");
		logAssertionSuccess("Add to cart (" + pro + ") - SUCCESS");
		c.goToCart();
		Assert.assertEquals(ch.getPageTitle(), "Your Cart", "Failed to navigate to the cart page");
		logAssertionSuccess("Navigate to the cart page - SUCCESS");
		ch.goToCheckout();
		Assert.assertEquals(ch.getPageTitle(), "Checkout: Your Information",
				"Checkout info page title - FAILED: expected 'Checkout: Your Information'");
		logAssertionSuccess("Checkout info page title - SUCCESS");
		ch.fillCheckoutAndContinue(frst_name, lst_name, pst_code);
		ch1.clickFinish();
		Assert.assertEquals(ch1.getCompleteMessage(), Check_out_2.complete_message,
				"Order completion - FAILED: completion message not displayed");
		logAssertionSuccess("Order completion - SUCCESS");
	}

	@Test
	public void Invalid_checkout() {
		p.loginToInventory("standard_user", "secret_sauce");
		i.sortBy("Price (low to high)");
		i.addToCart("Sauce Labs Bike Light");
		Assert.assertEquals(i.getAddStatus(), "Remove",
				"Add to cart - FAILED: button should show 'Remove'");
		logAssertionSuccess("Add to cart - SUCCESS");
		c.goToCart();
		ch.goToCheckout();
		ch.fillCheckoutAndContinue("Sriram", "Ch");
		Assert.assertEquals(ch.getCheckoutErrorMessage(), Check_out.error_postal_code_required,
				"Invalid checkout (no postal code) - FAILED: expected required field error");
		logAssertionSuccess("Invalid checkout (no postal code) - SUCCESS");
	}
}
