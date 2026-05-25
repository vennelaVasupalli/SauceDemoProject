package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TC003_CartPage {

	WebDriver driver;

	By productName = By.className("inventory_item_name");

	By checkoutBtn = By.id("checkout");

	public TC003_CartPage(WebDriver driver) {

	        this.driver = driver;
	    }

	public String getProductName() {

		return driver.findElement(productName).getText();
	}

	public void clickCheckout() {

		driver.findElement(checkoutBtn).click();
	}
}
