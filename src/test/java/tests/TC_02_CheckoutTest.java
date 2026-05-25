package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.TC001_LoginPage;
import pages.TC002_ProductsPage;
import pages.TC003_CartPage;
import pages.TC004_CheckoutPage;

public class TC_02_CheckoutTest extends BaseTest {

	@Test
	public void checkoutFlowTest() {

		TC001_LoginPage loginPage = new TC001_LoginPage(driver);

		loginPage.login("standard_user", "secret_sauce");

		TC002_ProductsPage productsPage = new TC002_ProductsPage(driver);

		productsPage.addProductToCart();

		productsPage.clickCart();

		TC003_CartPage cartPage = new TC003_CartPage(driver);

		cartPage.clickCheckout();

		TC004_CheckoutPage checkoutPage = new TC004_CheckoutPage(driver);

		checkoutPage.enterCheckoutInfo();

		checkoutPage.clickContinue();

		checkoutPage.clickFinish();

		Assert.assertEquals(checkoutPage.getSuccessMessage(), "Thank you for your order!");
	}
}
