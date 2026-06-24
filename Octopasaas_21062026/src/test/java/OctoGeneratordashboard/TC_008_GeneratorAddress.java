package OctoGeneratordashboard;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_008_GeneratorAddress extends Baseclass {
	@Test
	public void TC_008_Verify_Generator_Address_Displayed() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		// -------- Locate address element --------
		By addressLocator = By.cssSelector("p[title='Service Address']");
		WebElement addressElement = wait.until(ExpectedConditions.visibilityOfElementLocated(addressLocator));
		// -------- Verify it is displayed --------
		Assert.assertTrue(addressElement.isDisplayed(), "❌ Address is not displayed");
		// -------- Get and print address --------
		String displayedAddress = addressElement.getText().trim();
		System.out.println("Generator Address: " + displayedAddress);
		// -------- Optional validation --------
		Assert.assertFalse(displayedAddress.isEmpty(), "❌ Address text is empty");
		System.out.println("✅ Generator address displayed successfully");
		Thread.sleep(5000);
	}

}
