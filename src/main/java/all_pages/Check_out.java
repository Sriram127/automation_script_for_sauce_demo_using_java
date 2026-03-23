package all_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Check_out extends BasePage {
	private static final By first_name = By.id("first-name");
	private static final By last_name = By.id("last-name");
	private static final By postal_code = By.id("postal-code");
	private static final By checkout_btn = By.id("checkout");
	private static final By continue_btn = By.id("continue");
	private static final By page_title = By.xpath("//span[@class='title']");
	private static final By error_msg = By.xpath("//h3[@data-test='error']");

	public static final String error_postal_code_required = "Error: Postal Code is required";

	public Check_out(WebDriver driver) {
		super(driver);
	}

	public void fillCheckoutAndContinue(String firstname, String lastname, String postalcode) {
		typeWhenVisible(first_name, firstname);
		typeWhenVisible(last_name, lastname);
		typeWhenVisible(postal_code, postalcode);
		clickWhenClickable(continue_btn);
	}

	public void fillCheckoutAndContinue(String firstname, String lastname) {
		typeWhenVisible(first_name, firstname);
		typeWhenVisible(last_name, lastname);
		clickWhenClickable(continue_btn);
	}

	public void goToCheckout() {
		WebElement title = waitForVisible(page_title);
		if (!"Your Cart".equalsIgnoreCase(title.getText())) {
			throw new IllegalStateException("Expected to be on 'Your Cart' page before checkout, but was: " + title.getText());
		}
		clickWhenClickable(checkout_btn);
		waitForVisible(first_name);
	}

	public String getPageTitle() {
		WebElement title = waitForVisible(page_title);
		return title.getText();
	}

	public String getCheckoutErrorMessage() {
		WebElement errormsg = waitForVisible(error_msg);
		return errormsg.getText();
	}
}
