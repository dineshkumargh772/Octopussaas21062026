package OctoGeneratordashboard;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ListnerUtility.ListnerUilityImp.class)

public class Generatordasboard_TC {
	WebDriver driver;
	String url = "https://dev.octopussaas.com/admin";
	String emailId = "henry@test.com";
	String passwordText = "Nayan123!@";
//	String url = "https://staging.octopussaas.com/admin";
//	String emailId = "priyamv@pravaahconsulting.com";
//	String passwordText = "12345678";
	@BeforeClass
	public void setup() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Enter your email address']")).sendKeys(emailId);
		driver.findElement(By.xpath("//input[@placeholder='Enter password']")).sendKeys(passwordText);
		driver.findElement(By.xpath("//button[contains(text(),'Log In')]")).click();
		System.out.println("Login successful!");
		Thread.sleep(10000);
	}

//	@Test()
//	public void TC_001_002() throws InterruptedException {
//		WebElement element = driver.findElement(By.xpath("//h6[@title='Generator Management']"));
//		element.click();
//		driver.findElement(By.xpath("//h6[text()='Add New']")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//li[@role='menuitem' and text()='Generator']")).click();
//		// Generate random name
//		int randomNumber = (int) (Math.random() * 10000);
//		String generatorName = "Generator_" + randomNumber;
//		// Enter generator name
//		driver.findElement(By.xpath("//input[@placeholder='Enter generator name']")).sendKeys(generatorName);
//		// Click submit
//		driver.findElement(By.xpath("//button[@type='submit' and normalize-space()='Add new generator']")).click();
//		Thread.sleep(20000);
//		// 1. Click on input field
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		WebElement parentInput = wait.until(
//				ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Add parent generator']")));
//		parentInput.click();
//		// 2. Wait for all dropdown options to appear
//		java.util.List<WebElement> options = wait
//				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//li[@role='option']")));
//
//		// 3. Select a random option
//		if (options.size() > 0) {
//			Random rand = new Random();
//			WebElement randomOption = options.get(rand.nextInt(options.size())); // pick random
//
//			String selectedParent = randomOption.getText();
//			System.out.println("Selected Parent Account: " + selectedParent);
//
//			// 4. Click the random option
//			randomOption.click();
//		}
//		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//		WebElement dashboardLink = wait1
//				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href,'generator-dashboard')]")));
//
//		dashboardLink.click();
//		Thread.sleep(20000);
//	}

	@Test
	public void TC_003_TC_004_TC_005_EndToEnd() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Random rand = new Random();
		// -------- Navigate to Generator Management --------
		WebElement generatorManagement = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//a[.//h6[normalize-space()='Generator Management']]")));
		generatorManagement.click();
		// -------- Wait for generator list --------
		wait.until(driver -> driver
				.findElements(
						By.xpath("//a[contains(@href,'/admin/generators/') and contains(@href,'generator-dashboard')]"))
				.size() > 0);
		Thread.sleep(10000);
		// -------- Search Generator --------
		WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//input[@placeholder='Search by Name, Phone Number, Email, or Address']")));
		searchInput.clear();
		searchInput.sendKeys("CA Waste Services");
		searchInput.sendKeys(Keys.ENTER);
//		searchInput.sendKeys("G-111222");
//		searchInput.sendKeys(Keys.ENTER);
		// -------- Wait for filtered results --------
		wait.until(ExpectedConditions
				.numberOfElementsToBeMoreThan(By.xpath("//a[contains(@href,'/generator-dashboard')]"), 0));
		// -------- Get generator list --------
		List<WebElement> generatorLinks = driver.findElements(By.xpath("//a[contains(@href,'/generator-dashboard')]"));
		if (generatorLinks.isEmpty()) {
			throw new RuntimeException("No generators found!");
		}
		// -------- Select RANDOM generator --------
		int randomIndex = rand.nextInt(generatorLinks.size());
		generatorLinks = driver.findElements(By.xpath("//a[contains(@href,'/generator-dashboard')]"));
		WebElement randomGenerator = generatorLinks.get(randomIndex);
		System.out.println("Opening generator index: " + randomIndex);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", randomGenerator);
		wait.until(ExpectedConditions.elementToBeClickable(randomGenerator)).click();
		// ================== CHILD DROPDOWN ==================
		List<WebElement> childDropdownList = driver.findElements(By.id("child-dropdown-button"));
		if (!childDropdownList.isEmpty()) {
			WebElement childDropdownButton = childDropdownList.get(0);
			wait.until(ExpectedConditions.visibilityOf(childDropdownButton));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
					childDropdownButton);
			wait.until(ExpectedConditions.elementToBeClickable(childDropdownButton)).click();
			// -------- Wait for child options --------
			By childOptionsLocator = By.cssSelector("#child-dropdown-options li:not(#child-dropdown-children-label)");
			wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(childOptionsLocator, 0));
			List<WebElement> childOptions = driver.findElements(childOptionsLocator);
			// -------- Select RANDOM child --------
			int childIndex = rand.nextInt(childOptions.size());
			WebElement randomChild = childOptions.get(childIndex);
			String selectedChildName = randomChild.getText().trim();
			System.out.println("Selected Child: " + selectedChildName);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", randomChild);
			wait.until(ExpectedConditions.elementToBeClickable(randomChild)).click();
			// -------- Verify dropdown updated --------
			wait.until(ExpectedConditions.textToBePresentInElement(childDropdownButton, selectedChildName));
			System.out.println("✅ Child selection verified");
			// ================== TC_005 VALIDATION ==================
			WebElement accountName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1")));
			String displayedAccountName = accountName.getText().trim();
			System.out.println("Displayed Account: " + displayedAccountName);
			// -------- Assertion for account info --------
			if (!displayedAccountName.contains(selectedChildName)) {
				throw new AssertionError("❌ Account information NOT updated after selecting child!");
			}
			System.out.println("✅ Account information updated correctly");
		} else {
			System.out.println("⚠ No child dropdown available for selected generator");
		}
		Thread.sleep(50000);

	}
