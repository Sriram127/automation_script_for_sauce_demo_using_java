package all_pages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Inventory extends BasePage {
	private static final By add_btn = By.id("add-to-cart");
	private static final By product_class = By.className("inventory_item");
	private static final By sort_container = By.className("product_sort_container");
	private static final By back_to_products = By.id("back-to-products");

	public Inventory(WebDriver driver) {
		super(driver);
	}

	public void addToCart(String productName) {
		By productLink = By.xpath("//div[text()='" + productName + "']");
		WebElement product = waitForVisible(productLink);
		Actions act = new Actions(driver);
		act.moveToElement(product).perform();
		product.click();
		By detailTitle = By.xpath("//div[@class='inventory_details_name large_size']");
		waitForVisible(detailTitle);
		clickWhenClickable(add_btn);
	}

	public String getAddStatus() {
		By removeBtn = By.xpath("//button[@id='remove']");
		return waitForVisible(removeBtn).getText();
	}

	public void sortBy(String sortMethod) {
		waitForVisible(sort_container);
		Select sortSelect = new Select(waitForVisible(sort_container));
		sortSelect.selectByVisibleText(sortMethod);
		waitForVisible(product_class);
	}

	public void backToProductList() {
		clickWhenClickable(back_to_products);
		waitForVisible(product_class);
	}

	public boolean isProductDisplayed(String productName) {
		By xpath = By.xpath("//div[text()='" + productName + "']");
		WebElement product = waitForVisible(xpath);
		return product.isDisplayed();
	}

	public boolean isInventoryDisplayed() {
		waitForVisible(product_class);
		List<WebElement> products = driver.findElements(product_class);
		return !products.isEmpty();
	}
	public boolean isInventorySorted(String option) {
		String normalized = normalizeSortOption(option);
		List<WebElement> priceElements = driver.findElements(By.className("inventory_item_price"));
		List<Double> actualPrices = new ArrayList<>();
		for (WebElement e : priceElements) {
			actualPrices.add(Double.parseDouble(e.getText().replace("$", "").trim()));
		}
		List<Double> expectedPrices = new ArrayList<>(actualPrices);
		if ("lowtohigh".equalsIgnoreCase(normalized)) {
			Collections.sort(expectedPrices);
			return actualPrices.equals(expectedPrices);
		}
		if ("hightolow".equalsIgnoreCase(normalized)) {
			Collections.sort(expectedPrices, Collections.reverseOrder());
			return actualPrices.equals(expectedPrices);
		}
		return false;
	}

	private static String normalizeSortOption(String option) {
		if (option == null) return "";
		if (option.toLowerCase().contains("low to high") || option.toLowerCase().contains("lowtohigh")) {
			return "lowtohigh";
		}
		if (option.toLowerCase().contains("high to low") || option.toLowerCase().contains("hightolow")) {
			return "hightolow";
		}
		return option.replaceAll("\\s+", "").toLowerCase();
	}
}
