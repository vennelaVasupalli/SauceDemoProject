package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TC004_CheckoutPage {

	WebDriver driver;

	By firstName = By.id("first-name");

	By lastName = By.id("last-name");

	By postalCode = By.id("postal-code");

	By continueBtn = By.id("continue");

	By finishBtn = By.id("finish");

	By successMsg = By.className("complete-header");

	public TC004_CheckoutPage(WebDriver driver) {

		this.driver = driver;
	}

	public void enterCheckoutInfo() {

		driver.findElement(firstName).sendKeys("Vennela");

		driver.findElement(lastName).sendKeys("Vasupalli");

		driver.findElement(postalCode).sendKeys("500001");
	}

	public void clickContinue() {

		driver.findElement(continueBtn).click();
	}

	public void clickFinish() {

		driver.findElement(finishBtn).click();
	}

	public String getSuccessMessage() {

		return driver.findElement(successMsg).getText();
	}
}