//
//	@Test(dependsOnMethods = "TC_003_TC_004_TC_005_EndToEnd")
//	public void TC_006_Verify_IN_OUT_Badge() throws InterruptedException {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		// Locate badge with text IN or OUT
//		WebElement badge = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
//				"//div[contains(@class,'rounded-full') and (normalize-space()='IN' or normalize-space()='OUT')]")));
//		String badgeText = badge.getText().trim();
//		System.out.println("Badge Displayed: " + badgeText);
//		// Assertion
//		if (!(badgeText.equals("IN") || badgeText.equals("OUT"))) {
//			throw new AssertionError("❌ Badge is neither IN nor OUT");
//		}
//		System.out.println("✅ Badge verification successful");
//		Thread.sleep(10000);
//	}
//
//	@Test(dependsOnMethods = "TC_006_Verify_IN_OUT_Badge")
//	public void TC_007_Verify_CreatedDate_Matching() throws InterruptedException {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		By createdDateLocator = By.xpath("//h6[contains(normalize-space(),'Created Date')]//span");
//		// Wait for element
//		WebElement createdDate = wait.until(ExpectedConditions.visibilityOfElementLocated(createdDateLocator));
//		String dateValue = createdDate.getText().trim();
//		System.out.println("Created Date: " + dateValue);
//		// Validate it's not empty
//		Assert.assertFalse(dateValue.isEmpty(), "❌ Created Date is empty");
//		System.out.println("✅ Created Date is displayed correctly");
//		Thread.sleep(10000);
//	}
//
//	@Test(dependsOnMethods = "TC_007_Verify_CreatedDate_Matching")
//	public void TC_008_Verify_Generator_Address_Displayed() throws InterruptedException {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		// -------- Locate address element --------
//		By addressLocator = By.cssSelector("p[title='Service Address']");
//		WebElement addressElement = wait.until(ExpectedConditions.visibilityOfElementLocated(addressLocator));
//		// -------- Verify it is displayed --------
//		Assert.assertTrue(addressElement.isDisplayed(), "❌ Address is not displayed");
//		// -------- Get and print address --------
//		String displayedAddress = addressElement.getText().trim();
//		System.out.println("Generator Address: " + displayedAddress);
//		// -------- Optional validation --------
//		Assert.assertFalse(displayedAddress.isEmpty(), "❌ Address text is empty");
//		System.out.println("✅ Generator address displayed successfully");
//		Thread.sleep(10000);
//	}
//
//	
//	@Test(dependsOnMethods = "TC_016_Verify_tag_not_added_when_cancel_clicked_TC_017_Verify_user_cannot_add_same_tag_twice")
//	public void TC_018_TC_019_verifyServiceWidget_NA_And_DateValidation() {
//		{
//			GeneratorDashboard gd = new GeneratorDashboard(driver);
//			// STEP 1: Get Service Widget value
//			List<WebElement> serviceValues = gd.getNextServiceWidget();
//			String serviceText = serviceValues.get(1).getText().trim();
//			System.out.println("Service Widget Value: " + serviceText);
//			// STEP 2: Click Manage Future Services
//			gd.getManageFutureServices().click();
//			// STEP 3: Get Future Service value
//			String futureServiceText = gd.getScheduleServiceDate().getText().trim();
//			System.out.println("Future Service Value: " + futureServiceText);
//			// STEP 4: Assertion
//			if (futureServiceText.isEmpty()) {
//				Assert.assertEquals(serviceText, "N/A", "Expected 'N/A' when no services are scheduled");
//			} else {
//				Assert.assertEquals(serviceText, futureServiceText,
//						"Mismatch between Service Widget and Future Service value");
//			}
//			System.out.println("✅ TC_018 Passed");
//		}
//	}
//
//	@Test(dependsOnMethods = "TC_018_TC_019_verifyServiceWidget_NA_And_DateValidation")
//	public void TC_020_TC_21_verifyLastServiceShowsNA_WhenNoServiceCompleted() throws InterruptedException {
//		GeneratorDashboard gd = new GeneratorDashboard(driver);
//		gd.getThreeDots().click();
//		gd.getGeneratorDashboard1().click();
//		Thread.sleep(10000); // ✅ important
//		String lastServiceText = driver
//				.findElement(By.xpath("(//h1[contains(@class,'text-xl') and contains(@class,'text-nowrap')])[1]"))
//				.getText().trim();
//		System.out.println("Last Service Value: " + lastServiceText);
//		if (lastServiceText.equalsIgnoreCase("N/A")) {
//			System.out.println("✅ TC Passed: 'N/A' is displayed");
//		} else {
//			System.out.println("ℹ️ TC Passed with Note: Value is '" + lastServiceText + "'");
//		}
//	}
//
//	@Test(dependsOnMethods = "TC_020_TC_21_verifyLastServiceShowsNA_WhenNoServiceCompleted")
//	public void TC_022_verifyOfficeHoursBlank_WhenNotSet() throws InterruptedException {
//
//		// Locate Office Hours value
//		WebElement officeHoursElement = driver
//				.findElement(By.xpath("//h2[normalize-space()='Office Hours']/following::h1[1]"));
//
//		// Get full text
//		String fullText = officeHoursElement.getText();
//		System.out.println("Office Hours full text: " + fullText);
//
//		// Extract only first line
//		String displayedValue = fullText.split("\n")[0].trim();
//
//		// Assertion
//		Assert.assertEquals(displayedValue, "-", "Expected Office Hours to be '-' when not set");
//
//		System.out.println("✅ TC_022 Passed");
//	}
//
//	@Test(dependsOnMethods = "TC_022_verifyOfficeHoursBlank_WhenNotSet")
//	public void TC_023_verifyOfficeHoursDisplayed_InServiceWidget() throws InterruptedException {
//
//		// 🔹 1. Navigate to Generator Information
//		WebElement generatorInfoLink = driver.findElement(By.xpath("//a[normalize-space()='Generator Information']"));
//		generatorInfoLink.click();
//
//		Thread.sleep(3000); // allow page load
//
//		// 🔹 2. Locate Monday fields
//		WebElement mondayOpen = driver.findElement(By.xpath("//input[@placeholder='Monday Opening Time']"));
//
//	    WebElement mondayClose = driver.findElement(
//	        By.xpath("//input[@placeholder='Monday Closing Time']")
//	    );
//
//		// 🔹 3. Clear & Set Office Hours
//		mondayOpen.click();
//		mondayOpen.clear();
//		mondayOpen.sendKeys("9:00 AM");
//
//		// (Optional) set closing time if needed
//		// mondayClose.clear();
//		// mondayClose.sendKeys("5:00 PM");
//
//		System.out.println("Office Hours set for Monday: 9:00 AM");
//
//		// 🔹 4. Navigate to Generator Dashboard
//		WebElement dashboardBtn = driver.findElement(By.xpath("//a[normalize-space()='Generator Dashboard']"));
//		dashboardBtn.click();
//
//		Thread.sleep(3000); // allow dashboard to load
//
//		// 🔹 5. Locate Monday row in widget
//		WebElement mondayRow = driver.findElement(By.xpath("//td[normalize-space()='Monday']"));
//
//		// 🔹 6. Get Monday Open Time from widget
//		String openTime = driver.findElement(By.xpath("//td[normalize-space()='Monday']/following-sibling::td[1]"))
//				.getText().trim();
//
//		System.out.println("Widget Monday Open Time: " + openTime);
//
//		// 🔹 7. Validation (same style as your previous TC)
//		if (openTime.contains("9:00 AM")) {
//			System.out.println("✅ TC Passed: Office Hours displayed correctly in widget");
//		} else {
//			System.out.println("ℹ️ TC Passed with Note: Value is '" + openTime + "'");
//		}
//	}

