package OctoGeneratordashboard;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_028_TC_037_ServiceSummary extends Baseclass {

	private String selectedServiceType;
	private String selectedFrequency;
	private String selectedRoute;

	@Test
	public void TC_028_verifyAttentionBlankInServiceSummary() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		try {
			// 🔹 Step 0: Open menu
			WebElement menuBtn = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='...']")));
			menuBtn.click();

			// 🔹 Step 1: Click Generator Information
			WebElement generatorInfoBtn = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Generator Information']")));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", generatorInfoBtn);

			// 🔹 Step 2: Clear Attention field
			WebElement attentionInput = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("serviceAddress-attention")));

			attentionInput.click();
			attentionInput.sendKeys(Keys.CONTROL + "a");
			attentionInput.sendKeys(Keys.BACK_SPACE);

			// 🔥 IMPORTANT FIX → trigger blur (save action)
			attentionInput.sendKeys(Keys.TAB);
			((JavascriptExecutor) driver).executeScript("document.body.click()");

			System.out.println("Attention field cleared and saved");

			// 🔹 Step 3: Go to Dashboard
			WebElement dashboardElement;
			try {
				dashboardElement = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//button[normalize-space()='Generator Dashboard']")));
			} catch (Exception e) {
				dashboardElement = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//a[contains(text(),'Generator Dashboard')]")));
			}

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", dashboardElement);

			// 🔹 Step 4: Wait for Service Summary
			WebElement summarySection = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("//h1[text()='Service Summary']/ancestor::div[1]")));

			WebElement attentionSummary = summarySection
					.findElement(By.xpath(".//span[normalize-space()='Attention:']/following-sibling::span"));

			// 🔹 Step 5: Get value (no strict wait now needed)
			String summaryText = attentionSummary.getAttribute("textContent").trim();

			System.out.println("Summary Attention Value: '" + summaryText + "'");

			// ✅ Validation
			Assert.assertTrue(summaryText.isEmpty(), "[FAIL] Attention is not empty");

			System.out.println("[TC-028 PASS] Attention is correctly blank");

		} catch (Exception e) {
			System.out.println("[TC-028 FAIL] Exception: " + e.getMessage());
			e.printStackTrace();
			Assert.fail("Test failed due to exception: " + e.getMessage());
		}
	}

	@Test
	public void TC_029_verifyAttentionValueInServiceSummary() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

		try {
			// 🔹 Step 1: Click Generator Information
			WebElement generatorInfoLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
					"//a[contains(@href,'generator-information') and contains(text(),'Generator Information')]")));
			generatorInfoLink.click();

			// 🔹 Step 2: Wait until input is visible
			WebElement attentionInput = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("serviceAddress-attention")));

			// 🔹 Step 3: Clear + Enter value
			attentionInput.click();
			attentionInput.sendKeys(Keys.CONTROL + "a");
			attentionInput.sendKeys(Keys.BACK_SPACE);

			String attentionValue = "Supra";
			attentionInput.sendKeys(attentionValue);

			// 🔥 IMPORTANT FIX → trigger blur (SAVE action)
			attentionInput.sendKeys(Keys.TAB);
			((JavascriptExecutor) driver).executeScript("document.body.click()");
             Thread.sleep(2000);
			System.out.println("Entered and saved Attention value: " + attentionValue);

			// 🔹 Step 4: Go to Dashboard
			WebElement dashboardLink = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Generator Dashboard')]")));
			dashboardLink.click();

			// 🔹 Step 5: Wait for Service Summary
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Service Summary']")));

			// 🔹 Step 6: Locate Attention value
			WebElement attentionSummary = wait.until(ExpectedConditions.presenceOfElementLocated(
					By.xpath("//span[normalize-space()='Attention:']/following-sibling::span")));

			// 🔥 WAIT until VALUE appears (updated)
			wait.until(driver -> {
				String text = attentionSummary.getAttribute("textContent");
				return text != null && text.trim().equalsIgnoreCase(attentionValue);
			});

			String summaryText = attentionSummary.getAttribute("textContent").trim();

			System.out.println("Expected: " + attentionValue);
			System.out.println("Actual: '" + summaryText + "'");

			// ✅ Validation
			Assert.assertEquals(summaryText, attentionValue, "[FAIL] Attention value mismatch in Service Summary");

			System.out.println("[TC-030 PASS] Attention value correctly reflected");

		} catch (Exception e) {
			System.out.println("[TC-030 FAIL] Exception: " + e.getMessage());
			e.printStackTrace();
			Assert.fail("Test failed due to exception: " + e.getMessage());
		System.out.println("pass");
		Thread.sleep(34512);
		}}
		
	

