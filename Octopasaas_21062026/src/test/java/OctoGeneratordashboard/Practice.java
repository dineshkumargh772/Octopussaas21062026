package OctoGeneratordashboard;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(ListnerUtility.ListnerUilityImp.class)


public class Practice extends Baseclass{

	private String selectedFrequency;
	private String selectedServiceType;
	private String[] selectedServiceTypes;
	private String selectedRoute;
	private String expectedNote;
	private @Nullable Object closeButton;

//	@Test
//	public void TC_003_SearchAndSelectGenerator() throws InterruptedException, AWTException {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//
//		// -------- Step 1: Click Generator Management --------
//		WebElement generatorManagement = wait.until(
//				ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),'Generator Management')]")));
//		((JavascriptExecutor) driver).executeScript("arguments[0].click();", generatorManagement);
//		System.out.println("✅ Generator Management clicked");
//		Thread.sleep(2000);
//
//		// -------- Step 2: Type in Search Box --------
//		WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
//				By.xpath("//input[@placeholder='Search by Name, Phone Number, Email, or Address']")));
//		searchInput.clear();
//		searchInput.sendKeys("G-12121");
////		searchInput.sendKeys("G-708708");
//		Thread.sleep(3000); // Wait for orange highlight to appear
//
//		// -------- Step 3: Click Orange Highlighted Result --------
//		WebElement orangeResult = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
//				"//mark[contains(@class,'bg-orange-300')]" + "/ancestor::a[contains(@href,'generator-dashboard')]")));
//		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", orangeResult);
//		orangeResult.click();
//		System.out.println("✅ Generator G-12121 selected");
//
//		// -------- Step 4: Verify Dashboard Opened --------
//		wait.until(ExpectedConditions.urlContains("generator-dashboard"));
//		System.out.println("✅ Generator Dashboard opened: " + driver.getCurrentUrl());
//
//		Thread.sleep(5000);
		
//		 // ================= GET ALL TABS =================
//		driver.switchTo().newWindow(WindowType.TAB);
//		ArrayList<String> tabs =
//		        new ArrayList<>(driver.getWindowHandles());
//
//		 // ================= SWITCH TO SECOND TAB =================
//
//		driver.switchTo().window(tabs.get(1));
//
//		System.out.println("✅ Switched to second tab");
//		WebDriverWait wait1 =
//		        new WebDriverWait(driver, Duration.ofSeconds(30));
//
//		// ================= OPEN FIELD APP =================
//
//		driver.get("https://dev-fieldapp.octopussaas.com/dashboard");
//
//		// ================= ENTER EMAIL =================
//
//		wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Email']"))).sendKeys("smith@test.com");
//
//		// ================= ENTER PASSWORD =================
//
//		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("12345678");
//
//		// ================= CLICK LOGIN BUTTON =================
//
//		driver.findElement(By.xpath("//button[@type='submit']")).click();
//
//		System.out.println("✅ Login successful");
//		Thread.sleep(5000);
//		
//		Robot robot = new Robot();
//
//		robot.keyPress(KeyEvent.VK_TAB);
//		robot.keyRelease(KeyEvent.VK_TAB);
//
//		Thread.sleep(1000);
//
//		robot.keyPress(KeyEvent.VK_ENTER);
//		robot.keyRelease(KeyEvent.VK_ENTER);
	
	
@Test
public void TC_001_verifyUserCanAccessRoutesPage() throws InterruptedException {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        // 🔹 Step 1: Click Assets Menu
        WebElement assetsMenu = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//h6[normalize-space()='Assets']/ancestor::button")));

        assetsMenu.click();

        System.out.println("✅ Assets menu clicked successfully");

        // 🔹 Step 2: Click Routes Option
        WebElement routesOption = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//h6[normalize-space()='Routes']")));

        routesOption.click();

        System.out.println("✅ Routes option clicked successfully");
        Thread.sleep(2000);

        // 🔹 Step 3: Wait for Navigation to Routes Page
        wait.until(driver ->
                driver.getCurrentUrl().contains("/admin/assets/routes"));

        String currentUrl = driver.getCurrentUrl();

        System.out.println("Current URL: " + currentUrl);

        // 🔹 Validation
        Assert.assertTrue(
                currentUrl.contains("/admin/assets/routes"),
                "❌ Expected to navigate to Routes page, but URL did not match");

        System.out.println("✅ Successfully navigated to Routes page");
        System.out.println("✅ TC_001 PASS: User can access Routes page");

    } catch (Exception e) {

        System.out.println("❌ TC_001 FAIL: Exception -> " + e.getMessage());

        e.printStackTrace();

        Assert.fail("Test failed due to exception: " + e.getMessage());
        Thread.sleep(20000);
    }
}

@Test
public void TC_002_verifyExistingRoutesAppearOrEmptyStateIsShown()
        throws InterruptedException {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        // 🔹 Step 1: Verify Routes List Page is Displayed
        WebElement routesHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[normalize-space()='Routes List']")));

        System.out.println("✅ Routes List page displayed successfully");

        // 🔹 Step 2: Define Locators
        By routeRowsLocator = By.xpath(
                "//a[contains(@href, '/admin/assets/routes/') and contains(@href, '/edit')]");

        By noRouteTextLocator = By.xpath(
                "//p[normalize-space()='No Route found.']");

        // 🔹 Step 3: Wait Until Routes or Empty State Appears
        wait.until(driver -> {

            int routesCount = driver.findElements(routeRowsLocator).size();

            boolean isNoRouteDisplayed = false;

            try {
                isNoRouteDisplayed = driver.findElement(noRouteTextLocator).isDisplayed();
            } catch (Exception e) {
                isNoRouteDisplayed = false;
            }

            return routesCount > 0 || isNoRouteDisplayed;
        });

        // 🔹 Step 4: Validate Routes List or Empty State
        List<WebElement> routeRows = driver.findElements(routeRowsLocator);

        if (routeRows.size() > 0) {

            Assert.assertTrue(routeRows.size() > 0,
                    "❌ Routes are not displayed");

            System.out.println("✅ Existing routes are displayed");
            System.out.println("Total Routes Found: " + routeRows.size());

        } else {

            WebElement noRouteText = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            noRouteTextLocator));

            Assert.assertTrue(noRouteText.isDisplayed(),
                    "❌ Empty state message is not displayed");

            System.out.println("✅ No Route found message displayed");
        }

        System.out.println("✅ TC_002 PASS: Routes list or empty state validated successfully");

    } catch (Exception e) {

        System.out.println("❌ TC_002 FAIL: Exception -> " + e.getMessage());

        e.printStackTrace();

        Assert.fail("Test failed due to exception: " + e.getMessage());
        Thread.sleep(2000);
    }
}

@Test
public void TC_003_verifyNewRouteCanBeAdded() throws InterruptedException {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        // 🔹 Step 1: Click Add New Route Button
        WebElement addNewRouteBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[.//span[normalize-space()='Add New Route']]")));

        addNewRouteBtn.click();

        System.out.println("✅ Add New Route button clicked successfully");

        // 🔹 Step 2: Wait for Add Route Page Navigation
        wait.until(driver ->
                driver.getCurrentUrl().contains("/admin/assets/routes/add"));

        String currentUrl = driver.getCurrentUrl();

        System.out.println("Current URL: " + currentUrl);

        // 🔹 Step 3: Validate Navigation
        Assert.assertTrue(
                currentUrl.contains("/admin/assets/routes/add"),
                "❌ Add New Route page did not load");

        System.out.println("✅ Successfully navigated to Add New Route page");

        System.out.println("✅ TC_003 PASS: User can access Add New Route page");

    } catch (Exception e) {

        System.out.println("❌ TC_003 FAIL: Exception -> " + e.getMessage());

        e.printStackTrace();

        Assert.fail("Test failed due to exception: " + e.getMessage());
        Thread.sleep(2000);
    }
}

