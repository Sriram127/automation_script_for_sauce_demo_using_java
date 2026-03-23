package all_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Check_out_2 extends BasePage {
	private static final By finish_btn = By.id("finish");
	private static final By complete_header = By.xpath("//h2[@class='complete-header']");

	public static final String complete_message = "Thank you for your order!";

	public Check_out_2(WebDriver driver) {
		super(driver);
	}

	public String clickFinish() {
		clickWhenClickable(finish_btn);
		return getCompleteMessage();
	}

	public String getCompleteMessage() {
		return waitForVisible(complete_header).getText();
	}
}
