package OctoGeneratordashboard;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_007_GeneratorDate extends Baseclass {
	@Test
	public void TC_007_Verify_CreatedDate_Matching() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		By createdDateLocator = By.xpath("//h6[contains(normalize-space(),'Created Date')]//span");
		// Wait for element
		WebElement createdDate = wait.until(ExpectedConditions.visibilityOfElementLocated(createdDateLocator));
		String dateValue = createdDate.getText().trim();
		System.out.println("Created Date: " + dateValue);
		// Validate it's not empty
		Assert.assertFalse(dateValue.isEmpty(), "❌ Created Date is empty");
		System.out.println("✅ Created Date is displayed correctly");
		Thread.sleep(10000);
	}

}
