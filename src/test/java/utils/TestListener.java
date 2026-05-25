package utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;

public class TestListener implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {

		UC_004_ScreenshotUtils.captureScreenshot(BaseTest.driver, result.getName());

		System.out.println("Screenshot captured");
	}

	@Override
	public void onStart(ITestContext context) {

		System.out.println("Test Started");
	}

	@Override
	public void onFinish(ITestContext context) {

		System.out.println("Test Finished");
	}
}