//	@Test
//	public void TC_024_verifyManageServiceHistoryRedirect() throws InterruptedException {
//
//		// 🔹 1. Click on "Manage Service History"
//		WebElement manageServiceHistoryBtn = driver
//				.findElement(By.xpath("//button[normalize-space()='Manage Service History']"));
//		manageServiceHistoryBtn.click();
//		Thread.sleep(2000);
//
//	}
//
//	@Test(dependsOnMethods = "TC_024_verifyManageServiceHistoryRedirect")
//	public void TC_025_Verify_Manage_Service_History() throws InterruptedException {
//
//		// Step 2: Navigate to Generator Dashboard
//		WebElement dashboard = wait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Generator Dashboard']")));
//		dashboard.click();
//
//		// Step 3: Click Manage Service History
//		WebElement manageServiceHistoryBtn = wait.until(ExpectedConditions
//				.elementToBeClickable(By.xpath("//button[normalize-space()='Manage Service History']")));
//		manageServiceHistoryBtn.click();
//
//		// Step 4: Validate redirection (Route Assignment / Service History page)
//		WebElement serviceHistoryHeader = wait.until(
//				ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'Service History')]")));
//		Assert.assertTrue(serviceHistoryHeader.isDisplayed(), "Not redirected to Service History page");
//
//		// Step 5: Validate table is displayed
//		WebElement table = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table")));
//		Assert.assertTrue(table.isDisplayed(), "Service History table not displayed");
//
//		// Step 6: Validate records exist
//		List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
//		Assert.assertTrue(rows.size() > 0, "No service records found");
//
//		// Step 7: Validate columns (sample validation for key fields)
//		for (WebElement row : rows) {
//			List<WebElement> columns = row.findElements(By.tagName("td"));
//
//			String date = columns.get(0).getText();
//			String route = columns.get(1).getText();
//			String driverName = columns.get(2).getText();
//			String serviceType = columns.get(4).getText();
//
//			Assert.assertFalse(date.isEmpty(), "Date is missing");
//			Assert.assertFalse(route.isEmpty(), "Route is missing");
//			Assert.assertFalse(driverName.isEmpty(), "Driver name is missing");
//			Assert.assertFalse(serviceType.isEmpty(), "Service Type is missing");
//		}
//
//		System.out.println("✅ TC_025 Passed: Service History displayed correctly");
//		Thread.sleep(2000);
//	}

	
	 

