package OctoGeneratordashboard;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class TC_038_TC_046_BillingWidget extends Baseclass {

	@Test
	public void TC_038_verifyBillingWidgetNoBalance() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

		// =============================================
		// 🔹 Capture Billing Widget Value
		// =============================================
		String actualBalance = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@title='Open Balance!']")))
				.getText().trim();

		System.out.println("Billing Widget Value: " + actualBalance);

		// =============================================
		// 🔹 Validation
		// =============================================
		if (actualBalance.equals("$0.00") || actualBalance.equalsIgnoreCase("N/A")) {

			System.out.println("✅ TC_038 PASS: Billing shows no balance -> " + actualBalance);

		} else {

			System.out.println("❌ TC_038 FAIL: Expected $0.00 or N/A but found -> " + actualBalance);
		}
		Thread.sleep(2000);
	}

	@Test
	public void TC_039_verifyBillingWidgetOpenBalance() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

		// =============================================
		// 🔹 Capture Billing Widget Value
		// =============================================
		String actualBalance = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@title='Open Balance!']")))
				.getText().trim();

		System.out.println("Billing Widget Value: " + actualBalance);

		// =============================================
		// 🔹 Validation (Open Balance should exist)
		// =============================================

		// ❌ Fail if no balance
		if (actualBalance.equals("$0.00") || actualBalance.equalsIgnoreCase("N/A")) {

			System.out.println("❌ TC_039 FAIL: No open balance found -> " + actualBalance);

		} else {

			System.out.println("✅ TC_039 PASS: Open balance displayed -> " + actualBalance);
		}
		Thread.sleep(2000);
	}

	@Test
	public void TC_040_verifyDelayedChargeNoAmount() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

		// =============================================
		// 🔹 Capture Delayed Charge Value
		// =============================================
		String delayedCharge = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@title='Delayed Charge']")))
				.getText().trim();

		System.out.println("Delayed Charge Value: " + delayedCharge);

		// =============================================
		// 🔹 Validation (should be $0 if no delayed charges)
		// =============================================
		if (delayedCharge.contains("$0") || delayedCharge.equalsIgnoreCase("N/A")) {

			System.out.println("✅ TC_040 PASS: No delayed charges -> " + delayedCharge);

		} else {

			System.out.println("❌ TC_040 FAIL: Unexpected delayed charge -> " + delayedCharge);
		}
		Thread.sleep(2000);
	}

	@Test
	public void TC_041_verifyDelayedChargeDisplayed() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

		// =============================================
		// 🔹 Capture Delayed Charge Value
		// =============================================
		String delayedCharge = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@title='Delayed Charge']")))
				.getText().trim();

		System.out.println("Delayed Charge Value: " + delayedCharge);

		// =============================================
		// 🔹 Validation (should NOT be $0)
		// =============================================
		if (delayedCharge.contains("$0") || delayedCharge.equalsIgnoreCase("N/A")) {

			System.out.println("❌ TC_041 FAIL: No delayed charge found -> " + delayedCharge);

		} else {

			System.out.println("✅ TC_041 PASS: Delayed charge displayed -> " + delayedCharge);
		}
		Thread.sleep(2000);
	}

	@Test
	public void TC_042_verifyOverdueAmountZero() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

		// =============================================
		// 🔹 Capture Overdue Amount
		// =============================================
		WebElement overdueElement = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@title='No Overdue Balance']")));

		String overdueAmount = overdueElement.getText().trim();

		System.out.println("Overdue Amount: " + overdueAmount);

		// =============================================
		// 🔹 Validation
		// =============================================
		if (overdueAmount.equals("$0.00") || overdueAmount.equalsIgnoreCase("N/A")) {

			System.out.println("✅ TC_042 PASS: No overdue balance -> " + overdueAmount);

		} else {

			System.out.println("❌ TC_042 FAIL: Unexpected overdue amount -> " + overdueAmount);
		}
		Thread.sleep(2000);
	}

	@Test
	public void TC_043_verifyOverdueAmountColor() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

		// =============================================
		// 🔹 Capture Overdue Element
		// =============================================
		WebElement overdueElement = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@title,'Overdue')]")));

		String overdueAmount = overdueElement.getText().trim();
		String color = overdueElement.getCssValue("color");

		System.out.println("Overdue Amount: " + overdueAmount);
		System.out.println("Overdue Color : " + color);

		// =============================================
		// 🔹 Validation (Red color check)
		// =============================================

		// Typical red in rgba format
		if (color.contains("255, 0, 0") || color.contains("220, 38, 38")) {

			System.out.println("✅ TC_043 PASS: Overdue amount is displayed in RED");

		} else {

			System.out.println("❌ TC_043 FAIL: Overdue amount is NOT in red -> " + color);
		}
		Thread.sleep(2000);
	}

	@Test
	public void TC_044_verifyOverdueAmountDisplayed() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

		// =============================================
		// 🔹 Capture Overdue Amount
		// =============================================
		WebElement overdueElement = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@title,'Overdue')]")));

		String overdueAmount = overdueElement.getText().trim();

		System.out.println("Overdue Amount: " + overdueAmount);

		// =============================================
		// 🔹 Validation (should NOT be $0)
		// =============================================
		if (overdueAmount.equals("$0.00") || overdueAmount.equalsIgnoreCase("N/A")) {

			System.out.println("❌ TC_044 FAIL: No overdue amount found -> " + overdueAmount);

		} else {

			System.out.println("✅ TC_044 PASS: Overdue amount displayed -> " + overdueAmount);
		}
		Thread.sleep(2000);
	}

	@Test
	public void TC_045_verifyManageInvoicesNavigation() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

		// =============================================
		// 🔹 Click "Manage Invoices"
		// =============================================
		WebElement manageInvoiceBtn = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Manage Invoices']")));

		manageInvoiceBtn.click();

		// =============================================
		// 🔹 Verify Navigation (Transaction History Page)
		// =============================================

		// Option 1: Verify using page heading
		boolean isTransactionPage = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Transaction')]")))
				.isDisplayed();

		// Option 2 (backup): table presence
		boolean isTablePresent = driver.findElements(By.xpath("//table//tr")).size() > 0;

		// =============================================
		// 🔹 Validation
		// =============================================
		if (isTransactionPage || isTablePresent) {

			System.out.println("✅ TC_045 PASS: Redirected to Transaction History Report");

		} else {

			System.out.println("❌ TC_045 FAIL: Not redirected to Transaction History page");
		}
		Thread.sleep(2000);
	}

	@Test
	public void TC_046_verifyManagePaymentOptionsNavigation() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

		// =============================================
		// 🔹 Step 1: Navigate back to Dashboard
		// =============================================
		driver.navigate().back();

		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Manage Invoices']")));

		// =============================================
		// 🔹 Step 2: Click "Manage Payment Options"
		// =============================================
		WebElement paymentOptionsBtn = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//button[normalize-space()='Manage Payment Options']")));

		paymentOptionsBtn.click();

		// =============================================
		// 🔹 Step 3: STRONG VALIDATION (NO TEXT BASED)
		// =============================================

		// ✅ Option 1: URL check (MOST STABLE)
		boolean urlCheck = wait.until(driver -> driver.getCurrentUrl().toLowerCase().contains("payment"));

		// ✅ Option 2: Payment form / input presence
		boolean formPresent = driver.findElements(By.xpath("//input | //button[contains(text(),'Add')]")).size() > 0;

		// =============================================
		// 🔹 Validation
		// =============================================
		if (urlCheck || formPresent) {

			System.out.println("✅ TC_046 PASS: Redirected to Saved Payment Methods page");

		} else {

			System.out.println("❌ TC_046 FAIL: Navigation failed");
		}
		Thread.sleep(2000);
	}

}
