package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;

public class UC_004_ScreenshotUtils {

	public static void captureScreenshot(WebDriver driver, String testName) {

		TakesScreenshot ts = (TakesScreenshot) driver;

		File source = ts.getScreenshotAs(OutputType.FILE);

		File destination = new File("./screenshots/" + testName + ".png");

		try {

			FileUtils.copyFile(source, destination);

		} catch (IOException e) {

			e.printStackTrace();
		}
	}
}