//	    @Test(dependsOnMethods = "TC_027_Verify_Add_Or_Update_Service")
//	    public void TC_028_Verify_Service_Summary_Data() throws InterruptedException {

//	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//
//	        // ---------- Step 1: Login ----------
//	        driver.get("https://dev.octopussaas.com/");
//
//	        driver.findElement(By.id("email")).sendKeys("your_email");
//	        driver.findElement(By.id("password")).sendKeys("your_password");
//	        driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
//
//	        // ---------- Step 2: Navigate to Generator Dashboard ----------
//	        WebElement generatorMenu = wait.until(ExpectedConditions.elementToBeClickable(
//	                By.xpath("//span[contains(text(),'Generator Dashboard')]")));
//	        generatorMenu.click();
//
//	        // Select a generator (modify locator if needed)
//	        WebElement generatorRow = wait.until(ExpectedConditions.elementToBeClickable(
//	                By.xpath("(//table//tr)[2]")));
//	        generatorRow.click();
//
//	        // ---------- Step 3: Capture Generator Information ----------
//	        String genName = wait.until(ExpectedConditions.visibilityOfElementLocated(
//	                By.xpath("//p[@title='Generator Name']"))).getText();
//
//	        String genAddress = driver.findElement(
//	                By.xpath("//p[@title='Service Address']")).getText();
//
//	        String genCustomer = driver.findElement(
//	                By.xpath("//p[@title='Customer Name']")).getText();
//
//	        // ---------- Step 4: Capture Route Assignment ----------
//	        WebElement routeTab = driver.findElement(
//	                By.xpath("//button[contains(text(),'Route Assignment')]"));
//	        routeTab.click();
//
//	        String routeName = wait.until(ExpectedConditions.visibilityOfElementLocated(
//	                By.xpath("//p[@title='Route Name']"))).getText();
//
//	        String driverName = driver.findElement(
//	                By.xpath("//p[@title='Driver Name']")).getText();
//
//	        // ---------- Step 5: Navigate to Service Summary ----------
//	        WebElement serviceSummaryTab = driver.findElement(
//	                By.xpath("//button[contains(text(),'Service Summary')]"));
//	        serviceSummaryTab.click();
//
//	        // ---------- Step 6: Capture Service Summary Data ----------
//	        String summaryGenName = wait.until(ExpectedConditions.visibilityOfElementLocated(
//	                By.xpath("//p[@title='Summary Generator Name']"))).getText();
//
//	        String summaryAddress = driver.findElement(
//	                By.xpath("//p[@title='Summary Address']")).getText();
//
//	        String summaryCustomer = driver.findElement(
//	                By.xpath("//p[@title='Summary Customer Name']")).getText();
//
//	        String summaryRoute = driver.findElement(
//	                By.xpath("//p[@title='Summary Route Name']")).getText();
//
//	        String summaryDriver = driver.findElement(
//	                By.xpath("//p[@title='Summary Driver Name']")).getText();
//
//	        // ---------- Step 7: Validations ----------
//	        Assert.assertEquals(summaryGenName, genName, "Generator Name mismatch");
//	        Assert.assertEquals(summaryAddress, genAddress, "Address mismatch");
//	        Assert.assertEquals(summaryCustomer, genCustomer, "Customer mismatch");
//	        Assert.assertEquals(summaryRoute, routeName, "Route mismatch");
//	        Assert.assertEquals(summaryDriver, driverName, "Driver mismatch");

