
package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class SampleTest extends BaseTest {

	@Test
	public void openApplication() {

		System.out.println(driver.getTitle());
	}
}