//@Test
//public void TC_004_verifyRouteDetailsTooltipAppearsWhenClicked()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Click Route Information Button
//        WebElement routeInfoBtn = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//button[@aria-label='Information']")));
//
//        wait.until(ExpectedConditions.elementToBeClickable(routeInfoBtn));
//
//        routeInfoBtn.click();
//
//        System.out.println("✅ Route Information button clicked successfully");
//
//        // 🔹 Step 2: Verify Tooltip is Displayed
//        WebElement tooltipHeader = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//h2[normalize-space()='OCTO Info: Routes']")));
//
//        Assert.assertTrue(
//                tooltipHeader.isDisplayed(),
//                "❌ Route Details tooltip is not displayed");
//
//        System.out.println("✅ Route Details tooltip displayed successfully");
//
//        // 🔹 Step 3: Close Tooltip
//        WebElement closeTooltipBtn = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//button[@aria-label='Close tooltip']")));
//
//        closeTooltipBtn.click();
//
//        System.out.println("✅ Tooltip closed successfully");
//
//        System.out.println("✅ TC_004 PASS: Route Details tooltip appeared and closed successfully");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_004 FAIL: Exception -> " + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail("Test failed due to exception: " + e.getMessage());
//    }
//}
//
//@Test
//public void TC_005_verifyMapAppearsCorrectly()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Verify Map Canvas is Displayed
//        WebElement mapCanvas = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//canvas[contains(@class,'maplibregl-canvas')]")));
//
//        Assert.assertTrue(
//                mapCanvas.isDisplayed(),
//                "❌ Map canvas is not displayed");
//
//        System.out.println("✅ Map canvas displayed successfully");
//
//        // 🔹 Step 2: Get Map Dimensions
//        Dimension mapSize = mapCanvas.getSize();
//
//        int width = mapSize.getWidth();
//        int height = mapSize.getHeight();
//
//        System.out.println("Map Width : " + width);
//        System.out.println("Map Height: " + height);
//
//        // 🔹 Step 3: Validate Map Dimensions
//        Assert.assertTrue(
//                width > 0,
//                "❌ Map width is not greater than 0");
//
//        Assert.assertTrue(
//                height > 0,
//                "❌ Map height is not greater than 0");
//
//        System.out.println("✅ Map dimensions validated successfully");
//
//        System.out.println("✅ TC_005 PASS: Map appears correctly");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_005 FAIL: Exception -> " + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail("Test failed due to exception: " + e.getMessage());
//    }
//}
//
//@Test
//public void TC_006_verifyUserCanZoomInOutMapWithoutLag()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Verify Map Canvas is Displayed
//        WebElement mapCanvas = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//canvas[contains(@class,'maplibregl-canvas')]")));
//
//        Assert.assertTrue(mapCanvas.isDisplayed(),
//                "❌ Map canvas is not displayed");
//
//        System.out.println("✅ Map canvas displayed successfully");
//
//        // 🔹 Step 2: Locate Zoom In and Zoom Out Buttons
//        WebElement zoomInBtn = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//div[contains(@class,'bottom-5') and contains(@class,'right-5')]//button[1]")));
//
//        WebElement zoomOutBtn = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//div[contains(@class,'bottom-5') and contains(@class,'right-5')]//button[2]")));
//
//        System.out.println("✅ Zoom controls located successfully");
//
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//
//        // 🔹 Step 3: Measure Zoom In Response Time
//        long zoomInStart = System.currentTimeMillis();
//
//        js.executeScript("arguments[0].click();", zoomInBtn);
//
//        Thread.sleep(500);
//
//        long zoomInDuration = System.currentTimeMillis() - zoomInStart;
//
//        System.out.println("Zoom In Duration: " + zoomInDuration + " ms");
//
//        // 🔹 Step 4: Measure Zoom Out Response Time
//        long zoomOutStart = System.currentTimeMillis();
//
//        js.executeScript("arguments[0].click();", zoomOutBtn);
//
//        Thread.sleep(500);
//
//        long zoomOutDuration = System.currentTimeMillis() - zoomOutStart;
//
//        System.out.println("Zoom Out Duration: " + zoomOutDuration + " ms");
//
//        // 🔹 Step 5: Validate Performance
//        Assert.assertTrue(
//                zoomInDuration < 3000,
//                "❌ Zoom In operation took more than 3 seconds");
//
//        Assert.assertTrue(
//                zoomOutDuration < 3000,
//                "❌ Zoom Out operation took more than 3 seconds");
//
//        // 🔹 Step 6: Verify Map is Still Visible
//        Assert.assertTrue(
//                mapCanvas.isDisplayed(),
//                "❌ Map canvas disappeared after zoom operations");
//
//        System.out.println("✅ Map remains visible after zoom operations");
//
//        System.out.println("✅ TC_006 PASS: User can zoom in/out the map without lag");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_006 FAIL: Exception -> " + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail("Test failed due to exception: " + e.getMessage());
//    }
//}
//
//@Test
//public void TC_007_verifyRouteNameFieldAcceptsInput()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Locate Route Name Input Field
//        WebElement routeNameInput = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//input[@type='text' and contains(@class,'rounded-full')]")));
//
//        wait.until(ExpectedConditions.elementToBeClickable(routeNameInput));
//
//        System.out.println("✅ Route Name field is displayed and enabled");
//
//        // 🔹 Step 2: Clear Existing Value
//        routeNameInput.clear();
//
//        Thread.sleep(1000);
//
//        // 🔹 Step 3: Enter Route Name
//        String routeName = "Test Route Automation";
//
//        routeNameInput.sendKeys(routeName);
//
//        System.out.println("Entered Route Name: " + routeName);
//
//        // 🔹 Step 4: Verify Entered Value
//        String enteredValue = routeNameInput.getAttribute("value");
//
//        Assert.assertEquals(
//                enteredValue,
//                routeName,
//                "❌ Route Name field did not accept the entered value");
//
//        System.out.println("✅ Route Name accepted input successfully");
//
//        System.out.println("✅ TC_007 PASS: Route Name field accepts input");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_007 FAIL: Exception -> " + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail("Test failed due to exception: " + e.getMessage());
//    }
//}
//
//@Test
//public void TC_008_verifyRouteNameFieldAcceptsNumbers()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Locate Route Name Input Field
//        WebElement routeNameInput = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//input[@type='text' and contains(@class,'rounded-full')]")));
//
//        wait.until(ExpectedConditions.elementToBeClickable(routeNameInput));
//
//        System.out.println("✅ Route Name field is displayed and enabled");
//
//     // Select all existing text
//        routeNameInput.sendKeys(Keys.CONTROL + "a");
//        routeNameInput.sendKeys(Keys.DELETE);
//
//        Thread.sleep(1000);
//
//        // 🔹 Step 3: Enter Numeric Route Name
//        String numericRouteName = "123456";
//
//        routeNameInput.sendKeys(numericRouteName);
//
//        System.out.println("Entered Numeric Route Name: " + numericRouteName);
//
//        // 🔹 Step 4: Verify Entered Value
//        String enteredValue = routeNameInput.getAttribute("value");
//
//        Assert.assertEquals(
//                enteredValue,
//                numericRouteName,
//                "❌ Route Name field did not accept numeric input");
//
//        System.out.println("✅ Route Name field accepted numeric input successfully");
//
//        System.out.println("✅ TC_008 PASS: Route Name field accepts numbers");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_008 FAIL: Exception -> " + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail("Test failed due to exception: " + e.getMessage());
//    }
//}
//
//@Test
//public void TC_009_verifyRouteNameFieldAcceptsSpecialCharacters()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Locate Route Name Input Field
//        WebElement routeNameInput = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//input[@type='text' and contains(@class,'rounded-full')]")));
//
//        wait.until(ExpectedConditions.elementToBeClickable(routeNameInput));
//
//        System.out.println("✅ Route Name field is displayed and enabled");
//
//        // 🔹 Step 2: Clear Existing Value
//        routeNameInput.click();
//        routeNameInput.sendKeys(Keys.CONTROL + "a");
//        routeNameInput.sendKeys(Keys.DELETE);
//
//        Thread.sleep(1000);
//
//        // 🔹 Step 3: Enter Special Characters
//        String specialCharRouteName = "!@#$%^&*()_+-=[]{}|;:\",.<>?/";
//
//        routeNameInput.sendKeys(specialCharRouteName);
//
//        System.out.println("Entered Route Name: " + specialCharRouteName);
//
//        // 🔹 Step 4: Verify Entered Value
//        String enteredValue = routeNameInput.getAttribute("value");
//
//        Assert.assertEquals(
//                enteredValue,
//                specialCharRouteName,
//                "❌ Route Name field did not accept special characters");
//
//        System.out.println("✅ Route Name field accepted special characters successfully");
//
//        System.out.println("✅ TC_009 PASS: Route Name field accepts special characters");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_009 FAIL: Exception -> " + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail("Test failed due to exception: " + e.getMessage());
//    }
//}
//
//@Test
//public void TC_010_verifyRouteNameFieldAcceptsLongerInput()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Locate Route Name Input Field
//        WebElement routeNameInput = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//input[@type='text' and contains(@class,'rounded-full')]")));
//
//        wait.until(ExpectedConditions.elementToBeClickable(routeNameInput));
//
//        System.out.println("✅ Route Name field is displayed and enabled");
//
//        // 🔹 Step 2: Clear Existing Value
//        routeNameInput.click();
//        routeNameInput.sendKeys(Keys.CONTROL + "a");
//        routeNameInput.sendKeys(Keys.DELETE);
//
//        Thread.sleep(1000);
//
//        // 🔹 Step 3: Enter Long Route Name
//        String longRouteName = "Test Route Name With More Than Thirty Characters";
//
//        routeNameInput.sendKeys(longRouteName);
//
//        String enteredValue = routeNameInput.getAttribute("value");
//
//        System.out.println("Entered Route Name: " + enteredValue);
//
//        // 🔹 Step 4: Validate Long Input Accepted
//        Assert.assertEquals(
//                enteredValue,
//                longRouteName,
//                "❌ Route Name field did not accept long input");
//
//        Assert.assertTrue(
//                enteredValue.length() > 30,
//                "❌ Route Name length is not greater than 30 characters");
//
//        System.out.println("✅ Long Route Name accepted successfully");
//
//        // 🔹 Step 5: Clear Field Again
//        routeNameInput.sendKeys(Keys.CONTROL + "a");
//        routeNameInput.sendKeys(Keys.DELETE);
//
//        Thread.sleep(1000);
//
//     // 🔹 Step 6: Generate Random Route Name
//        String routeName = "Route-" + UUID.randomUUID().toString().substring(0, 6);
//
//        routeNameInput.sendKeys(routeName);
//
//        System.out.println("Generated Route Name: " + routeName);
//
//        // 🔹 Step 7: Verify Stored Value
//        String storedRouteName = routeNameInput.getAttribute("value");
//
//        System.out.println("Stored Route Name: " + storedRouteName);
//
//        Assert.assertEquals(
//                storedRouteName,
//                routeName,
//                "❌ Generated Route Name was not stored correctly");
//
//        System.out.println("✅ Random Route Name stored successfully");
//
//        System.out.println("✅ TC_010 PASS: Route Name field accepts longer input");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_010 FAIL: Exception -> " + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail("Test failed due to exception: " + e.getMessage());
//    }
//}
//
//@Test
//public void TC_011_verifyUserCannotEnterInputInDefaultStartLocationField()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Locate Default Start Location Dropdown
//        WebElement defaultStartLocation = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//button[@aria-haspopup='listbox']")));
//
//        wait.until(ExpectedConditions.elementToBeClickable(defaultStartLocation));
//
//        System.out.println("✅ Default Start Location field is displayed");
//
//        // 🔹 Step 2: Click the Dropdown
//        defaultStartLocation.click();
//
//        System.out.println("✅ Default Start Location field clicked");
//
//        // 🔹 Step 3: Attempt to Enter Text
//        Actions actions = new Actions(driver);
//        actions.sendKeys("Test Location").perform();
//
//        Thread.sleep(2000);
//
//        // 🔹 Step 4: Get Displayed Text
//        String selectedText = defaultStartLocation.getText();
//
//        System.out.println("Current Text: " + selectedText);
//
//        // 🔹 Step 5: Verify Text Was Not Entered
//        Assert.assertFalse(
//                selectedText.contains("Test Location"),
//                "❌ User was able to enter text in Default Start Location field");
//
//        System.out.println("✅ User cannot directly enter text in Default Start Location field");
//
//        System.out.println("✅ TC_011 PASS: Default Start Location field does not allow manual input");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_011 FAIL: Exception -> " + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail("Test failed due to exception: " + e.getMessage());
//        Thread.sleep(3000);
//    }
//}
//
//@Test
//public void TC_012_verifyDropdownHasMainLocationOption()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Locate Default Start Location Dropdown
//        WebElement defaultStartLocation = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//button[@aria-haspopup='listbox']")));
//
//        // 🔹 Step 2: Scroll to Dropdown
//        ((JavascriptExecutor) driver).executeScript(
//                "arguments[0].scrollIntoView({block:'center'});",
//                defaultStartLocation);
//
//        Thread.sleep(2000);
//
//        System.out.println("✅ Default Start Location dropdown is displayed");
//
//        // 🔹 Step 3: Find Main Location Text
//        List<WebElement> mainLocationElements = driver.findElements(
//                By.xpath("//*[contains(normalize-space(),'Main Location')]"));
//
//        System.out.println("Main Location Elements Found: "
//                + mainLocationElements.size());
//
//        // 🔹 Validation
//        Assert.assertTrue(
//                mainLocationElements.size() > 0,
//                "❌ Main Location option is not present");
//
//        boolean found = false;
//
//        for (WebElement element : mainLocationElements) {
//
//            String text = element.getText().trim();
//
//            if (text.equalsIgnoreCase("Main Location")) {
//
//                found = true;
//
//                System.out.println("✅ Main Location Found");
//                System.out.println("Text: " + text);
//
//                break;
//            }
//        }
//
//        Assert.assertTrue(
//                found,
//                "❌ Main Location text was not found");
//
//        System.out.println(
//                "✅ TC_012 PASS: Main Location option is present");
//
//    } catch (Exception e) {
//
//        System.out.println(
//                "❌ TC_012 FAIL: Exception -> " + e.getMessage());
//
//        // Debug - Print all visible text containing 'Location'
//        try {
//
//            List<WebElement> elements = driver.findElements(
//                    By.xpath("//*[contains(text(),'Location')]"));
//
//            System.out.println("===== LOCATION ELEMENTS =====");
//
//            for (WebElement element : elements) {
//
//                String text = element.getText().trim();
//
//                if (!text.isEmpty()) {
//                    System.out.println(text);
//                }
//            }
//
//            System.out.println("=============================");
//
//        } catch (Exception ex) {
//
//            System.out.println("Unable to print location elements");
//        }
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: " + e.getMessage());
//    }
//}
//@Test
//public void TC_013_verifySatelliteLocationsAreVisible()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Open Dropdown
//        WebElement defaultStartLocation = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//button[@aria-haspopup='listbox']")));
//
//        ((JavascriptExecutor) driver).executeScript(
//                "arguments[0].scrollIntoView({block:'center'});",
//                defaultStartLocation);
//
//        ((JavascriptExecutor) driver).executeScript(
//                "arguments[0].click();",
//                defaultStartLocation);
//
//        Thread.sleep(3000);
//
//        // 🔹 Step 2: Locate Satellite Locations Header
//        WebElement satelliteHeader = wait.until(
//                ExpectedConditions.presenceOfElementLocated(
//                        By.xpath("//div[contains(normalize-space(),'Satellite Locations')]")));
//
//        Assert.assertTrue(
//                satelliteHeader.isDisplayed(),
//                "❌ Satellite Locations header is not displayed");
//
//        System.out.println("✅ Satellite Locations header is displayed");
//        System.out.println("Text Found: " + satelliteHeader.getText());
//
//        System.out.println("✅ TC_013 PASS");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_013 FAIL: " + e.getMessage());
//
//        // Debug
//        List<WebElement> allTexts = driver.findElements(
//                By.xpath("//*[contains(text(),'Location')]"));
//
//        System.out.println("===== LOCATION TEXTS =====");
//
//        for (WebElement el : allTexts) {
//            System.out.println(el.getText());
//        }
//
//        System.out.println("==========================");
//
//        Assert.fail("Test failed due to exception: " + e.getMessage());
//    }
//}
//
//@Test
//public void TC_014_verifySatelliteLocationCanBeSelected()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Open Default Start Location Dropdown
//        WebElement defaultStartLocation = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//button[@aria-haspopup='listbox']")));
//
//        defaultStartLocation.click();
//
//        System.out.println("✅ Default Start Location dropdown opened");
//
//        // 🔹 Step 2: Wait for Dropdown List
//        wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//ul[@role='listbox']")));
//
//        // 🔹 Step 3: Verify Satellite Locations Header
//        WebElement satelliteHeader = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//div[normalize-space()='Satellite Locations']")));
//
//        Assert.assertTrue(
//                satelliteHeader.isDisplayed(),
//                "❌ Satellite Locations header is not displayed");
//
//        System.out.println("✅ Satellite Locations header displayed");
//
//        // 🔹 Step 4: Find First Selectable Satellite Location
//        List<WebElement> options = driver.findElements(
//                By.xpath("//ul[@role='listbox']//li[@role='option']"));
//
//        WebElement firstSatelliteOption = null;
//
//        for (WebElement option : options) {
//
//            String optionText = option.getText().trim();
//
//            if (!optionText.isEmpty()
//                    && !optionText.equalsIgnoreCase("Main Location")
//                    && !optionText.equalsIgnoreCase("Satellite Locations")
//                    && !optionText.equalsIgnoreCase("Disposal Facilities")) {
//
//                firstSatelliteOption = option;
//                break;
//            }
//        }
//
//        Assert.assertNotNull(
//                firstSatelliteOption,
//                "❌ No satellite location option found");
//
//        String satelliteLocationText =
//                firstSatelliteOption.getText().trim();
//
//        System.out.println("Satellite Location Selected: "
//                + satelliteLocationText);
//
//        firstSatelliteOption.click();
//
//        // 🔹 Step 5: Click Yes Button if Confirmation Popup Appears
//        try {
//
//            WebElement yesButton = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//button[normalize-space()='Yes']")));
//
//            yesButton.click();
//
//            System.out.println("✅ Confirmation accepted");
//
//        } catch (Exception ex) {
//
//            System.out.println("ℹ️ No confirmation popup displayed");
//        }
//
//        // 🔹 Step 6: Verify Selected Value
//        WebElement selectedValue = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//button[@aria-haspopup='listbox']//span")));
//
//        String actualSelectedValue =
//                selectedValue.getText().trim();
//
//        System.out.println("Displayed Selected Value: "
//                + actualSelectedValue);
//
//        Assert.assertEquals(
//                actualSelectedValue,
//                satelliteLocationText,
//                "❌ Selected satellite location is not displayed correctly");
//
//        System.out.println("✅ Satellite location selected successfully");
//
//        System.out.println(
//                "✅ TC_014 PASS: Satellite location can be selected from dropdown");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_014 FAIL: Exception -> "
//                + e.getMessage());
//
//        // Debug: Print all dropdown items
//        try {
//
//            List<WebElement> items = driver.findElements(
//                    By.xpath("//ul[@role='listbox']//*[text()]"));
//
//            System.out.println("===== Dropdown Items =====");
//
//            for (WebElement item : items) {
//
//                String text = item.getText().trim();
//
//                if (!text.isEmpty()) {
//                    System.out.println(text);
//                }
//            }
//
//            System.out.println("=========================");
//
//        } catch (Exception ex) {
//
//            System.out.println(
//                    "Could not print dropdown items");
//        }
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: "
//                        + e.getMessage());
//    }
//}
//
//@Test
//public void TC_015_verifyDisposalFacilitiesAreVisible()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Open Default Start Location Dropdown
//        WebElement defaultStartLocation = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//button[@aria-haspopup='listbox']")));
//
//        defaultStartLocation.click();
//
//        System.out.println("✅ Default Start Location dropdown opened");
//
//        // 🔹 Step 2: Wait for Listbox to Appear
//        WebElement listBox = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//ul[@role='listbox']")));
//
//        System.out.println("✅ Listbox displayed");
//
//        // 🔹 Step 3: Locate Disposal Facilities Header
//        WebElement disposalFacilitiesHeader = wait.until(
//                ExpectedConditions.presenceOfElementLocated(
//                        By.xpath("//li[normalize-space()='Disposal Facilities' and @aria-disabled='true']")));
//
//        // 🔹 Step 4: Scroll Header into View Inside Listbox
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//
//        js.executeScript(
//                "arguments[0].scrollTop = arguments[1].offsetTop - arguments[0].offsetTop;",
//                listBox,
//                disposalFacilitiesHeader);
//
//        Thread.sleep(1000);
//
//        // 🔹 Step 5: Verify Disposal Facilities Header is Visible
//        wait.until(ExpectedConditions.visibilityOf(disposalFacilitiesHeader));
//
//        Assert.assertTrue(
//                disposalFacilitiesHeader.isDisplayed(),
//                "❌ Disposal Facilities header is not displayed");
//
//        System.out.println("✅ Disposal Facilities header is displayed");
//
//        System.out.println("✅ TC_015 PASS: Disposal Facilities are visible in the dropdown");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_015 FAIL: Exception -> " + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail("Test failed due to exception: " + e.getMessage());
//    }
//}
//
//@Test
//public void TC_016_verifyDisposalFacilityCanBeSelected()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Find all dropdown options
//        List<WebElement> options = driver.findElements(
//                By.xpath("//li[@role='option']"));
//
//        WebElement disposalFacilityOption = null;
//        boolean disposalSectionFound = false;
//
//        // 🔹 Step 2: Find first option after Disposal Facilities header
//        for (WebElement option : options) {
//
//            String text = option.getText().trim();
//
//            if (text.equalsIgnoreCase("Disposal Facilities")) {
//
//                disposalSectionFound = true;
//                continue;
//            }
//
//            if (disposalSectionFound
//                    && !text.isEmpty()
//                    && !text.equalsIgnoreCase("Main Location")
//                    && !text.equalsIgnoreCase("Satellite Locations")) {
//
//                disposalFacilityOption = option;
//                break;
//            }
//        }
//
//        Assert.assertNotNull(
//                disposalFacilityOption,
//                "❌ No Disposal Facility option found");
//
//        String disposalFacilityText =
//                disposalFacilityOption.getText().trim();
//
//        System.out.println("Disposal Facility Selected: "
//                + disposalFacilityText);
//
//        // 🔹 Step 3: Click Disposal Facility
//        ((JavascriptExecutor) driver).executeScript(
//                "arguments[0].scrollIntoView({block:'center'});",
//                disposalFacilityOption);
//
//        Thread.sleep(1000);
//
//        ((JavascriptExecutor) driver).executeScript(
//                "arguments[0].click();",
//                disposalFacilityOption);
//
//        System.out.println("✅ Disposal Facility clicked");
//
//        // 🔹 Step 4: Click Yes Button if popup appears
//        try {
//
//            WebElement yesButton = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//button[normalize-space()='Yes']")));
//
//            yesButton.click();
//
//            System.out.println("✅ Confirmation accepted");
//
//        } catch (Exception ex) {
//
//            System.out.println("ℹ️ No confirmation popup displayed");
//        }
//
//        // 🔹 Step 5: Verify selected value
//        WebElement selectedValue = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//button[@aria-haspopup='listbox']//span")));
//
//        String actualSelectedValue =
//                selectedValue.getText().trim();
//
//        System.out.println("Expected Value: "
//                + disposalFacilityText);
//
//        System.out.println("Actual Value: "
//                + actualSelectedValue);
//
//        Assert.assertEquals(
//                actualSelectedValue,
//                disposalFacilityText,
//                "❌ Selected disposal facility is not displayed correctly");
//
//        System.out.println("✅ Disposal facility selected successfully");
//        System.out.println("✅ TC_016 PASS");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_016 FAIL: Exception -> "
//                + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: "
//                        + e.getMessage());
//    }
//}
//
//@Test
//public void TC_017_verifyConfirmationPopupAppearsWhenChangingDefaultStartLocation()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Open Default Start Location Dropdown
//        WebElement defaultStartLocation = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//button[@aria-haspopup='listbox']")));
//
//        defaultStartLocation.click();
//
//        System.out.println("✅ Default Start Location dropdown opened");
//
//        // 🔹 Step 2: Wait for Dropdown List
//        wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//ul[@role='listbox']")));
//
//        // 🔹 Step 3: Select First Enabled Option
//        WebElement firstEnabledOption = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//ul[@role='listbox']//li[@role='option' and not(@aria-disabled='true')][1]")));
//
//        String selectedLocationText =
//                firstEnabledOption.getText().trim();
//
//        System.out.println("Selected Location: " + selectedLocationText);
//
//        firstEnabledOption.click();
//
//        // 🔹 Step 4: Verify Confirmation Popup Appears
//        WebElement confirmationModalHeader = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//h3[normalize-space()='Are you sure to change this route start location?']")));
//
//        Assert.assertTrue(
//                confirmationModalHeader.isDisplayed(),
//                "❌ Confirmation popup is not displayed");
//
//        System.out.println("✅ Confirmation popup displayed");
//
//        System.out.println(
//                "✅ TC_017 PASS: 'Are you sure' popup appears when changing default start location");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_017 FAIL: Exception -> "
//                + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: "
//                        + e.getMessage());
//    }
//}
//
//@Test
//public void TC_018_verifyLocationIsNotSelectedWhenClickedOnCancel()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Wait for Cancel Button
//        WebElement cancelButton = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//button[normalize-space()='Cancel']")));
//
//        // 🔹 Step 2: Click Cancel
//        cancelButton.click();
//
//        System.out.println("✅ Cancel button clicked");
//
//        // 🔹 Step 3: Verify Popup Closed
//        boolean popupClosed = wait.until(
//                ExpectedConditions.invisibilityOfElementLocated(
//                        By.xpath("//button[normalize-space()='Cancel']")));
//
//        Assert.assertTrue(
//                popupClosed,
//                "❌ Confirmation popup did not close after clicking Cancel");
//
//        System.out.println("✅ Confirmation popup closed");
//
//        System.out.println(
//                "✅ TC_018 PASS: Location was not selected when Cancel was clicked");
//
//    } catch (Exception e) {
//
//        System.out.println(
//                "❌ TC_018 FAIL: Exception -> " + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: "
//                        + e.getMessage());
//    }
//}
//
//@Test
//public void TC_019_verifyLocationGetsSelectedWhenClickedOnYes()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Open Default Start Location Dropdown
//        WebElement defaultStartLocation = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//button[@aria-haspopup='listbox']")));
//
//        defaultStartLocation.click();
//
//        System.out.println("✅ Default Start Location dropdown opened");
//
//        // 🔹 Step 2: Select First Enabled Option
//        WebElement firstEnabledOption = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//ul[@role='listbox']//li[@role='option' and not(@aria-disabled='true')][1]")));
//
//        String selectedLocationText =
//                firstEnabledOption.getText().trim();
//
//        System.out.println("Location Selected: "
//                + selectedLocationText);
//
//        firstEnabledOption.click();
//
//        // 🔹 Step 3: Click Yes Button
//        WebElement yesButton = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//button[normalize-space()='Yes']")));
//
//        yesButton.click();
//
//        System.out.println("✅ Yes button clicked");
//
//        // 🔹 Step 4: Verify Selected Value
//        WebElement selectedValue = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//button[@aria-haspopup='listbox']//span")));
//
//        String actualSelectedValue =
//                selectedValue.getText().trim();
//
//        System.out.println("Expected Value: "
//                + selectedLocationText);
//
//        System.out.println("Actual Value: "
//                + actualSelectedValue);
//
//        Assert.assertEquals(
//                actualSelectedValue,
//                selectedLocationText,
//                "❌ Location was not selected correctly after clicking Yes");
//
//        System.out.println("✅ Selected location verified successfully");
//        System.out.println("✅ TC_019 PASS");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_019 FAIL: Exception -> "
//                + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: "
//                        + e.getMessage());
//    }
//}
//
//@Test
//public void TC_020_verifyRouteColorFieldAcceptsInput()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Locate Route Color Input
//        WebElement routeColorInput = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//input[@value='#1493D7']")));
//
//        // 🔹 Step 2: Click Color Input
//        routeColorInput.click();
//
//        System.out.println("✅ Route Color field clicked");
//
//        // 🔹 Step 3: Clear Existing Value
//        routeColorInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
//        routeColorInput.sendKeys(Keys.DELETE);
//
//        // 🔹 Step 4: Enter New Color
//        String newColor = "#FFFFFF";
//
//        routeColorInput.sendKeys(newColor);
//
//        System.out.println("Entered Color: " + newColor);
//
//        // 🔹 Step 5: Verify Entered Value
//        String actualValue = routeColorInput.getAttribute("value");
//
//        System.out.println("Actual Value: " + actualValue);
//
//        Assert.assertEquals(
//                actualValue,
//                newColor,
//                "❌ Route Color field did not accept the entered color");
//
//        System.out.println("✅ Route Color field accepted input");
//        System.out.println("✅ TC_020 PASS");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_020 FAIL: Exception -> "
//                + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: "
//                        + e.getMessage());
//    }
//}
//
//@Test
//public void TC_021_verifyRouteColorFieldAcceptsAlphabets()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Locate Route Color Input
//        WebElement routeColorInput = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//input[@value='#FFFFFF']")));
//
//        routeColorInput.click();
//
//        System.out.println("✅ Route Color field clicked");
//
//        // 🔹 Step 2: Clear Existing Value
//        routeColorInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
//        routeColorInput.sendKeys(Keys.DELETE);
//
//        // 🔹 Step 3: Enter Alphabetic Value
//        String alphaInput = "ABCdef";
//
//        routeColorInput.sendKeys(alphaInput);
//
//        System.out.println("Entered Value: " + alphaInput);
//
//        // 🔹 Step 4: Get Actual Value
//        String actualValue = routeColorInput.getAttribute("value");
//
//        System.out.println("Actual Value: " + actualValue);
//
//        // Expected value from WebdriverIO test
//        String expectedValue = "#" + alphaInput;
//
//        Assert.assertEquals(
//                actualValue,
//                expectedValue,
//                "❌ Route Color field did not accept alphabetic input correctly");
//
//        System.out.println("✅ Route Color field accepted alphabetic input");
//        System.out.println("✅ TC_021 PASS");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_021 FAIL: Exception -> "
//                + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: "
//                        + e.getMessage());
//    }
//}
//
//@Test
//public void TC_022_verifyRouteColorFieldAcceptsNumbers()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Locate Route Color Input
//        WebElement routeColorInput = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//input[@value='#ABCdef']")));
//
//        routeColorInput.click();
//
//        System.out.println("✅ Route Color field clicked");
//
//        // 🔹 Step 2: Clear Existing Value
//        routeColorInput.sendKeys(Keys.CONTROL + "a");
//        routeColorInput.sendKeys(Keys.DELETE);
//
//        // 🔹 Step 3: Enter Numeric Value
//        String numberInput = "123456";
//
//        routeColorInput.sendKeys(numberInput);
//
//        System.out.println("Entered Value: " + numberInput);
//
//        // 🔹 Step 4: Verify Value
//        String actualValue = routeColorInput.getAttribute("value");
//
//        String expectedValue = "#" + numberInput;
//
//        System.out.println("Expected Value: " + expectedValue);
//        System.out.println("Actual Value: " + actualValue);
//
//        Assert.assertEquals(
//                actualValue,
//                expectedValue,
//                "❌ Route Color field did not accept numeric input correctly");
//
//        System.out.println("✅ Route Color field accepted numeric input");
//        System.out.println("✅ TC_022 PASS");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_022 FAIL: Exception -> "
//                + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: "
//                        + e.getMessage());
//    }
//}
//
//@Test
//public void TC_023_verifyRouteColorFieldAcceptsSpecialCharacters()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Locate Route Color Input
//        WebElement routeColorInput = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//input[@value='#123456']")));
//
//        routeColorInput.click();
//
//        System.out.println("✅ Route Color field clicked");
//
//        // 🔹 Step 2: Clear Existing Value
//        routeColorInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
//        routeColorInput.sendKeys(Keys.DELETE);
//
//        // 🔹 Step 3: Enter Special Characters
//        String specialChars = "!@#$%^&*";
//
//        routeColorInput.sendKeys(specialChars);
//
//        System.out.println("Entered Value: " + specialChars);
//
//        // 🔹 Step 4: Capture Actual Value
//        String actualValue = routeColorInput.getAttribute("value");
//
//        System.out.println("Actual Value: " + actualValue);
//
//        // 🔹 Validation
//        // WebdriverIO test only captured the value and did not assert anything.
//        // Here we simply verify the field remains accessible.
//
//        Assert.assertNotNull(
//                actualValue,
//                "❌ Route Color field value is null after entering special characters");
//
//        System.out.println("✅ Route Color field handled special character input");
//        System.out.println("✅ TC_023 PASS");
//
//    } catch (Exception e) {
//
//        System.out.println("❌ TC_023 FAIL: Exception -> "
//                + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: "
//                        + e.getMessage());
//    }
//}
//
//@Test
//public void TC_024_verifyUserCanSelectColorFromColorBox()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Locate Route Color Input
//        WebElement routeColorInput = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//input[starts-with(@value,'#')]")));
//
//        String initialColor = routeColorInput.getAttribute("value");
//
//        System.out.println("Initial Color: " + initialColor);
//
//        // 🔹 Step 2: Open Color Picker
//        routeColorInput.click();
//
//        Thread.sleep(1000);
//
//        // 🔹 Step 3: Locate Color Selection Area
//        WebElement colorPanel = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//div[contains(@style,'linear-gradient') or contains(@style,'rgb')]")));
//
//        // 🔹 Step 4: Click on Color Panel
//        Actions actions = new Actions(driver);
//        actions.moveToElement(colorPanel, 50, 50).click().perform();
//
//        Thread.sleep(1000);
//
//        // 🔹 Step 5: Get Updated Color
//        String selectedColor =
//                routeColorInput.getAttribute("value");
//
//        System.out.println("Selected Color: " + selectedColor);
//
//        // 🔹 Step 6: Verify Color Changed
//        Assert.assertNotEquals(
//                selectedColor,
//                initialColor,
//                "❌ Color did not change after selection");
//
//        // 🔹 Step 7: Verify Valid Hex Format
//        Assert.assertTrue(
//                selectedColor.matches("^#[0-9A-Fa-f]{6}$"),
//                "❌ Selected color is not a valid HEX code");
//
//        System.out.println(
//                "✅ TC_024 PASS: User can select route color from color picker");
//
//    } catch (Exception e) {
//
//        System.out.println(
//                "❌ TC_024 FAIL: Exception -> " + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: " + e.getMessage());
//    }
//}
//
//@Test
//public void TC_025_verifyRouteColorFieldUpdatesWhenColorSelected()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Locate Route Color Input
//        WebElement routeColorInput = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//input[starts-with(@value,'#')]")));
//
//        String initialColor = routeColorInput.getAttribute("value");
//
//        System.out.println("Initial Color: " + initialColor);
//
//        // 🔹 Step 2: Open Color Picker
//        routeColorInput.click();
//
//        // 🔹 Step 3: Locate Saturation Area
//        WebElement saturationArea = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//div[contains(@class,'react-colorful__saturation')]")));
//
//        // 🔹 Step 4: Click Inside Color Box
//        Actions actions = new Actions(driver);
//
//        actions.moveToElement(saturationArea, 80, 20)
//                .click()
//                .perform();
//
//        // 🔹 Step 5: Wait Until Color Changes
//        wait.until(driver -> {
//            String currentColor =
//                    routeColorInput.getAttribute("value");
//            return !currentColor.equals(initialColor);
//        });
//
//        String updatedColor =
//                routeColorInput.getAttribute("value");
//
//        System.out.println("Updated Color: " + updatedColor);
//
//        // 🔹 Step 6: Verify Color Updated
//        Assert.assertNotEquals(
//                updatedColor,
//                initialColor,
//                "❌ Route color did not update after selecting from color box");
//
//        // 🔹 Step 7: Verify Valid HEX Format
//        Assert.assertTrue(
//                updatedColor.matches("^#[0-9A-Fa-f]{6}$"),
//                "❌ Updated color is not a valid HEX code");
//
//        System.out.println(
//                "✅ TC_025 PASS: Route color field updated successfully");
//
//    } catch (Exception e) {
//
//        System.out.println(
//                "❌ TC_025 FAIL: Exception -> " + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: " + e.getMessage());
//    }
//}
//
//@Test
//public void TC_026_verifyRouteTypeFieldDoesNotAcceptInput()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // 🔹 Step 1: Locate Route Type Field
//        WebElement routeTypeField = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//label[normalize-space()='Route Type *']/following-sibling::div[@role='combobox']")));
//
//        wait.until(ExpectedConditions.elementToBeClickable(routeTypeField));
//
//        // 🔹 Step 2: Get Initial Value/Text
//        String initialText = routeTypeField.getText().trim();
//
//        System.out.println("Initial Route Type: " + initialText);
//
//        // 🔹 Step 3: Click Field
//        routeTypeField.click();
//
//        Thread.sleep(1000);
//
//        // 🔹 Step 4: Attempt to Type Text
//        Actions actions = new Actions(driver);
//        actions.sendKeys("Test Route Type").perform();
//
//        Thread.sleep(1000);
//
//        // 🔹 Step 5: Get Final Value/Text
//        String finalText = routeTypeField.getText().trim();
//
//        System.out.println("Final Route Type: " + finalText);
//
//        // 🔹 Step 6: Verify Value Did Not Change
//        Assert.assertEquals(
//                finalText,
//                initialText,
//                "❌ Route Type field accepted manual input");
//
//        System.out.println(
//                "✅ TC_026 PASS: Route Type field does not accept manual input");
//
//    } catch (Exception e) {
//
//        System.out.println(
//                "❌ TC_026 FAIL: Exception -> " + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: " + e.getMessage());
//    }
//}s

