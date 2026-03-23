package all_pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public abstract class BasePage {

	protected final WebDriver driver;
	private static final long default_timeout_seconds = 10L;

	protected BasePage(WebDriver driver) {
		this.driver = driver;
	}

	protected WebDriverWait defaultWait() {
		return new WebDriverWait(driver, Duration.ofSeconds(default_timeout_seconds));
	}

	protected WebElement waitForVisible(By locator) {
		return defaultWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	protected WebElement waitForClickable(By locator) {
		return defaultWait().until(ExpectedConditions.elementToBeClickable(locator));
	}

	protected void clickWhenClickable(By locator) {
		waitForClickable(locator).click();
	}

	protected void typeWhenVisible(By locator, String text) {
		WebElement element = waitForVisible(locator);
		element.clear();
		element.sendKeys(text);
	}
}

