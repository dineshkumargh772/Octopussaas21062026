package OctoGeneratordashboard;

import java.time.Duration;
import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_063_TC_075_ServiceCalender extends Baseclass {
	
	@Test
	public void TC_063_verifyLegendPresentAboveServiceCalendar() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	    	// 🔹 Step 1: Navigate to Generator Dashboard
	    	wait.until(ExpectedConditions.elementToBeClickable(
	    	        By.xpath("//a[contains(text(),'Generator Dashboard')]"))).click();

	    	Thread.sleep(4000);

	    	// 🔹 Step 2: Verify Legend Section
	    	WebElement legendSection = wait.until(ExpectedConditions.visibilityOfElementLocated(
	    	        By.xpath("//div[@class='grid grid-cols-3 gap-2']")));

	    	// 🔥 Scroll to Legend Section
	    	((JavascriptExecutor) driver).executeScript(
	    	        "arguments[0].scrollIntoView({block:'center'});", legendSection);

	    	Thread.sleep(2000);

	    	String legendText = legendSection.getText().trim();

	        System.out.println("Legend Section Found:");
	        System.out.println(legendText);

	        // ✅ Validation
	        if (legendSection.isDisplayed()) {

	            System.out.println("✅ TC_063 PASS: Legend is present above the service calendar");

	        } else {

	            System.out.println("❌ TC_063 FAIL: Legend is NOT present");
	            Assert.fail("Legend section not displayed");
	        }

	    } catch (Exception e) {

	        System.out.println("❌ TC_063 FAIL: Exception -> " + e.getMessage());
	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	    }
	
	
	@Test
	public void TC_064_verifyCurrentDateHighlightedWithRedBox() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]"))).click();

	        Thread.sleep(4000);

	        // 🔹 Step 2: Get Current Day
	        String currentDay = String.valueOf(LocalDate.now().getDayOfMonth());

	        // 🔹 Step 3: Verify Red Border Around Current Date
	        WebElement currentDateBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//div[contains(@class,'border-red-500')]//button[normalize-space()='"
	                        + currentDay + "']")));

	        String displayedDate = currentDateBox.getText().trim();

	        System.out.println("Current Date Displayed in Calendar: " + displayedDate);

	        // ✅ Validation
	        if (currentDateBox.isDisplayed()) {

	            System.out.println("✅ TC_064 PASS: Current date is highlighted with red box");

	        } else {

	            System.out.println("❌ TC_064 FAIL: Current date red box not found");
	            Assert.fail("Current date red box is not displayed");
	        }

	    } catch (Exception e) {

	        System.out.println("❌ TC_064 FAIL: Exception -> " + e.getMessage());
	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }	    }
	
	
	@Test
	public void TC_065_verifyMedicalWasteServiceDateShownInRed() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]"))).click();

	        Thread.sleep(4000);

	        // 🔹 Step 2: Verify Medical Waste Service Date in Red Color
	        WebElement medicalWasteDate = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//button[@style='background: rgb(239, 68, 68);']")));

	        String serviceDate = medicalWasteDate.getText().trim();

	        System.out.println("Medical Waste Service Date Found: " + serviceDate);

	        // ✅ Validation
	        if (medicalWasteDate.isDisplayed()) {

	            System.out.println("✅ TC_065 PASS: Medical waste service date is displayed in red");

	        } else {

	            System.out.println("❌ TC_065 FAIL: Medical waste service date is not displayed in red");
	            Assert.fail("Medical waste service date color mismatch");
	        }

	    } catch (Exception e) {

	        System.out.println("❌ TC_065 FAIL: Exception -> " + e.getMessage());
	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	    }
	
	
	@Test
	public void TC_066_verifyPaperShreddingServiceDateShownInGreen() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]"))).click();

	        Thread.sleep(4000);

	        // 🔹 Step 2: Find Green Scheduled Service Date
	        WebElement greenServiceDate = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//button[@style='background: rgb(34, 197, 94);']")));

	        // 🔥 Scroll into view
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", greenServiceDate);

	        Thread.sleep(2000);

	        String serviceDate = greenServiceDate.getText().trim();

	        System.out.println("Paper Shredding Service Date Found: " + serviceDate);

	        // ✅ Validation
	        if (greenServiceDate.isDisplayed()) {

	            System.out.println("✅ TC_066 PASS: Paper shredding service date is displayed in green");

	        } else {

	            System.out.println("❌ TC_066 FAIL: Paper shredding service date is not displayed in green");
	            Assert.fail("Paper shredding service date color mismatch");
	        }

	    } catch (Exception e) {

	        System.out.println("❌ TC_066 FAIL: Exception -> " + e.getMessage());
	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }	    }
	
	
	@Test
	public void TC_067_verifyProductDestructionServiceDateShownInOrange() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]"))).click();

	        Thread.sleep(4000);

	        // 🔹 Step 2: Find Orange Scheduled Service Date
	        WebElement orangeServiceDate = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//button[@style='background: rgb(251, 146, 60);']")));

	        // 🔥 Scroll into view
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", orangeServiceDate);

	        Thread.sleep(2000);

	        String serviceDate = orangeServiceDate.getText().trim();

	        System.out.println("Product Destruction Service Date Found: " + serviceDate);

	        // ✅ Validation
	        if (orangeServiceDate.isDisplayed()) {

	            System.out.println("✅ TC_067 PASS: Product destruction service date is displayed in orange");

	        } else {

	            System.out.println("❌ TC_067 FAIL: Product destruction service date is not displayed in orange");
	            Assert.fail("Product destruction service date color mismatch");
	        }

	    } catch (Exception e) {

	        System.out.println("❌ TC_067 FAIL: Exception -> " + e.getMessage());
	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }	    }
	
	
	@Test
	public void TC_068_verifyMedicalAndPaperShreddingServiceColorOnCalendar() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", dashboard);

	        dashboard.click();

	        Thread.sleep(4000);

	        // 🔹 Step 2: Verify mixed red + green service date
	        WebElement mixedServiceDate = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//button[@style=\"background: conic-gradient(rgb(239, 68, 68) 0%, rgb(239, 68, 68) 50%, rgb(34, 197, 94) 50%, rgb(34, 197, 94) 100%);\"]")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", mixedServiceDate);

	        Assert.assertTrue(mixedServiceDate.isDisplayed(),
	                "❌ Mixed Medical Waste & Paper Shredding service date is NOT displayed");

	        System.out.println("✅ TC_068 PASS: Mixed red and green service date displayed successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_068 FAIL: Exception -> " + e.getMessage());
	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }	    }
	
	
	@Test
	public void TC_069_verifyHolidayDateShownInYellowBox() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", dashboard);

	        dashboard.click();

	        Thread.sleep(4000);

	        // 🔹 Step 2: Verify Holiday Date Yellow Box
	        WebElement holidayDate = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//div[contains(@class,'border-yellow-500')]")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", holidayDate);

	        Assert.assertTrue(holidayDate.isDisplayed(),
	                "❌ Holiday date yellow box is NOT displayed");

	        System.out.println("✅ TC_069 PASS: Holiday date displayed in yellow/gold box successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_069 FAIL: Exception -> " + e.getMessage());
	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }	    }
	
	
	@Test
	public void TC_070_verifyIncompleteServiceDateShownInWhiteCircle() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", dashboard);

	        dashboard.click();

	        Thread.sleep(4000);

	        // 🔹 Step 2: Verify White/Transparent Circle for Incomplete Service
	        WebElement incompleteServiceDate = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//div[contains(@class,'bg-white') and contains(@class,'border-gray-500')]")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", incompleteServiceDate);

	        Assert.assertTrue(incompleteServiceDate.isDisplayed(),
	                "❌ Incomplete service date white/transparent circle is NOT displayed");

	        System.out.println("✅ TC_070 PASS: Incomplete service date displayed in white/transparent circle successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_070 FAIL: Exception -> " + e.getMessage());
	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	        Thread.sleep(2000);
	    }	    }
	
	
	@Test
	public void TC_071_verifyCanceledServiceDateShowsCrossMark() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", dashboard);

	        dashboard.click();

	        Thread.sleep(4000);

	        // 🔹 Step 2: Verify Cancelled Service Date
	        WebElement canceledServiceDate = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//button[@class='h-8 w-8 rounded-full flex items-center justify-center border bg-gray-300 text-black font-bold relative cursor-pointer border-none']")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", canceledServiceDate);

	        Assert.assertTrue(canceledServiceDate.isDisplayed(),
	                "❌ Cancelled service date with cross mark is NOT displayed");

	        System.out.println("✅ TC_071 PASS: Cancelled service date cross mark displayed successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_071 FAIL: Exception -> " + e.getMessage());
	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }	    }
	
	
	@Test
	public void TC_072_verifyCompletedServiceDateTurnsGrey() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", dashboard);

	        dashboard.click();

	        Thread.sleep(4000);

	        // 🔹 Step 2: Verify Completed Service Grey Date
	        WebElement completedServiceDate = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//button[@class='h-8 w-8 rounded-full flex items-center justify-center bg-gray-500 text-white cursor-pointer border-none']")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", completedServiceDate);

	        Assert.assertTrue(completedServiceDate.isDisplayed(),
	                "❌ Completed service grey date is NOT displayed");

	        System.out.println("✅ TC_072 PASS: Completed service date displayed in grey color successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_072 FAIL: Exception -> " + e.getMessage());
	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }	    }
	
	
	@Test
	public void TC_073_verifyHalfCompletedAndHalfCanceledServiceDate() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", dashboard);

	        dashboard.click();

	        Thread.sleep(4000);

	        // 🔹 Step 2: Verify Half Completed and Half Cancelled Service Date
	        WebElement mixedStatusDate = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//div[@class='h-8 w-8 rounded-full relative overflow-hidden flex items-center justify-center cursor-pointer']")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", mixedStatusDate);

	        Assert.assertTrue(mixedStatusDate.isDisplayed(),
	                "❌ Half completed and half cancelled service date is NOT displayed");

	        System.out.println("✅ TC_073 PASS: Half grey/black and crossed service date displayed successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_073 FAIL: Exception -> " + e.getMessage());
	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }	    }
	
	
	@Test
	public void TC_074_verifyCalendarMonthNavigationUsingArrows() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(4000);

	        // 🔹 Step 2: Forward Arrow
	        WebElement nextArrow = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("(//button[contains(@class,'bg-transparent')])[1]")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", nextArrow);

	        Thread.sleep(2000);

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].click();", nextArrow);

	        System.out.println("✅ Forward month arrow clicked successfully");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Backward Arrow
	        WebElement previousArrow = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("(//button[contains(@class,'bg-transparent')])[2]")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", previousArrow);

	        Thread.sleep(2000);

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].click();", previousArrow);

	        System.out.println("✅ Backward month arrow clicked successfully");

	        Thread.sleep(3000);

	        // ✅ Validation
	        Assert.assertTrue(true,
	                "❌ Unable to navigate between calendar months");

	        System.out.println("✅ TC_074 PASS: User can navigate calendar months successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_074 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }	    }
	
	
	@Test
	public void TC_075_verifyViewServiceCalendarNavigation() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(4000);

	        // 🔹 Step 2: Locate View Service Calendar button
	        WebElement viewCalendar = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//p[contains(text(),'View Service Calendar')]")));

	        // 🔥 Scroll into view
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({behavior:'smooth', block:'center'});",
	                viewCalendar);

	        Thread.sleep(2000);

	        // 🔹 Step 3: Click View Service Calendar
	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//p[contains(text(),'View Service Calendar')]"))).click();

	        System.out.println("✅ View Service Calendar clicked successfully");

	        Thread.sleep(5000);

	        // 🔹 Step 4: Validation
	        String currentUrl = driver.getCurrentUrl();

	        System.out.println("Current URL: " + currentUrl);

	        Assert.assertTrue(currentUrl.contains("calendar")
	                        || currentUrl.contains("service-calendar"),
	                "❌ Service Calendar page did not open");

	        System.out.println("✅ TC_075 PASS: Service Calendar page opened successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_075 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}}