//@Test
//public void TC_027_verifyRouteTypeOptionsShowUp()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // Step 1: Locate Route Type field
//        WebElement routeTypeField = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//div[@role='combobox']")));
//
//        // Step 2: Click Route Type field
//        routeTypeField.click();
//
//        System.out.println("✅ Route Type dropdown opened");
//
//        Thread.sleep(2000);
//
//        // Step 3: Verify dropdown expanded
//        String expanded = routeTypeField.getAttribute("aria-expanded");
//
//        System.out.println("aria-expanded = " + expanded);
//
//        // Step 4: Verify options are displayed
//        List<WebElement> options = driver.findElements(
//                By.xpath("//li[@role='option']"));
//
//        System.out.println("Options Found: " + options.size());
//
//        Assert.assertTrue(
//                options.size() > 0,
//                "❌ No Route Type options displayed");
//
//        System.out.println(
//                "✅ TC_027 PASS: Route Type options displayed successfully");
//
//    } catch (Exception e) {
//
//        System.out.println(
//                "❌ TC_027 FAIL: " + e.getMessage());
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: "
//                        + e.getMessage());
//    }
//}
//
//@Test
//public void TC_028_verifyRouteTypeOptionsCanBeSelectedAndUnselected()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // Route Type dropdown already opened in TC_027
//        Thread.sleep(2000);
//
//        // Get all visible options
//        List<WebElement> options = driver.findElements(
//                By.xpath("//*[contains(@class,'cursor-pointer')]"));
//
//        Assert.assertTrue(
//                options.size() > 0,
//                "❌ No Route Type options available");
//
//        WebElement firstOption = options.get(0);
//
//        String optionText = firstOption.getText().trim();
//
//        System.out.println("Option Selected: " + optionText);
//
//        // CHECK
//        ((JavascriptExecutor) driver)
//                .executeScript("arguments[0].click();", firstOption);
//
//        Thread.sleep(2000);
//
//        Assert.assertTrue(
//                driver.getPageSource().contains(optionText),
//                "❌ Option not selected");
//
//        System.out.println("✅ Option checked");
//
//        // UNCHECK (click same option again)
//        ((JavascriptExecutor) driver)
//                .executeScript("arguments[0].click();", firstOption);
//
//        Thread.sleep(2000);
//
//        System.out.println("✅ Option unchecked");
//
//        System.out.println("✅ TC_028 PASS");
//
//    } catch (Exception e) {
//
//        e.printStackTrace();
//
//        Assert.fail("❌ TC_028 FAIL: " + e.getMessage());
//        Thread.sleep(2000);
//    }
//}
//
//@Test
//public void TC_029_verifyUserCanSelectRouteTypeOption()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // Select Medical Waste
//        WebElement medicalWasteCheckbox = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//li[@role='option'][contains(.,'Medical Waste')]//input[@type='checkbox']")));
//
//        ((JavascriptExecutor) driver)
//                .executeScript("arguments[0].click();", medicalWasteCheckbox);
//
//        System.out.println("✅ Medical Waste selected");
//
//        Thread.sleep(1000);
//
//        // Click outside dropdown to close/save selection
//        WebElement body = driver.findElement(By.tagName("body"));
//        body.click();
//
//        Thread.sleep(2000);
//
//        // Verify selected value
//        Assert.assertTrue(
//                driver.getPageSource().contains("Medical Waste"),
//                "❌ Medical Waste not selected");
//
//        System.out.println("✅ TC_029 PASS");
//
//    } catch (Exception e) {
//
//        e.printStackTrace();
//
//        Assert.fail("Test failed due to exception: "
//                + e.getMessage());
//    }
//}
//
//@Test
//public void TC_030_verifyUserCanSelectMultipleRouteTypeOptions()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // Re-open Route Type dropdown
//        WebElement routeTypeField = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//div[@role='combobox']")));
//
//        ((JavascriptExecutor) driver)
//                .executeScript("arguments[0].click();", routeTypeField);
//
//        Thread.sleep(2000);
//
//        // Select Offsite Paper Shredding
//        WebElement offsitePaperShredding = wait.until(
//                ExpectedConditions.presenceOfElementLocated(
//                        By.xpath("//li[@role='option'][contains(.,'Offsite Paper Shredding')]")));
//
//        ((JavascriptExecutor) driver)
//                .executeScript("arguments[0].click();", offsitePaperShredding);
//
//        System.out.println("✅ Selected: Offsite Paper Shredding");
//
//        Thread.sleep(1000);
//
//        // Click outside dropdown to save selection
//        ((JavascriptExecutor) driver)
//                .executeScript("document.body.click();");
//
//        Thread.sleep(2000);
//
//        // Verify both Route Types are selected
//        Assert.assertTrue(
//                driver.getPageSource().contains("Medical Waste"),
//                "❌ Medical Waste is not selected");
//
//        Assert.assertTrue(
//                driver.getPageSource().contains("Offsite Paper Shredding"),
//                "❌ Offsite Paper Shredding is not selected");
//
//        System.out.println("✅ Medical Waste selected");
//        System.out.println("✅ Offsite Paper Shredding selected");
//        System.out.println("✅ TC_030 PASS: Multiple Route Types selected");
//
//    } catch (Exception e) {
//
//        e.printStackTrace();
//
//        Assert.fail(
//                "Test failed due to exception: "
//                        + e.getMessage());
//    }
//}
//
//@Test
//public void TC_031_verifyUserCanLeaveRouteTypeBlank()
//        throws InterruptedException {
//
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//    try {
//
//        // Remove all selected Route Type pills
//        while (true) {
//
//            List<WebElement> removeButtons = driver.findElements(
//                    By.xpath("//span[contains(@class,'bg-gray-200')]//button"));
//
//            if (removeButtons.isEmpty()) {
//                break;
//            }
//
//            ((JavascriptExecutor) driver)
//                    .executeScript("arguments[0].click();",
//                            removeButtons.get(0));
//
//            Thread.sleep(1000);
//        }
//
//        System.out.println("✅ All Route Types removed");
//
//        // Click Route Type field
//        WebElement routeTypeField = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//div[@role='combobox']")));
//
//        routeTypeField.click();
//
//        // Verify validation message
//        WebElement validationMessage = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//*[contains(text(),'Route Type is required')]")));
//
//        Assert.assertTrue(
//                validationMessage.isDisplayed(),
//                "❌ Route Type validation message not displayed");
//
//        System.out.println("✅ Validation displayed");
//
//        // Re-open dropdown
//        routeTypeField.click();
//
//        Thread.sleep(2000);
//
//        // Select Medical Waste again for next TC
//        WebElement medicalWasteCheckbox = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//li[@role='option'][contains(.,'Medical Waste')]//input[@type='checkbox']")));
//
//        ((JavascriptExecutor) driver)
//                .executeScript("arguments[0].click();",
//                        medicalWasteCheckbox);
//
//        System.out.println("✅ Medical Waste selected again");
//
//        // Close dropdown
//        routeTypeField.click();
//
//        System.out.println("✅ TC_031 PASS");
//
//    } catch (Exception e) {
//
//        e.printStackTrace();
//
//        Assert.fail("Test failed due to exception: "
//                + e.getMessage());
//    }
//}

