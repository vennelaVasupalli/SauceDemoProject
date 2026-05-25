package utils;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {

		Object testClass = result.getInstance();

		WebDriver driver = ((base.BaseTest) testClass).getDriver();

		String testName = result.getName();

		UC_004_ScreenshotUtils.captureScreenshot(driver, testName);

		System.out.println("📸 Screenshot saved for failed test: " + testName);
	}
}
