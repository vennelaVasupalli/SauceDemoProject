package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BaseTest;

public class TC001_LoginPage extends BaseTest {
	  WebDriver driver;

	    By username = By.id("user-name");
	    By password = By.id("password");
	    By loginBtn = By.id("login-button");
	    By errorMsg = By.xpath("//h3");

	    public TC001_LoginPage(WebDriver driver) {

	        this.driver = driver;
	    }

	    public void login(String user, String pass) {

	        driver.findElement(username).sendKeys(user);
	        driver.findElement(password).sendKeys(pass);
	        driver.findElement(loginBtn).click();
	    }

	    public String getErrorMessage() {

	        return driver.findElement(errorMsg).getText();
	    }
}