@Test
public void TC_032_verifyUserCannotEnterInputInDefaultEndLocationField()
        throws InterruptedException {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        // Locate Default End Location field
        WebElement defaultEndLocationField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//button[contains(@id,'default-end')]")));

        // Click field
        defaultEndLocationField.click();

        Thread.sleep(1000);

        // Try typing text
        Actions actions = new Actions(driver);
        actions.sendKeys("Test Location").perform();

        Thread.sleep(1000);

        // Verify displayed text remains unchanged
        WebElement spanText = defaultEndLocationField.findElement(By.tagName("span"));

        String displayedText = spanText.getText().trim();

        Assert.assertEquals(
                displayedText,
                "Select End Location",
                "❌ Button text changed after typing");

        // Verify element is a button
        String tagName = defaultEndLocationField.getTagName();

        Assert.assertEquals(
                tagName,
                "button",
                "❌ Element is not a button");

        System.out.println("✅ Default End Location field does not accept manual input");
        System.out.println("✅ TC_032 PASS");

    } catch (Exception e) {

        e.printStackTrace();

        Assert.fail("Test failed due to exception: "
                + e.getMessage());
    }
}

@Test
public void TC_033_verifyDefaultEndLocationHasMainLocationOption() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        // Open Default End Location dropdown
        WebElement defaultEndLocationField = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@id,'default-end')]")));

        defaultEndLocationField.click();

        System.out.println("✅ Default End Location dropdown opened");

        // Verify Main Location option exists
        WebElement mainLocationOption = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//li[@role='option' and normalize-space()='Main Location']")));

        Assert.assertTrue(
                mainLocationOption.isDisplayed(),
                "❌ Main Location option is not displayed");

        System.out.println("✅ Main Location option displayed");

        // Verify disabled
        String ariaDisabled =
                mainLocationOption.getAttribute("aria-disabled");

        Assert.assertEquals(
                ariaDisabled,
                "true",
                "❌ Main Location option is not disabled");

        System.out.println("✅ Main Location option is disabled");

        // Close dropdown
        driver.findElement(By.tagName("body")).click();

        System.out.println("✅ TC_033 PASS");

    } catch (Exception e) {

        e.printStackTrace();

        Assert.fail(
                "TC_033 FAILED : " + e.getMessage());
    }
}

