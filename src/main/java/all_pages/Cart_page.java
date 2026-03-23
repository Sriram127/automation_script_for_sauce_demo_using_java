package all_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Cart_page extends BasePage {
	private static final By cart_btn = By.className("shopping_cart_link");
	private static final By cart_title = By.xpath("//span[@class='title']");

	public Cart_page(WebDriver driver) {
		super(driver);
	}

	public void goToCart() {
		clickWhenClickable(cart_btn);
		waitForVisible(cart_title);
	}

	public void removeItem(String productName) {
		By removeBtn = By.xpath("//div[text()='" + productName + "']/../../div[@class='item_pricebar']/button");
		WebElement remBtn = waitForClickable(removeBtn);
		Actions act = new Actions(driver);
		act.moveToElement(remBtn).perform();
		remBtn.click();
		defaultWait().until(ExpectedConditions.invisibilityOfElementLocated(removeBtn));
	}
}
