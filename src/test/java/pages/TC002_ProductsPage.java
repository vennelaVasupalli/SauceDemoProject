package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TC002_ProductsPage {

	WebDriver driver;

	By addToCartBtn = By.id("add-to-cart-sauce-labs-backpack");

	By cartIcon = By.className("shopping_cart_link");

	By cartBadge = By.className("shopping_cart_badge");

	public TC002_ProductsPage(WebDriver driver) {

		this.driver = driver;
	}

	public void addProductToCart() {

		driver.findElement(addToCartBtn).click();
	}

	public void clickCart() {

		driver.findElement(cartIcon).click();
	}

	public String getCartCount() {

		return driver.findElement(cartBadge).getText();
	}
}