@Test
public void TC_034_verifySatelliteLocationsVisibleInDefaultEndLocationDropdown() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        // Open Default End Location dropdown
        WebElement defaultEndLocationField = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@id,'default-end')]")));

        defaultEndLocationField.click();

        System.out.println("✅ Default End Location dropdown opened");

        // Wait for satellite locations
        wait.until(driver ->
                driver.findElements(
                        By.xpath("//li[@role='option' and not(contains(normalize-space(),'Main Location'))]"))
                        .size() > 0);

        List<WebElement> satelliteLocations =
                driver.findElements(
                        By.xpath("//li[@role='option' and not(contains(normalize-space(),'Main Location'))]"));

        System.out.println("Satellite Locations Found: "
                + satelliteLocations.size());

        Assert.assertTrue(
                satelliteLocations.size() > 0,
                "❌ Satellite locations are not visible");

        // Close dropdown
        driver.findElement(By.tagName("body")).click();

        System.out.println("✅ TC_034 PASS");

    } catch (Exception e) {

        e.printStackTrace();

        Assert.fail(
                "TC_034 FAILED : " + e.getMessage());
    }
}

@Test
public void TC_035_verifyDefaultEndLocationHasSatelliteLocationOptions() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        // Open Default End Location dropdown
        WebElement defaultEndLocationField = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@id,'default-end')]")));

        defaultEndLocationField.click();

        System.out.println("✅ Default End Location dropdown opened");

        // Wait for satellite options
        wait.until(driver ->
                driver.findElements(
                        By.xpath("//li[@role='option' and not(contains(normalize-space(),'Main Location'))]"))
                        .size() > 0);

        List<WebElement> satelliteLocations =
                driver.findElements(
                        By.xpath("//li[@role='option' and not(contains(normalize-space(),'Main Location'))]"));

        for (WebElement location : satelliteLocations) {
            System.out.println("Satellite Location: "
                    + location.getText());
        }

        Assert.assertTrue(
                satelliteLocations.size() > 0,
                "❌ Satellite location options are not present");

        // Close dropdown
        driver.findElement(By.tagName("body")).click();

        System.out.println("✅ TC_035 PASS");

    } catch (Exception e) {

        e.printStackTrace();

        Assert.fail(
                "TC_035 FAILED : " + e.getMessage());
    }
}

