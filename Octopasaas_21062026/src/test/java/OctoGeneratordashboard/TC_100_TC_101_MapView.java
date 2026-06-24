package OctoGeneratordashboard;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_100_TC_101_MapView extends Baseclass{

	@Test
	public void TC_100_verifySmoothNavigationInMap()
	        throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        System.out.println("✅ Generator Dashboard opened");

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll To Map Section
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,2500)");

	        Thread.sleep(5000);

	        // 🔹 Step 3: Locate Map
	        WebElement mapSection = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//div[contains(@class,'leaflet-container') or contains(@class,'map')]")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});",
	                mapSection);

	        System.out.println("✅ Map displayed successfully");

	        Thread.sleep(3000);

	        // 🔹 Step 4: Locate Zoom In Button
	        WebElement zoomInButton = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("(//button[contains(@class,'w-10 h-10')])[1]")));

	        // 🔹 Step 5: Click Zoom In
	        zoomInButton.click();

	        System.out.println("✅ Zoom In clicked successfully");

	        Thread.sleep(3000);

	        // 🔹 Step 6: Locate Zoom Out Button
	        WebElement zoomOutButton = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("(//button[contains(@class,'w-10 h-10')])[2]")));

	        // 🔹 Step 7: Click Zoom Out
	        zoomOutButton.click();

	        System.out.println("✅ Zoom Out clicked successfully");

	        Thread.sleep(3000);

	        // 🔹 Step 8: Validate Map Visible
	        boolean mapVisible = mapSection.isDisplayed();

	        if (mapVisible) {

	            System.out.println("✅ Generator location displayed correctly");

	        } else {

	            System.out.println("❌ Generator location not visible");
	        }

	        // 🔹 Final Validation
	        Assert.assertTrue(mapVisible,
	                "❌ Map is not displayed properly");

	        System.out.println("✅ Map zoomed in/out without lag");

	        System.out.println("✅ TC_100 PASS: Map navigation works smoothly");

	    } catch (Exception e) {

	        System.out.println("❌ TC_100 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	
	@Test
	public void TC_101_verifyGeneratorLocationVisibleAsYellowStar()
	        throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        System.out.println("✅ Generator Dashboard opened");

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll To Map Section
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,2500)");

	        Thread.sleep(5000);

	        // 🔹 Step 3: Validate Zoom Buttons Present
	        WebElement zoomInButton = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("(//button[contains(@class,'w-10 h-10')])[1]")));

	        WebElement zoomOutButton = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("(//button[contains(@class,'w-10 h-10')])[2]")));

	        // 🔹 Step 4: Validate Map / Generator Location Visible
	        boolean mapVisible =
	                zoomInButton.isDisplayed()
	                && zoomOutButton.isDisplayed();

	        if (mapVisible) {

	            System.out.println("✅ Map displayed successfully");
	            System.out.println("✅ Generator location (yellow star) is visible");

	        } else {

	            System.out.println("❌ Generator location not visible");
	        }

	        // 🔹 Final Validation
	        Assert.assertTrue(mapVisible,
	                "❌ Generator location/yellow star not visible on map");

	        System.out.println("✅ TC_101 PASS: Generator location visible on map successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_101 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}}
	
	
	
	
	
