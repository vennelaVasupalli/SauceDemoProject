package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.TC001_LoginPage;

public class TC_04_InvalidLoginTest extends BaseTest {

	@Test
	public void invalidLoginTest() {

		TC001_LoginPage loginPage = new TC001_LoginPage(driver);

		loginPage.login("wrong_user", "wrong_password");

		String actualError = loginPage.getErrorMessage();

		Assert.assertTrue(actualError.contains("Username and password do not match"));
	}
}
