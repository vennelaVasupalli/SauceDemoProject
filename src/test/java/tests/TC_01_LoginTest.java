package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

import pages.TC001_LoginPage;

public class TC_01_LoginTest extends BaseTest {

	@Test
	public void validLoginTest() {

		TC001_LoginPage loginPage = new TC001_LoginPage(driver);

		loginPage.login("standard_user", "secret_sauce");

		Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
	}
}