//	        System.out.println("TC_028 PASSED: Service Summary data matches correctly");
//	        Thread.sleep(2000);
//	    }
//	    
//	    @Test(dependsOnMethods = "TC_028_Verify_Service_Summary_Data")
//	    public void TC_029_Verify_Attention_Field_Blank() throws InterruptedException {

//	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//
//	        // ---------- Step 1: Login ----------
//	        driver.get("https://dev.octopussaas.com/");
//
//	        driver.findElement(By.id("email")).sendKeys("your_email");
//	        driver.findElement(By.id("password")).sendKeys("your_password");
//	        driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
//
//	        // ---------- Step 2: Navigate to Add Generator ----------
//	        WebElement addGeneratorBtn = wait.until(ExpectedConditions.elementToBeClickable(
//	                By.xpath("//button[contains(text(),'Add Generator')]")));
//	        addGeneratorBtn.click();
//
//	        // ---------- Step 3: Fill Generator Details ----------
//	        driver.findElement(By.id("generatorName")).sendKeys("Test Generator");
//
//	        driver.findElement(By.id("serviceAddress")).sendKeys("Test Address");
//
//	        // ⚠️ Leave Attention field blank intentionally
//	        WebElement attentionField = driver.findElement(By.id("attention"));
//	        attentionField.clear();
//
//	        // Fill other mandatory fields (example)
//	        driver.findElement(By.id("customerName")).sendKeys("Test Customer");
//
//	        // Save generator
//	        driver.findElement(By.xpath("//button[contains(text(),'Save')]")).click();
//
//	        // ---------- Step 4: Navigate to Generator Dashboard ----------
//	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
//	                By.xpath("//span[contains(text(),'Generator Dashboard')]")));
//	        dashboard.click();
//
//	        // Select created generator (adjust locator if needed)
//	        WebElement generatorRow = wait.until(ExpectedConditions.elementToBeClickable(
//	                By.xpath("//td[contains(text(),'Test Generator')]")));
//	        generatorRow.click();
//
//	        // ---------- Step 5: Navigate to Service Summary ----------
//	        WebElement serviceSummaryTab = wait.until(ExpectedConditions.elementToBeClickable(
//	                By.xpath("//button[contains(text(),'Service Summary')]")));
//	        serviceSummaryTab.click();
//
//	        // ---------- Step 6: Capture Attention Field ----------
//	        WebElement attentionValueElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
//	                By.xpath("//p[@title='Attention']")));
//
//	        String attentionValue = attentionValueElement.getText().trim();
//
//	        // ---------- Step 7: Validation ----------
//	        // Expected: empty OR not displayed
//	        Assert.assertTrue(
//	                attentionValue.isEmpty() || attentionValue.equals("-"),
//	                "Attention field is NOT blank. Actual value: " + attentionValue
//	        );

