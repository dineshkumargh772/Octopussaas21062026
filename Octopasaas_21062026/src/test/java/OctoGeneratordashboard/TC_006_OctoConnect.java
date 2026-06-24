package OctoGeneratordashboard;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class TC_006_OctoConnect extends Baseclass {
	@Test
	public void TC_006_Verify_IN_OUT_Badge() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		// Locate badge with text IN or OUT
		WebElement badge = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//div[contains(@class,'rounded-full') and (normalize-space()='IN' or normalize-space()='OUT')]")));
		String badgeText = badge.getText().trim();
		System.out.println("Badge Displayed: " + badgeText);
		// Assertion
		if (!(badgeText.equals("IN") || badgeText.equals("OUT"))) {
			throw new AssertionError("❌ Badge is neither IN nor OUT");
		}
		System.out.println("✅ Badge verification successful");
		Thread.sleep(10000);
	}}
