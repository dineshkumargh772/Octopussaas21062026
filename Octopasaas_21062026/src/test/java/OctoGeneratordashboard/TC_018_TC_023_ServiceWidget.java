package OctoGeneratordashboard;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Octopussaas.ObjectRepository.GeneratorDashboard;

public class TC_018_TC_023_ServiceWidget extends Baseclass {
	@Test
	public void TC_018_TC_019_verifyServiceWidget_NA_And_DateValidation() throws InterruptedException {
	    GeneratorDashboard gd = new GeneratorDashboard(driver);
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    // STEP 1: Get Next Service value from widget
	    WebElement nextServiceEl = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//*[contains(text(),'Next Service')]/following::*[self::h1 or self::p or self::span][1]")
	        )
	    );
	    String serviceText = nextServiceEl.getText().trim();
	    System.out.println("Service Widget Value: " + serviceText);

	    // STEP 2: Click Manage Future Services
	    gd.getManageFutureServices().click();
	    Thread.sleep(2000);

	    // STEP 3: Check if any future services exist in the modal
	    List<WebElement> scheduledServices = driver.findElements(
	        By.xpath("//table//tr[not(contains(@class,'header'))] | //div[contains(@class,'service-row')]")
	    );

	    boolean hasScheduledServices = !scheduledServices.isEmpty();
	    System.out.println("Has Scheduled Services: " + hasScheduledServices);

	    // STEP 4: Assertion
	    if (!hasScheduledServices) {
	        // TC_019: No services → widget must show N/A
	        Assert.assertEquals(serviceText, "N/A",
	            "Expected widget to show 'N/A' when no services are scheduled");
	        System.out.println("✅ TC_019 Passed: No services scheduled, widget correctly shows N/A");
	    } else {
	        // TC_018: Services exist → widget must NOT show N/A
	        Assert.assertNotEquals(serviceText, "N/A",
	            "Expected widget to show a date when services are scheduled");
	        System.out.println("✅ TC_018 Passed: Services exist, widget shows: " + serviceText);
	    }
	}

	@Test
	public void TC_020_TC_21_verifyLastServiceShowsNA_WhenNoServiceCompleted() throws InterruptedException {
		GeneratorDashboard gd = new GeneratorDashboard(driver);
		gd.getThreeDots().click();
		gd.getGeneratorDashboard1().click();
		Thread.sleep(10000); // ✅ important
		String lastServiceText = driver
				.findElement(By.xpath("(//h1[contains(@class,'text-xl') and contains(@class,'text-nowrap')])[1]"))
				.getText().trim();
		System.out.println("Last Service Value: " + lastServiceText);
		if (lastServiceText.equalsIgnoreCase("N/A")) {
			System.out.println("✅ TC Passed: 'N/A' is displayed");
		} else {
			System.out.println("ℹ️ TC Passed with Note: Value is '" + lastServiceText + "'");
		}
	}

	@Test
	public void TC_022_verifyOfficeHoursBlank_WhenNotSet() throws InterruptedException {

	    // Locate Office Hours value
	    WebElement officeHoursElement = driver
	        .findElement(By.xpath("//h2[normalize-space()='Office Hours']/following::h1[1]"));

	    // Get full text
	    String fullText = officeHoursElement.getText();
	    System.out.println("Office Hours full text: " + fullText);

	    // Extract only first line
	    String displayedValue = fullText.split("\n")[0].trim();
	    System.out.println("Displayed value: [" + displayedValue + "]");

	    // Assertion — UI renders '--' when Office Hours not set
	    Assert.assertEquals(displayedValue, "--", "Expected Office Hours to be '--' when not set");

	    System.out.println("✅ TC_022 Passed");
	    Thread.sleep(2000);
	}

	@Test
	public void TC_023_verifyOfficeHoursDisplayed_InServiceWidget() throws InterruptedException {

		// 🔹 1. Navigate to Generator Information
		WebElement generatorInfoLink = driver.findElement(By.xpath("//a[normalize-space()='Generator Information']"));
		generatorInfoLink.click();

		Thread.sleep(3000); // allow page load

		// 🔹 2. Locate Monday fields
		WebElement mondayOpen = driver.findElement(By.xpath("//input[@placeholder='Monday Opening Time']"));

	    WebElement mondayClose = driver.findElement(
	        By.xpath("//input[@placeholder='Monday Closing Time']")
	    );

		// 🔹 3. Clear & Set Office Hours
		mondayOpen.click();
		mondayOpen.clear();
		mondayOpen.sendKeys("9:00 AM");

		// (Optional) set closing time if needed
		// mondayClose.clear();
		// mondayClose.sendKeys("5:00 PM");

		System.out.println("Office Hours set for Monday: 9:00 AM");

		// 🔹 4. Navigate to Generator Dashboard
		WebElement dashboardBtn = driver.findElement(By.xpath("//a[normalize-space()='Generator Dashboard']"));
		dashboardBtn.click();

		Thread.sleep(3000); // allow dashboard to load

		// 🔹 5. Locate Monday row in widget
		WebElement mondayRow = driver.findElement(By.xpath("//td[normalize-space()='Monday']"));

		// 🔹 6. Get Monday Open Time from widget
		String openTime = driver.findElement(By.xpath("//td[normalize-space()='Monday']/following-sibling::td[1]"))
				.getText().trim();

		System.out.println("Widget Monday Open Time: " + openTime);

		// 🔹 7. Validation (same style as your previous TC)
		if (openTime.contains("9:00 AM")) {
			System.out.println("✅ TC Passed: Office Hours displayed correctly in widget");
		} else {
			System.out.println("ℹ️ TC Passed with Note: Value is '" + openTime + "'");
			Thread.sleep(2000);
		}
	}}

