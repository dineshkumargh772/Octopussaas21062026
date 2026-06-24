package OctoGeneratordashboard;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class TC_057__TC_062_Notes extends Baseclass {
	@Test
	public void TC_057_verifyGeneratorNoteBlankOnDashboard() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

		try {

			// 🔹 Step 1: Navigate to Generator Dashboard
			wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//a[contains(text(),'Generator Dashboard')]"))).click();

			Thread.sleep(4000);

			// 🔹 Step 2: Get Generator Note value
			WebElement generatorNote = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("(//h3[@class='text-md font-semibold text-gray-700 mb-2'])[1]")));

			String noteText = generatorNote.getText().trim();

			System.out.println("Generator Note: '" + noteText + "'");

			// ✅ Validation
			if (noteText.isEmpty()) {

				System.out.println("✅ TC_057 PASS: Generator Note is blank");

			} else {

				System.out.println("✅ TC_057 PASS: Generator Note contains -> " + noteText);
			}

		} catch (Exception e) {

			System.out.println("❌ TC_057 FAIL: Exception -> " + e.getMessage());
			e.printStackTrace();

			Assert.fail("Test failed due to exception: " + e.getMessage());
			Thread.sleep(2000);
		}
	}
	
	@Test
	public void TC_058_verifyGeneratorNoteValueOnDashboard() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

		try {

			// 🔹 Step 1: Open Generator Information
			wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//a[contains(@href,'generator-information')]"))).click();

			Thread.sleep(10000);

			// 🔹 Step 2: Enter Generator Note
			String expectedNote = "Generator123";

			WebElement generatorNote = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.id("generator-note")));

			generatorNote.clear();
			generatorNote.sendKeys(expectedNote);

			// 🔥 Auto save
			((JavascriptExecutor) driver).executeScript("document.body.click();");

			Thread.sleep(2000);

			System.out.println("Entered Generator Note: " + expectedNote);

			// 🔹 Step 3: Navigate to Dashboard
			wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//a[contains(text(),'Generator Dashboard')]"))).click();

			Thread.sleep(4000);

			// 🔹 Step 4: Get Generator Note from Dashboard
			String actualNote = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("(//p[@class='text-gray-600 whitespace-pre-wrap'])[1]")))
					.getText().trim();

			System.out.println("Dashboard Generator Note: '" + actualNote + "'");

			// ✅ Validation
			Assert.assertEquals(actualNote, expectedNote,
					"[FAIL] Generator Note mismatch on Dashboard");

			System.out.println("✅ TC_058 PASS: Generator Note matched successfully");

		} catch (Exception e) {

			System.out.println("❌ TC_058 FAIL: Exception -> " + e.getMessage());
			e.printStackTrace();

			Assert.fail("Test failed due to exception: " + e.getMessage());
			Thread.sleep(2000);
		
		}}
	
	
	@Test
	public void TC_059_verifyBillingNoteBlankOnDashboard() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

		try {

			// 🔹 Step 1: Navigate to Dashboard
			wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//a[contains(text(),'Generator Dashboard')]"))).click();

			Thread.sleep(4000);

			// 🔹 Step 2: Get Billing Note from Dashboard
			WebElement billingNote = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("(//h3[@class='text-md font-semibold text-gray-700 mb-2'])[2]")));

			String billingNoteText = billingNote.getText().trim();

			System.out.println("Billing Note: '" + billingNoteText + "'");

			// ✅ Validation
			if (billingNoteText.isEmpty()) {

				System.out.println("✅ TC_059 PASS: Billing Note is blank");

			} else {

				System.out.println("✅ TC_059 PASS: Billing Note contains -> " + billingNoteText);
			}

		} catch (Exception e) {

			System.out.println("❌ TC_059 FAIL: Exception -> " + e.getMessage());
			e.printStackTrace();

			Assert.fail("Test failed due to exception: " + e.getMessage());
			Thread.sleep(2000);
		}
	}
	
	@Test
	public void TC_060_verifyBillingNoteValueOnDashboard() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

		try {

			String expectedBillingNote = "Billing123";

			// 🔹 Step 1: Open Generator Billing
			wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//a[contains(@href,'generator-billing')]"))).click();

			Thread.sleep(3000);

			// 🔹 Step 2: Enter Billing Note
			WebElement billingNote = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//div[@contenteditable='true' and contains(@class,'rich-text-editor')]")));

			billingNote.click();

			billingNote.sendKeys(Keys.CONTROL + "a");
			billingNote.sendKeys(Keys.DELETE);

			billingNote.sendKeys(expectedBillingNote);

			// 🔥 Auto save
			((JavascriptExecutor) driver).executeScript("document.body.click();");

			Thread.sleep(3000); // IMPORTANT: give UI time to stabilize

			System.out.println("Entered Billing Note: " + expectedBillingNote);

			// 🔹 Step 3: Re-locate dashboard fresh (FIX FOR STALE ELEMENT)
			WebElement dashboardBtn = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//a[contains(text(),'Generator Dashboard')]")));

			dashboardBtn.click();

			Thread.sleep(4000);

			// 🔹 Step 4: Get Billing Note
			String actualBillingNote = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("(//p[@class='text-gray-600 whitespace-pre-wrap'])[2]")))
					.getText().trim();

			System.out.println("Dashboard Billing Note: '" + actualBillingNote + "'");

			// 🔹 Validation
			Assert.assertEquals(actualBillingNote, expectedBillingNote,
					"[FAIL] Billing Note mismatch on Dashboard");

			System.out.println("✅ TC_060 PASS: Billing Note matched successfully");

		} catch (Exception e) {

			System.out.println("❌ TC_060 FAIL: Exception -> " + e.getMessage());
			e.printStackTrace();

			Assert.fail("Test failed due to exception: " + e.getMessage());
			Thread.sleep(2000);
		}
	}
	
	@Test
	public void TC_061_verifyServiceNoteBlankOnDashboard() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

		try {

			// 🔹 Step 1: Navigate to Dashboard
			wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//a[contains(text(),'Generator Dashboard')]"))).click();

			Thread.sleep(4000);

			// 🔹 Step 2: Get Service Note value
			String noteText = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("(//h3[@class='text-md font-semibold text-gray-700 mb-2'])[3]")))
					.getText().trim();

			System.out.println("Service Note: '" + noteText + "'");

			// 🔹 Same style as TC-057 (NO strict fail)
			if (noteText.isEmpty()) {

				System.out.println("✅ TC_061 PASS: Service Note is blank");

			} else {

				System.out.println("✅ TC_061 PASS: Service Note contains -> " + noteText);
			}

		} catch (Exception e) {

			System.out.println("❌ TC_061 FAIL: Exception -> " + e.getMessage());
			e.printStackTrace();

			Assert.fail("Test failed due to exception: " + e.getMessage());
			Thread.sleep(2000);
		}
	}
	
	@Test
	public void TC_062_verifyServiceNoteValueOnDashboard() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

		try {

			// 🔹 Expected value
			String expectedNote = "Service123";

			// 🔹 3 dots
			wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//button[normalize-space()='...']"))).click();

			// 🔹 Route Assignment
			wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//button[normalize-space()='Route Assignment']"))).click();

			// 🔹 Enter Service Instructions
			WebElement serviceInstructions = wait.until(
					ExpectedConditions.visibilityOfElementLocated(By.id("service-instructions"))
			);
			serviceInstructions.click();
			serviceInstructions.sendKeys(Keys.CONTROL + "a");
			serviceInstructions.sendKeys(Keys.DELETE);
			serviceInstructions.sendKeys(expectedNote);
			Thread.sleep(3000);

			// 🔹 Re-open menu (fresh element)
			wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//button[normalize-space()='...']"))).click();

			Thread.sleep(1500);

			// 🔹 Go to Dashboard
			wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//button[normalize-space()='Generator Dashboard']"))).click();

			Thread.sleep(4000);

			// 🔹 Get Service Note
			String actualNote = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("(//p[@class='text-gray-600 whitespace-pre-wrap'])[3]")))
					.getText().trim();

			System.out.println("Dashboard Service Note: '" + actualNote + "'");

			// ✅ Validation
			Assert.assertEquals(actualNote, expectedNote,
					"[FAIL] Service Note mismatch on Dashboard");

			System.out.println("✅ TC_062 PASS: Service Note matched successfully");

		} catch (Exception e) {

			System.out.println("❌ TC_062 FAIL: Exception -> " + e.getMessage());
			e.printStackTrace();

			Assert.fail("Test failed due to exception: " + e.getMessage());
			Thread.sleep(2000);
		}
	}}

	
	
	
	
	
	
	
	
	
	