@Test
public void TC_036_verifyDisposalFacilitiesVisibleInDropdown() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        // Open Default End Location dropdown
        WebElement defaultEndLocationField = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@id,'default-end')]")));

        defaultEndLocationField.click();

        System.out.println("✅ Default End Location dropdown opened");

        // Verify Disposal Facilities header
        WebElement disposalFacilitiesHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//li[@role='option' and normalize-space()='Disposal Facilities']")));

        Assert.assertTrue(
                disposalFacilitiesHeader.isDisplayed(),
                "❌ Disposal Facilities header not visible");

        System.out.println("✅ Disposal Facilities header visible");

        // Optional: verify disabled
        String ariaDisabled =
                disposalFacilitiesHeader.getAttribute("aria-disabled");

        System.out.println("aria-disabled = " + ariaDisabled);

        // Close dropdown
        driver.findElement(By.tagName("body")).click();

        System.out.println("✅ TC_036 PASS");

    } catch (Exception e) {

        e.printStackTrace();

        Assert.fail("TC_036 FAILED: " + e.getMessage());
    }
}

@Test
public void TC_037_verifyDisposalFacilityOptionsExist() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        // Open Default End Location dropdown
        WebElement defaultEndLocationField = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@id,'default-end')]")));

        defaultEndLocationField.click();

        System.out.println("✅ Default End Location dropdown opened");

        // Verify Disposal Facilities header
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//li[contains(text(),'Disposal Facilities')]")));

        // Get all selectable facility options
        List<WebElement> facilities = driver.findElements(
                By.xpath("//li[@role='option' and not(@aria-disabled)]"));

        System.out.println("Facility Count = " + facilities.size());

        for (WebElement facility : facilities) {

            String text = facility.getText().trim();

            if (!text.isEmpty()) {
                System.out.println("Facility: " + text);
            }
        }

        Assert.assertTrue(
                facilities.size() > 0,
                "❌ No Disposal Facility options found");

        // Close dropdown
        driver.findElement(By.tagName("body")).click();

        System.out.println("✅ TC_037 PASS");

    } catch (Exception e) {

        e.printStackTrace();

        Assert.fail("TC_037 FAILED: " + e.getMessage());
    }
}