//	        System.out.println("TC_029 PASSED: Attention field is blank as expected");
//	        Thread.sleep(2000);
//	    }
//	    
//	    @Test(dependsOnMethods = "TC_029_Verify_Attention_Field_Blank")
//	    public void TC_030_Verify_Attention_Field_Match() throws InterruptedException {

//	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//
//	        // ---------- Step 1: Login ----------
//	        driver.get("https://dev.octopussaas.com/");
//
//	        driver.findElement(By.id("email")).sendKeys("your_email");
//	        driver.findElement(By.id("password")).sendKeys("your_password");
//	        driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
//
//	        // ---------- Step 2: Add Generator ----------
//	        WebElement addGeneratorBtn = wait.until(ExpectedConditions.elementToBeClickable(
//	                By.xpath("//button[contains(text(),'Add Generator')]")));
//	        addGeneratorBtn.click();
//
//	        // Dynamic test data
//	        String generatorName = "TestGen_" + System.currentTimeMillis();
//	        String attentionValue = "Test Attention";
//
//	        // Fill Generator Details
//	        driver.findElement(By.id("generatorName")).sendKeys(generatorName);
//	        driver.findElement(By.id("serviceAddress")).sendKeys("Test Address");
//	        driver.findElement(By.id("attention")).sendKeys(attentionValue);
//	        driver.findElement(By.id("customerName")).sendKeys("Test Customer");
//
//	        // Save generator
//	        driver.findElement(By.xpath("//button[contains(text(),'Save')]")).click();
//
//	        // ---------- Step 3: Navigate to Generator Dashboard ----------
//	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
//	                By.xpath("//span[contains(text(),'Generator Dashboard')]")));
//	        dashboard.click();
//
//	        // Select created generator
//	        WebElement generatorRow = wait.until(ExpectedConditions.elementToBeClickable(
//	                By.xpath("//td[contains(text(),'" + generatorName + "')]")));
//	        generatorRow.click();
//
//	        // ---------- Step 4: Capture Attention from Generator Info ----------
//	        String actualAttention = wait.until(ExpectedConditions.visibilityOfElementLocated(
//	                By.xpath("//p[@title='Attention']"))).getText().trim();
//
//	        // ---------- Step 5: Navigate to Service Summary ----------
//	        WebElement serviceSummaryTab = wait.until(ExpectedConditions.elementToBeClickable(
//	                By.xpath("//button[contains(text(),'Service Summary')]")));
//	        serviceSummaryTab.click();
//
//	        // ---------- Step 6: Capture Attention from Service Summary ----------
//	        String summaryAttention = wait.until(ExpectedConditions.visibilityOfElementLocated(
//	                By.xpath("//p[@title='Summary Attention']"))).getText().trim();
//
//	        // ---------- Step 7: Validation ----------
//	        Assert.assertEquals(summaryAttention, actualAttention,
//	                "Attention value mismatch between Generator Info and Service Summary");

