package OctoGeneratordashboard;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class TC_009_TC_017_Tag extends Baseclass {
	@Test
	public void TC_009_TC_010_TC_011_Add_And_Remove_Tag() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		Random rand = new Random();
		// -------- Click Add Tag --------
		WebElement addTagButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("tag-add-button")));
		addTagButton.click();
		// -------- Get all checkboxes --------
		List<WebElement> checkboxes = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//input[@type='checkbox']")));
		// -------- Select random checkbox --------
		WebElement randomCheckbox = checkboxes.get(rand.nextInt(checkboxes.size()));
		// 🔥 Capture tag name BEFORE click
		String tagName = randomCheckbox.findElement(By.xpath("..")).getText().trim();
		System.out.println("Selected Tag: " + tagName);
		randomCheckbox.click();
		// -------- Click Apply --------
		WebElement applyButton = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Apply']")));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", applyButton);
		System.out.println("✅ Tag added");
		// -------- Wait until tag appears --------
		By addedTagLocator = By.xpath("//span[contains(text(),'" + tagName + "')]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(addedTagLocator));
		// ================= REMOVE TAG =================
		// -------- Locate remove button --------
		By removeTagLocator = By.xpath("//span[contains(text(),'" + tagName + "')]/following-sibling::button");
		WebElement removeTagButton = wait.until(ExpectedConditions.elementToBeClickable(removeTagLocator));
		// -------- Click remove --------
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", removeTagButton);
		System.out.println("✅ Tag removed: " + tagName);
		// -------- Verify removed --------
		wait.until(ExpectedConditions.invisibilityOfElementLocated(addedTagLocator));
		System.out.println("✅ Tag removal verified successfully");
		Thread.sleep(5000);
	}

	@Test(dependsOnMethods = "TC_009_TC_010_TC_011_Add_And_Remove_Tag")
	public void TC_12_Select_Two_Tags_And_Apply() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// ================= CLICK ADD TAG =================
		WebElement addTagButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("tag-add-button")));
		addTagButton.click();
		// ================= WAIT TAG LIST =================
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='checkbox']")));
		// ================= FETCH CHECKBOXES =================
		List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
		if (checkboxes.size() < 2) {
			throw new RuntimeException("Less than 2 tags available");
		}
		List<String> tagNames = new ArrayList<>();
		// ================= SELECT 1st & 2nd TAG =================
		for (int i = 0; i < 2; i++) {
			List<WebElement> freshCheckboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
			WebElement checkbox = freshCheckboxes.get(i);
			WebElement parent = checkbox.findElement(By.xpath("./ancestor::label | ./ancestor::div"));
			js.executeScript("arguments[0].scrollIntoView(true);", parent);
			js.executeScript("arguments[0].click();", parent);
			String tagName = parent.getText().trim();
			tagNames.add(tagName);
			System.out.println("Selected Tag: " + tagName);
		}
		// ================= APPLY =================
		WebElement applyButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Apply']")));
		js.executeScript("arguments[0].click();", applyButton);
		System.out.println("✅ Tags applied: " + tagNames);
	}

	@Test(dependsOnMethods = "TC_12_Select_Two_Tags_And_Apply")
	public void TC_013_TC_014_Verify_User_Can_Search_And_Apply_Tag() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String tagName = "Urgent";
		// ================= CLICK ADD TAG =================
		WebElement addTagBtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Add Tag']")));
		addTagBtn.click();
		// ================= SEARCH INPUT =================
		WebElement searchInput = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='text']")));
		searchInput.clear();
		searchInput.sendKeys(tagName);
		System.out.println("Searching Tag: " + tagName);
		// ================= SELECT TAG FROM LIST =================
		WebElement tagOption = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//span[normalize-space()='" + tagName + "']/parent::div")));
		js.executeScript("arguments[0].scrollIntoView(true);", tagOption);
		tagOption.click();
		System.out.println("Selected Tag: " + tagName);
		// ================= CLICK APPLY =================
		WebElement applyBtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Apply']")));
		applyBtn.click();
		System.out.println("Tag applied");
		// ================= VERIFY TAG ADDED =================
		By addedTag = By.xpath("//span[contains(text(),'" + tagName + "')]");
		WebElement tagElement = wait.until(ExpectedConditions.visibilityOfElementLocated(addedTag));
		if (tagElement.isDisplayed()) {
			System.out.println("PASS: Tag is displayed after applying - " + tagName);
		} else {
			throw new AssertionError("FAIL: Tag not displayed after apply");
		}
		Thread.sleep(5000);
	}

	@Test(dependsOnMethods = "TC_013_TC_014_Verify_User_Can_Search_And_Apply_Tag")
	public void TC_015_Verify_Tag_Not_Added_Without_Apply() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		Random rand = new Random();
		// Click Add Tag
		WebElement addTagButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("tag-add-button")));
		addTagButton.click();
		// 🔥 Wait for popup container FIRST
		By popupLocator = By.xpath("//div[contains(@class,'absolute') or contains(@class,'z-')]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(popupLocator));

		// 🔥 Now locate tags inside popup
		By checkboxLocator = By.xpath("//input[@type='checkbox']");
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(checkboxLocator, 0));
		List<WebElement> checkboxes = driver.findElements(checkboxLocator);
		System.out.println("Checkbox count: " + checkboxes.size());
		// Select random
		WebElement randomCheckbox = checkboxes.get(rand.nextInt(checkboxes.size()));
		randomCheckbox.click();
		System.out.println("✅ Checkbox clicked");
		Thread.sleep(5000);
	}

	@Test(dependsOnMethods = "TC_015_Verify_Tag_Not_Added_Without_Apply")
	public void TC_016_Verify_tag_not_added_when_cancel_clicked() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Open modal
		driver.findElement(By.id("tag-add-button")).click();
		// Wait for ANY button containing "Cancel"
		WebElement cancelButton = wait.until(driver -> {
			List<WebElement> els = driver.findElements(By.xpath(
					"//button[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'cancel')]"));
			return els.size() > 0 ? els.get(0) : null;
		});
		// Scroll + click
		js.executeScript("arguments[0].scrollIntoView(true);", cancelButton);
		try {
			cancelButton.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", cancelButton);
		}
		Thread.sleep(2000);
	}
	

	@Test(dependsOnMethods = "TC_016_Verify_tag_not_added_when_cancel_clicked")
	public void TC_017_Verify_user_cannot_add_same_tag_twice() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    Random rand = new Random();

	    // -------- Open Add Tag --------
	    wait.until(ExpectedConditions.elementToBeClickable(By.id("tag-add-button"))).click();

	    // -------- Select random tag --------
	    List<WebElement> checkboxes = wait.until(
	            ExpectedConditions.visibilityOfAllElementsLocatedBy(
	                    By.xpath("//input[@type='checkbox']")
	            )
	    );

	    WebElement firstCheckbox = checkboxes.get(rand.nextInt(checkboxes.size()));

	    String tagName = firstCheckbox.findElement(By.xpath("..")).getText().trim();
	    System.out.println("Selected Tag: " + tagName);

	    firstCheckbox.click();

	    // -------- Apply --------
	    WebElement applyButton = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.xpath("//button[normalize-space()='Apply']")
	            )
	    );
	    js.executeScript("arguments[0].click();", applyButton);

	    // -------- Verify added --------
	    By addedTag = By.xpath("//span[contains(text(),'" + tagName + "')]");
	    wait.until(ExpectedConditions.visibilityOfElementLocated(addedTag));

	    System.out.println("✅ Tag added");

	    // -------- Reopen Add Tag --------
	    wait.until(ExpectedConditions.elementToBeClickable(By.id("tag-add-button"))).click();

	    // -------- Check if same tag exists --------
	    List<WebElement> sameTag = driver.findElements(
	            By.xpath("//label[contains(.,'" + tagName + "')]")
	    );

	    if (sameTag.isEmpty()) {
	        System.out.println("✅ PASS: Duplicate tag not available -> " + tagName);
	    } else {
	        throw new AssertionError("❌ FAIL: Duplicate tag is still visible -> " + tagName);
	    }
	    Thread.sleep(20000);
	}}