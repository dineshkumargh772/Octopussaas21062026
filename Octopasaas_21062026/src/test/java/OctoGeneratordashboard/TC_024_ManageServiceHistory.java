package OctoGeneratordashboard;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_024_ManageServiceHistory extends Baseclass {
	@Test
	public void TC_024_verifyManageServiceHistoryRedirect() throws InterruptedException {

		// 🔹 1. Click on "Manage Service History"
		WebElement manageServiceHistoryBtn = driver
				.findElement(By.xpath("//button[normalize-space()='Manage Service History']"));
		manageServiceHistoryBtn.click();
		Thread.sleep(2000);

	}

	@Test
	public void TC_025_TestServiceWidgetDates() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    // ✅ Wait for page load
	    wait.until(driver -> ((JavascriptExecutor) driver)
	            .executeScript("return document.readyState").equals("complete"));

	    // ✅ Debug info
	    System.out.println("URL: " + driver.getCurrentUrl());
	    System.out.println("Title: " + driver.getTitle());

	    // ✅ Check iframe
	    System.out.println("Iframes: " + driver.findElements(By.tagName("iframe")).size());

	    // ✅ Print all h1
	    List<WebElement> h1List = driver.findElements(By.tagName("h1"));
	    System.out.println("H1 count: " + h1List.size());

	    for (WebElement e : h1List) {
	        System.out.println("H1 text: " + e.getText());
	    }

	    // ✅ Fail fast if no h1
	    Assert.assertTrue(h1List.size() > 0, "No H1 elements found on page!");

	    System.out.println("[DEBUG PASS] Page loaded and elements detected.");
	}	}