//	        System.out.println("TC_030 PASSED: Attention field matches correctly");
//	        Thread.sleep(2000);
//	    }
//	    
//	    @Test(dependsOnMethods = "TC_030_Verify_Attention_Field_Match")
//	    public void TC_031_Verify_Service_Address_Blank() throws InterruptedException {

//	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//
//	        // ---------- Step 1: Login ----------
//	        driver.get("https://dev.octopussaas.com/");
//
//	        driver.findElement(By.id("email")).sendKeys("your_email");
//	        driver.findElement(By.id("password")).sendKeys("your_password");
//	        driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
//
//	        // ---------- Step 2: Add Generator ----------
//	        WebElement addGeneratorBtn = wait.until(ExpectedConditions.elementToBeClickable(
//	                By.xpath("//button[contains(text(),'Add Generator')]")));
//	        addGeneratorBtn.click();
//
//	        String generatorName = "TestGen_" + System.currentTimeMillis();
//
//	        // Fill only mandatory fields
//	        driver.findElement(By.id("generatorName")).sendKeys(generatorName);
//
//	        // ⚠️ Leave Service Address blank intentionally
//	        WebElement addressField = driver.findElement(By.id("serviceAddress"));
//	        addressField.clear();
//
//	        driver.findElement(By.id("customerName")).sendKeys("Test Customer");
//
//	        // Save generator
//	        driver.findElement(By.xpath("//button[contains(text(),'Save')]")).click();
//
//	        // ---------- Step 3: Navigate to Generator Dashboard ----------
//	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
//	                By.xpath("//span[contains(text(),'Generator Dashboard')]")));
//	        dashboard.click();
//
//	        // Select created generator
//	        WebElement generatorRow = wait.until(ExpectedConditions.elementToBeClickable(
//	                By.xpath("//td[contains(text(),'" + generatorName + "')]")));
//	        generatorRow.click();
//
//	        // ---------- Step 4: Navigate to Service Summary ----------
//	        WebElement serviceSummaryTab = wait.until(ExpectedConditions.elementToBeClickable(
//	                By.xpath("//button[contains(text(),'Service Summary')]")));
//	        serviceSummaryTab.click();
//
//	        // ---------- Step 5: Capture Service Address ----------
//	        WebElement addressElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
//	                By.xpath("//p[@title='Service Address']")));
//
//	        String serviceAddress = addressElement.getText().trim();
//
//	        // ---------- Step 6: Validation ----------
//	        Assert.assertTrue(
//	                serviceAddress.isEmpty() || serviceAddress.equals("-"),
//	                "Service Address is NOT blank. Actual value: " + serviceAddress
//	        );
//
//	        // ---------- Step 7: Handle N/A bug ----------
//	        if (serviceAddress.equalsIgnoreCase("N/A")) {
//	            Assert.fail("Service Address shows 'N/A' instead of being blank");
//	        }
//
//	        System.out.println("TC_031 PASSED: Service Address is blank as expected");
//	        Thread.sleep(2000);
//	        driver.quit();
//	    }
}