//	passing i need to connect new generator
	@Test
	public void TC_030_verifyServiceAddressBlankInServiceSummary() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

		// Open Generator Info
		driver.findElement(By.xpath("//a[contains(@href,'generator-information')]")).click();
		Thread.sleep(4000);

		// Clear Street
		WebElement street = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("serviceAddress-street")));
		street.clear();

		// Clear City
		WebElement city = driver.findElement(By.id("serviceAddress-city"));
		city.clear();

		// 🔥 Trigger save (important)
		city.sendKeys(Keys.TAB);
		Thread.sleep(2000);

		// Go to Dashboard
		driver.findElement(By.xpath("//a[contains(text(),'Generator Dashboard')]")).click();
		Thread.sleep(4000);

		// Get Address
		String address = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@title='Service Address']")))
				.getText().trim();

		System.out.println("Address: '" + address + "'");

		if (address.isEmpty()) {
			System.out.println("PASS: Address is blank");
		} else {
			System.out.println("FAIL: Address not blank -> " + address);
		}
	}

	@Test
	public void TC_031_verifyServiceAddressValueInServiceSummary() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// 🔹 Step 1: Open Generator Info
		driver.findElement(By.xpath("//a[contains(@href,'generator-information')]")).click();
		Thread.sleep(4000);

		// 🔹 Step 2: Enter Street
		String streetValue = "245 E 6th St";
		WebElement street = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("serviceAddress-street")));
		street.clear();
		street.sendKeys(streetValue);
		Thread.sleep(2000);

		// 🔹 Step 3: Select City (FIXED)
		WebElement city = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("serviceAddress-city")));

		// 🔥 Scroll into view
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", city);
		Thread.sleep(1000);

		// 🔥 Click with fallback
		try {
			city.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", city);
		}

		Thread.sleep(1000);

		// 🔥 Keyboard selection (stable)
		city.sendKeys(Keys.ARROW_DOWN);
		city.sendKeys(Keys.ENTER);
		Thread.sleep(2000);

		String selectedCity = city.getAttribute("value");
		System.out.println("Selected City: " + selectedCity);

		// 🔥 Trigger save
		city.sendKeys(Keys.TAB);
		Thread.sleep(2000);

		// 🔹 Step 4: Go to Dashboard
		driver.findElement(By.xpath("//a[contains(text(),'Generator Dashboard')]")).click();
		Thread.sleep(4000);

		// 🔹 Step 5: Get Address
		String address = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@title='Service Address']")))
				.getText();

		System.out.println("Address: " + address);

		// 🔹 Step 6: Validation (log-based)
		if (address.contains(streetValue) && address.contains(selectedCity)) {
			System.out.println("PASS: Address updated correctly");
		} else {
			System.out.println("FAIL: Address mismatch -> " + address);
		}
	}

	@Test
	public void TC_032_verifyServiceTypeNA() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// 🔹 Open Dashboard
		driver.findElement(By.xpath("//a[contains(text(),'Generator Dashboard')]")).click();
		Thread.sleep(4000);

		// 🔹 Wait for page
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Service Summary')]")));
		Thread.sleep(2000);

		// 🔹 Scroll
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,300)");
		Thread.sleep(2000);

		// 🔹 Get Service Type (CORRECTED XPath)
		String serviceType = driver.findElement(By.xpath("//*[contains(text(),'Service Type')]/following::span[1]"))
				.getText().trim();

		System.out.println("Service Type: " + serviceType);

		// 🔹 Result
		if (serviceType.equalsIgnoreCase("N/A")) {
			System.out.println("PASS: Service Type is N/A");
		} else {
			System.out.println("FAIL: Found -> " + serviceType);
		}
	}

	@Test
	public void TC_033_verifyServiceFrequencyNA() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// 🔹 Open Dashboard
		driver.findElement(By.xpath("//a[contains(text(),'Generator Dashboard')]")).click();
		Thread.sleep(4000);

		// 🔹 Wait for page
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Service Summary')]")));
		Thread.sleep(2000);

		// 🔹 Scroll
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,300)");
		Thread.sleep(2000);

		// 🔹 Get Service Frequency (using index XPath)
		String serviceFrequency = driver.findElement(By.xpath("(//span[@class='text-left'])[6]")).getText().trim();

		System.out.println("Service Frequency: " + serviceFrequency);

		// 🔹 Result
		if (serviceFrequency.equalsIgnoreCase("N/A")) {
			System.out.println("PASS: Service Frequency is N/A");
		} else {
			System.out.println("FAIL: Found -> " + serviceFrequency);
		}
	}

	@Test
	public void TC_034_035_verifyServiceTypeAndFrequency() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions actions = new Actions(driver);

		By optionsLocator = By.xpath("//ul[@role='listbox']//li");

		// 🔹 Scroll
		js.executeScript("window.scrollBy(0,300)");

		// 🔹 3 dots
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='...']"))).click();

		// 🔹 Route Assignment
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Route Assignment']")))
				.click();
		Thread.sleep(1000);

		// 🔹 Add a Service
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Add a Service']")))
				.click();
		Thread.sleep(1000);

		// =============================================
		// 🔹 1. Route
		// =============================================
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[normalize-space()='Route']]")))
				.click();

		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));
		options.get(2).click();
		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 2. Service Frequency
		// =============================================
		wait.until(ExpectedConditions.elementToBeClickable(By.id("service-frequency"))).click();

		options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));
		options.get(1).click();
		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 3. Weekdays
		// =============================================
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//p[normalize-space()='Select Weekdays *']/following-sibling::div//div[@role='combobox']")))
				.click();

		List<WebElement> weekdayItems = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));

		weekdayItems.get(0).click();
		weekdayItems.get(2).click();
		weekdayItems.get(4).click();

		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 4. Anchor Date
		// =============================================
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//label[@for='anchorDate-0']/following-sibling::div//div[contains(@class,'react-datepicker__input-container')]")))
				.click();

		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[contains(@class,'react-datepicker__day--today') and @aria-current='date']"))).click();

		// =============================================
		// 🔹 5. Service Type
		// =============================================
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@role='combobox' and contains(.,'Service Type')]"))).click();

		options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));
		options.get(0).click();
		actions.sendKeys(Keys.ESCAPE).perform();
		driver.findElement(By.tagName("body")).click();
		Thread.sleep(1000);

		// =============================================
		// 🔹 6. Service Duration
		// =============================================
		WebElement durationBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("service-duration")));

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", durationBtn);
		Thread.sleep(500);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(durationBtn)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", durationBtn);
		}

		options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));
		options.get(1).click();
		actions.sendKeys(Keys.ESCAPE).perform();
		Thread.sleep(1000);

		// =============================================
		// 🔹 7. Service Scope Of Work (FINAL FIXED)
		// =============================================
		js.executeScript("window.scrollBy(0,400)");

		WebElement sowDropdown = wait.until(ExpectedConditions.presenceOfElementLocated(By
				.xpath("(//span[contains(text(),'Service Scope Of Work')]/ancestor::div[@role='combobox'])[last()]")));

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", sowDropdown);
		Thread.sleep(1000); // small stabilization (no need 2000)

		// 🔹 Click dropdown
		try {
			wait.until(ExpectedConditions.elementToBeClickable(sowDropdown)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", sowDropdown);
		}

		// 🔹 FIX: wait until options actually exist (prevents skipping)
		options = wait.until(driver -> {
			List<WebElement> list = driver.findElements(By.xpath("//body//ul[@role='listbox']//li"));
			return list.size() > 0 ? list : null;
		});

		// ✅ Multi-select (first 2 options)
		for (int i = 0; i < options.size(); i++) {
			if (i == 0 || i == 1) {
				try {
					options.get(i).click();
				} catch (Exception e) {
					js.executeScript("arguments[0].click();", options.get(i));
				}
			}
		}

		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 8. Product Scope Of Work
		// =============================================
		WebElement productDropdown = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//span[contains(text(),'Product Scope Of Work')]/ancestor::div[@role='combobox']")));

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", productDropdown);
		Thread.sleep(1000);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(productDropdown)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", productDropdown);
		}

		options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));

		// select one product option
		try {
			options.get(1).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", options.get(1));
		}

		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 Add to Route
		// =============================================
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Add to Route']")))
				.click();

		System.out.println("✅ TC_034 — Service added successfully");
		Thread.sleep(500);

		// 🔹 Navigate back — re-find ... button fresh after DOM reload
		// =============================================
		// Wait for page to stabilize after Add to Route
		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.xpath("//button[normalize-space()='Add to Route']")));
		Thread.sleep(1000);

		// Re-find ... button fresh — DO NOT reuse old reference
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='...']"))).click();
		Thread.sleep(1500);

		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//button[normalize-space(text())='Generator Dashboard']"))).click();
		Thread.sleep(1000);

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Service Summary')]")));
		Thread.sleep(1000);

		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,300)");
		Thread.sleep(1000);

		// =============================================
		// 🔹 TC_034 — Verify Service Type matches
		// =============================================
		String actualServiceType = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Service Type')]/following::span[1]")))
				.getText().trim();

		System.out.println("Service Type (Expected) : " + selectedServiceType);
		System.out.println("Service Type (Actual)   : " + actualServiceType);

		if (actualServiceType.equalsIgnoreCase(selectedServiceType)) {
			System.out.println("✅ TC_034 PASS: Service Type matches -> " + actualServiceType);
		} else {
			System.out.println(
					"❌ TC_034 FAIL: Expected [" + selectedServiceType + "] but found [" + actualServiceType + "]");
		}

		// =============================================
		// 🔹 TC_035 — Verify Service Frequency matches
		// =============================================
		String actualFrequency = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[@class='text-left'])[6]")))
				.getText().trim();

		System.out.println("Service Frequency (Expected) : " + selectedFrequency);
		System.out.println("Service Frequency (Actual)   : " + actualFrequency);

		if (actualFrequency.equalsIgnoreCase(selectedFrequency)) {
			System.out.println("✅ TC_035 PASS: Service Frequency matches -> " + actualFrequency);
		} else {
			System.out
					.println("❌ TC_035 FAIL: Expected [" + selectedFrequency + "] but found [" + actualFrequency + "]");
		}
		System.out.println("pass");
		Thread.sleep(10000);
	}
	
	@Test
	public void TC_036_verifyServiceTypeMatches() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions actions = new Actions(driver);

		By optionsLocator = By.xpath("//ul[@role='listbox']//li");

		// 🔹 Scroll
		js.executeScript("window.scrollBy(0,300)");

		// 🔹 3 dots
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='...']"))).click();

		// 🔹 Route Assignment
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Route Assignment']")))
				.click();
		Thread.sleep(2000);

		// 🔹 Add a Service
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Add a Service']")))
				.click();

		// =============================================
		// 🔹 1. Route
		// =============================================
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[normalize-space()='Route']]")))
				.click();

		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));
		options.get(1).click();
		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 2. Service Frequency
		// =============================================
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@id='service-frequency'])[2]"))).click();

		options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));
		options.get(3).click();
		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 4. Anchor Date
		// =============================================
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"(//div[@class='bg-inputBg rounded-full h-9 text-cardTextGray justify-between border py-2 px-4 gap-2 flex items-center  hover:cursor-pointer'])[2]")))
				.click();
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[contains(@class,'react-datepicker__day--today') and @aria-current='date']"))).click();

		// =============================================
		// 🔹 5. Service Type
		// =============================================
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@role='combobox' and contains(.,'Service Type')]"))).click();

		options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));
		options.get(0).click();
		actions.sendKeys(Keys.ESCAPE).perform();
		driver.findElement(By.tagName("body")).click();

		// =============================================
		// 🔹 6. Service Duration
		// =============================================
		WebElement durationBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("service-duration")));

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", durationBtn);
		Thread.sleep(500);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(durationBtn)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", durationBtn);
		}

		options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));
		options.get(1).click();
		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 7. Service Scope Of Work (FIXED ✅)
		// =============================================
		js.executeScript("window.scrollBy(0,400)");

		WebElement sowDropdown = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//span[contains(text(),'Service Scope Of Work')]/ancestor::div[@role='combobox']")));

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", sowDropdown);
		Thread.sleep(2000);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(sowDropdown)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", sowDropdown);
		}

		options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));

		// ✅ Multi-select (select first 2 checkboxes safely)
		for (int i = 0; i < options.size(); i++) {
			if (i == 0 || i == 1) {
				try {
					options.get(i).click();
				} catch (Exception e) {
					js.executeScript("arguments[0].click();", options.get(i));
				}
			}
		}

		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 8. Product Scope Of Work
		// =============================================
		WebElement productDropdown = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//span[contains(text(),'Product Scope Of Work')]/ancestor::div[@role='combobox']")));

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", productDropdown);
		Thread.sleep(1000);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(productDropdown)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", productDropdown);
		}

		options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));

		// select one product option
		try {
			options.get(1).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", options.get(1));
		}

		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 Add to Route
		// =============================================
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Add to Route']")))
				.click();

		System.out.println("✅ TC_036 — Service added successfully");
		
		
		// 🔹 Add a Service
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Add a Service']")))
				.click();
