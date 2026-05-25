package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

import pages.TC001_LoginPage;
import pages.TC002_ProductsPage;
import pages.TC003_CartPage;

public class TC_03_CartTest extends BaseTest {

	@Test
	public void addProductToCartTest() {

		TC001_LoginPage loginPage = new TC001_LoginPage(driver);

		loginPage.login("standard_user", "secret_sauce");

		TC002_ProductsPage productsPage = new TC002_ProductsPage(driver);

		productsPage.addProductToCart();

		Assert.assertEquals(productsPage.getCartCount(), "1");

		productsPage.clickCart();

		TC003_CartPage cartPage = new TC003_CartPage(driver);

		Assert.assertEquals(cartPage.getProductName(), "Sauce Labs Backpack");
	}
}
