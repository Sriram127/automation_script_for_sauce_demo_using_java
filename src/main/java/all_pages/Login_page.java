package all_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Login_page extends BasePage {
	private static final By username = By.id("user-name");
	private static final By password = By.id("password");
	private static final By login_btn = By.id("login-button");
	private static final By error_msg = By.xpath("//h3[@data-test='error']");

	public Login_page(WebDriver driver) {
		super(driver);
	}

	public void loginToInventory(String user, String password) {
		typeWhenVisible(username, user);
		typeWhenVisible(Login_page.password, password);
		clickWhenClickable(login_btn);
	}

	public String getLoginStatus() {
		return driver.getCurrentUrl();
	}

	public boolean isLoginPageDisplayed() {
		try {
			return waitForVisible(username).isDisplayed();
		} catch (TimeoutException e) {
			return false;
		}
	}

	public boolean isLoginErrorMessageDisplayed() {
		try {
			return waitForVisible(error_msg).isDisplayed();
		} catch (TimeoutException e) {
			return false;
		}
	}

	public String getErrorMessage() {
		return driver.findElement(error_msg).getText();
	}
}
