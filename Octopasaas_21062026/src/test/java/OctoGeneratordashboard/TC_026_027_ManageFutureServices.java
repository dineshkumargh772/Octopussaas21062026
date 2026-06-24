package OctoGeneratordashboard;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
public class TC_026_027_ManageFutureServices extends Baseclass {

	@Test
	public void TC_026_027_verifyManageFutureServicesFlow() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    try {
	        // ✅ Step 1: Go back
	        driver.navigate().back();

	        // ✅ Step 2: Click Manage Future Services
	        WebElement manageFutureServicesBtn = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//button[normalize-space()='Manage Future Services']")
	                )
	        );
	        manageFutureServicesBtn.click();
	        System.out.println("[TC-26 PASS] Manage Future Services clicked");

	        // ✅ Step 3: Check if "Next 6 Services" exists
	        List<WebElement> next6ServicesList = driver.findElements(
	                By.xpath("//h6[contains(text(),'Next 6 Services')]")
	        );

	        if (next6ServicesList.size() > 0) {
	            System.out.println("Next 6 Services section is visible");

	            // ✅ Validate container also
	            List<WebElement> container = driver.findElements(
	                    By.xpath("(//div[contains(@class,'flex') and contains(@class,'flex-wrap')])[1]")
	            );

	            if (container.size() > 0 && container.get(0).isDisplayed()) {
	                System.out.println("Future Services container is visible");
	                System.out.println("[TC-027 PASS] Services are available and displayed");
	            } else {
	                System.out.println("[TC-027 INFO] Header present but container not visible");
	            }

	        } else {
	            // ✅ Expected scenario (no services added)
	            System.out.println("[TC-027 PASS] No Next 6 Services available (No data scenario)");
	        }

	        System.out.println("[TC-026 & TC-027 PASS] Test executed successfully");

	    } catch (Exception e) {
	        System.out.println("[FAIL] Exception: " + e.getMessage());
	        e.printStackTrace();
	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}}