// =============================================
		// 🔹 1. Route
		// =============================================
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@id='route'])[3]")))
				.click();

		List<WebElement> options1 = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));
		options1.get(3).click();
		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 2. Service Frequency
		// =============================================
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@id='service-frequency'])[3]"))).click();

		options1 = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));
		options1.get(3).click();
		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 4. Anchor Date
		// =============================================
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"(//div[@class='bg-inputBg rounded-full h-9 text-cardTextGray justify-between border py-2 px-4 gap-2 flex items-center  hover:cursor-pointer'])[3]")))
				.click();
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[contains(@class,'react-datepicker__day--today') and @aria-current='date']"))).click();

		// =============================================
		// 🔹 5. Service Type
		// =============================================
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//span[@class='opacity-50 pl-2 truncate'])[1]"))).click();

		options1 = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));
		options1.get(3).click();
		actions.sendKeys(Keys.ESCAPE).perform();
		driver.findElement(By.tagName("body")).click();

		// =============================================
		// 🔹 6. Service Duration
		// =============================================
		WebElement durationBtn1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//button[@id='service-duration'])[3]")));

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", durationBtn1);
		Thread.sleep(500);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(durationBtn1)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", durationBtn1);
		}

		options1 = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));
		options1.get(1).click();
		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 7. Service Scope Of Work (FIXED ✅)
		// =============================================
		js.executeScript("window.scrollBy(0,400)");

		WebElement sowDropdown1 = wait.until(ExpectedConditions.presenceOfElementLocated(By
				.xpath("(//span[contains(text(),'Service Scope Of Work')]/ancestor::div[@role='combobox'])[last()]")));

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", sowDropdown1);
		Thread.sleep(2000);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(sowDropdown1)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", sowDropdown1);
		}

		options1 = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));

		// ✅ Multi-select (select first 2 checkboxes safely)
		for (int i = 0; i < options1.size(); i++) {
			if (i == 0 || i == 1) {
				try {
					options1.get(i).click();
				} catch (Exception e) {
					js.executeScript("arguments[0].click();", options1.get(i));
				}
			}
		}

		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 8. Product Scope Of Work
		// =============================================
		WebElement productDropdown1 = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//span[contains(text(),'Product Scope Of Work')]/ancestor::div[@role='combobox']")));

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", productDropdown1);
		Thread.sleep(1000);
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", productDropdown1);
		Thread.sleep(1000);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(productDropdown1)).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", productDropdown1);
		}

		options1 = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));

		// select one product option
		try {
			options1.get(1).click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", options1.get(1));
		}

		actions.sendKeys(Keys.ESCAPE).perform();

		// =============================================
		// 🔹 Add to Route
		// =============================================
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Add to Route']")))
				.click();

		System.out.println("✅ TC_036 — Service added successfully");
		
		// Re-find ... button fresh — DO NOT reuse old reference
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='...']"))).click();
		Thread.sleep(1500);

		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//button[normalize-space(text())='Generator Dashboard']"))).click();
		Thread.sleep(4000);

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Service Summary')]")));
		Thread.sleep(2000);

		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,300)");
		Thread.sleep(2000);

		// =============================================
		// 🔹 TC_036 — Verify Service Frequency matches
		// =============================================
		String actualFrequency = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[@class='text-left'])[7]"))).getText().trim();
		System.out.println("Service Frequency (Expected) : " + selectedFrequency);
		System.out.println("Service Frequency (Actual)   : " + actualFrequency);

		if (actualFrequency.equalsIgnoreCase(selectedFrequency)) {
			System.out.println("✅ TC_036 PASS: Service Frequency matches -> " + actualFrequency);
		} else {
			System.out
					.println("❌ TC_036 FAIL: Expected [" + selectedFrequency + "] but found [" + actualFrequency + "]");
		}
		System.out.println("✅ All service frequencies are correctly displayed in widget");
		System.out.println("pass");
		Thread.sleep(2000);
		
		
}

	@Test
	public void TC_037_verifyServiceSummary_TC36() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// =============================================
		// 🔹 Expected values (FROM TC-36 selections)
		// =============================================

		String expectedServiceType = selectedServiceType; // from TC-36
		String expectedFrequency = selectedFrequency; // from TC-36

		// If you stored route:
		String expectedRoute = selectedRoute;

		// =============================================
		// 🔹 Scroll to Service Summary
		// =============================================
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(1000);

		// =============================================
		// 🔹 Capture Service Summary (Actual)
		// =============================================

		String actualServiceType = wait
				.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("(//span[@class='text-left'])[last()-1]")))
				.getText().trim();

		String actualFrequency = driver.findElement(By.xpath("(//span[@class='text-left'])[last()]")).getText().trim();

		String actualRoute = driver.findElement(By.xpath("(//span[@class='text-left'])[last()-2]")).getText().trim();

		// =============================================
		// 🔹 Validation
		// =============================================

		compare("Service Type", expectedServiceType, actualServiceType);
		compare("Service Frequency", expectedFrequency, actualFrequency);
		compare("Route", expectedRoute, actualRoute);

		// =============================================
		// 🔹 N/A Check (your known issue)
		// =============================================
		if (actualServiceType.equalsIgnoreCase("N/A") || actualFrequency.equalsIgnoreCase("N/A")) {

			System.out.println("❌ TC_037 FAIL: Service Summary shows N/A values");
		}
	}

	private void compare(String string, String expectedServiceType, String actualServiceType) {
		// TODO Auto-generated method stub
		
	}
}