@Test
public void TC_038_verifyConfirmationPopupAppearsAfterSelectingEndLocation()
        throws InterruptedException {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        // Open Default End Location dropdown
        WebElement defaultEndLocationField = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@id,'default-end')]")));

        defaultEndLocationField.click();

        System.out.println("✅ Default End Location dropdown opened");

        // Get selectable options
        List<WebElement> options = driver.findElements(
                By.xpath("//li[@role='option' and not(@aria-disabled)]"));

        Assert.assertTrue(
                options.size() > 0,
                "❌ No selectable End Location found");

        // Select first available option
        WebElement option = options.get(0);

        String selectedLocation = option.getText().trim();

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", option);

        System.out.println("✅ Selected: " + selectedLocation);

        // Verify confirmation popup
        WebElement popup = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h3[contains(text(),'Are you sure to change this route end location')]")));

        Assert.assertTrue(
                popup.isDisplayed(),
                "❌ Confirmation popup not displayed");

        System.out.println("✅ Confirmation popup displayed");

        System.out.println("✅ TC_038 PASS");

    } catch (Exception e) {

        e.printStackTrace();

        Assert.fail("TC_038 FAILED: " + e.getMessage());
    }
}

@Test
public void TC_039_verifyDefaultEndLocationRemainsEmptyOnCancel() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        // Click Cancel button on confirmation popup
        WebElement cancelButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[normalize-space()='Cancel']")));

        cancelButton.click();

        System.out.println("✅ Cancel button clicked");

        // Verify field still shows default text
        WebElement defaultEndLocationField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//button[contains(@id,'default-end')]//span")));

        String value = defaultEndLocationField.getText().trim();

        Assert.assertTrue(
                value.equals("Select End Location")
                        || value.isEmpty(),
                "❌ End Location should remain empty after Cancel");

        System.out.println("✅ TC_039 PASS");

    } catch (Exception e) {

        e.printStackTrace();

        Assert.fail("TC_039 FAILED: " + e.getMessage());
    }
}

@Test
public void TC_040_verifyLocationSelectedOnYes()
        throws InterruptedException {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        // Open Default End Location dropdown
        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@id,'default-end')]")));

        dropdown.click();

        Thread.sleep(2000);

        // Select first available location
        List<WebElement> locations = driver.findElements(
                By.xpath("//li[@role='option' and not(@aria-disabled)]"));

        Assert.assertTrue(
                locations.size() > 0,
                "❌ No selectable locations found");

        WebElement selectedLocation = locations.get(0);

        String locationText =
                selectedLocation.getText().trim();

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();",
                        selectedLocation);

        System.out.println("Selected Location: " + locationText);

        // Click Yes
        WebElement yesButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[normalize-space()='Yes']")));

        yesButton.click();

        // Verify selected value updated
        WebElement selectedValue = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//button[contains(@id,'default-end')]//span")));

        wait.until(driver ->
                selectedValue.getText().trim()
                        .equals(locationText));

        Assert.assertEquals(
                selectedValue.getText().trim(),
                locationText,
                "❌ Location not updated");

        System.out.println("✅ TC_040 PASS");

    } catch (Exception e) {

        e.printStackTrace();

        Assert.fail("TC_040 FAILED: " + e.getMessage());
    }
}

@Test
public void TC_041_verifyUserCannotEnterInputInStatusField()
        throws InterruptedException {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        WebElement statusDropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("status")));

        String initialText =
                statusDropdown.findElement(By.tagName("span"))
                        .getText().trim();

        statusDropdown.click();

        Actions actions = new Actions(driver);
        actions.sendKeys("Inactive").perform();

        Thread.sleep(1000);

        String finalText =
                statusDropdown.findElement(By.tagName("span"))
                        .getText().trim();

        Assert.assertEquals(
                finalText,
                initialText,
                "❌ User was able to type into Status dropdown");

        System.out.println("✅ TC_041 PASS");

    } catch (Exception e) {

        e.printStackTrace();

        Assert.fail("TC_041 FAILED: " + e.getMessage());
    }
}

@Test
public void TC_042_verifyStatusDropdownOptionsDisplayed() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        WebElement statusDropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("status")));

        statusDropdown.click();

        // Wait for listbox
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[@role='listbox']")));

        List<WebElement> options = driver.findElements(
                By.xpath("//ul[@role='listbox']//li[@role='option']"));

        List<String> actualOptions = new ArrayList<>();

        for (WebElement option : options) {
            actualOptions.add(option.getText().trim());
            System.out.println(option.getText().trim());
        }

        List<String> expectedOptions = Arrays.asList(
                "Active",
                "Inactive",
                "Out Of Network Services"
        );

        Assert.assertTrue(
                actualOptions.containsAll(expectedOptions),
                "❌ Status dropdown options mismatch");

        System.out.println("✅ TC_042 PASS");

    } catch (Exception e) {

        e.printStackTrace();

        Assert.fail("TC_042 FAILED: " + e.getMessage());
    }
}

@Test
public void TC_043_verifyUserCanSelectStatusType()
        throws InterruptedException {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        WebElement statusDropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("status")));

        statusDropdown.click();

        Thread.sleep(2000);

        WebElement inactiveOption = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//li[@role='option' and normalize-space()='Inactive']")));

        inactiveOption.click();

        // Click Yes if popup appears
        List<WebElement> yesButtons = driver.findElements(
                By.xpath("//button[normalize-space()='Yes']"));

        if (!yesButtons.isEmpty()) {
            yesButtons.get(0).click();
        }

        Thread.sleep(2000);

        String selectedStatus =
                statusDropdown.findElement(By.tagName("span"))
                        .getText().trim();

        Assert.assertEquals(
                selectedStatus,
                "Inactive",
                "❌ Selected status not reflected");

        System.out.println("✅ TC_043 PASS");

    } catch (Exception e) {

        e.printStackTrace();
        Assert.fail("TC_043 FAILED: " + e.getMessage());
    }
}

@Test
public void TC_044_verifyUserCannotSelectMultipleStatusTypes()
        throws InterruptedException {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        WebElement statusDropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("status")));

        // Select Active
        statusDropdown.click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[normalize-space()='Active']"))).click();

        List<WebElement> yesBtn1 = driver.findElements(
                By.xpath("//button[normalize-space()='Yes']"));

        if (!yesBtn1.isEmpty()) {
            yesBtn1.get(0).click();
        }

        Thread.sleep(1000);

        // Select Inactive
        statusDropdown.click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[normalize-space()='Inactive']"))).click();

        List<WebElement> yesBtn2 = driver.findElements(
                By.xpath("//button[normalize-space()='Yes']"));

        if (!yesBtn2.isEmpty()) {
            yesBtn2.get(0).click();
        }

        Thread.sleep(2000);

        String selectedStatus =
                statusDropdown.findElement(By.tagName("span"))
                        .getText().trim();

        Assert.assertEquals(
                selectedStatus,
                "Inactive",
                "❌ Multiple selections allowed");

        Assert.assertNotEquals(
                selectedStatus,
                "Active",
                "❌ Previous status still selected");

        System.out.println("✅ TC_044 PASS");

    } catch (Exception e) {

        e.printStackTrace();
        Assert.fail("TC_044 FAILED: " + e.getMessage());
    }
}

@Test
public void TC_045_verifySelectedStatusAppearsInField()
        throws InterruptedException {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        WebElement statusDropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("status")));

        statusDropdown.click();

        WebElement activeOption = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//li[@role='option' and normalize-space()='Active']")));

        activeOption.click();

        List<WebElement> yesButtons = driver.findElements(
                By.xpath("//button[normalize-space()='Yes']"));

        if (!yesButtons.isEmpty()) {
            yesButtons.get(0).click();
        }

        Thread.sleep(2000);

        String selectedStatus =
                statusDropdown.findElement(By.tagName("span"))
                        .getText().trim();

        Assert.assertEquals(
                selectedStatus,
                "Active",
                "❌ Active status not displayed");

        System.out.println("✅ TC_045 PASS");

    } catch (Exception e) {

        e.printStackTrace();
        Assert.fail("TC_045 FAILED: " + e.getMessage());
    }
}

@Test
public void TC_046_verifyNoteFieldAcceptsInput() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        WebElement noteField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("note")));

        String testInput = "This is a test note";

        noteField.clear();
        noteField.sendKeys(testInput);

        Assert.assertEquals(
                noteField.getAttribute("value"),
                testInput);

        System.out.println("✅ TC_046 PASS");

    } catch (Exception e) {

        e.printStackTrace();
        Assert.fail("TC_046 FAILED: " + e.getMessage());
    }
}

@Test
public void TC_047_verifyNoteFieldAcceptsNumbers() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        WebElement noteField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("note")));

        String numbers = "1234567890";

        noteField.clear();
        noteField.sendKeys(numbers);

        Assert.assertEquals(
                noteField.getAttribute("value"),
                numbers);

        System.out.println("✅ TC_047 PASS");

    } catch (Exception e) {

        e.printStackTrace();
        Assert.fail("TC_047 FAILED: " + e.getMessage());
    }
}

@Test
public void TC_048_verifyNoteFieldAcceptsSpecialCharacters() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        WebElement noteField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("note")));

        String specialChars =
                "!@#$%^&*()_+-=[]{}|;:'\",.<>/?";

        noteField.clear();
        noteField.sendKeys(specialChars);

        Assert.assertEquals(
                noteField.getAttribute("value"),
                specialChars);

        System.out.println("✅ TC_048 PASS");

    } catch (Exception e) {

        e.printStackTrace();
        Assert.fail("TC_048 FAILED: " + e.getMessage());
    }
}

@Test
public void TC_049_verifyNoteFieldCanBeExpanded() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        WebElement noteField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("note")));

        Long initialHeight =
                (Long) ((JavascriptExecutor) driver)
                        .executeScript(
                                "return arguments[0].offsetHeight;",
                                noteField);

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].style.height='120px';",
                        noteField);

        Long updatedHeight =
                (Long) ((JavascriptExecutor) driver)
                        .executeScript(
                                "return arguments[0].offsetHeight;",
                                noteField);

        Assert.assertTrue(
                updatedHeight > initialHeight,
                "❌ Note field not expanded");

        System.out.println("✅ TC_049 PASS");

    } catch (Exception e) {

        e.printStackTrace();
        Assert.fail("TC_049 FAILED: " + e.getMessage());
    }
}

@Test
public void TC_050_verifyStatsForNerdsSectionDisplayed() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    try {

        WebElement statsHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h6[contains(text(),'Stats For Nerds')]")));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);",
                        statsHeader);

        WebElement last30Days = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h6[contains(text(),'last 30 days')]//span")));

        WebElement next30Days = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h6[contains(text(),'next 30 days')]//span")));

        WebElement generatorsAssigned = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h6[contains(text(),'generators assigned')]//span")));

        int last30 =
                Integer.parseInt(last30Days.getText().trim());

        int next30 =
                Integer.parseInt(next30Days.getText().trim());

        int generators =
                Integer.parseInt(generatorsAssigned.getText().trim());

        Assert.assertTrue(last30 >= 0);
        Assert.assertTrue(next30 >= 0);
        Assert.assertTrue(generators >= 0);

        System.out.println("Last 30 Days = " + last30);
        System.out.println("Next 30 Days = " + next30);
        System.out.println("Generators = " + generators);

        System.out.println("✅ TC_050 PASS");

    } catch (Exception e) {

        e.printStackTrace();
        Assert.fail("TC_050 FAILED: " + e.getMessage());
    }
}












	
	}
	
	
	
	
	
	
	
	
	
	
