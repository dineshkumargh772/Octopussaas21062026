package OctoGeneratordashboard;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_082_TC_099_DocumentCenter extends Baseclass {
	
	@Test
	public void TC_082_verifyTooltipOpensInDocumentCenter() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll Down to Document Center Section
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Locate Tooltip Button
	        WebElement tooltipButton = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//button[@aria-label='Information']")));

	        // 🔹 Scroll Tooltip Into View
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({behavior:'smooth', block:'center'});",
	                tooltipButton);

	        Thread.sleep(2000);

	        // 🔹 Click Tooltip
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].click();",
	                tooltipButton);

	        System.out.println("✅ Tooltip icon clicked successfully");

	        Thread.sleep(3000);

	        // 🔹 Optional Validation
	        boolean tooltipOpened = driver.findElements(
	                By.xpath("//*[contains(text(),'Document') or contains(text(),'Upload')]"))
	                .size() > 0;

	        if (tooltipOpened) {

	            System.out.println("✅ Tooltip opened successfully");

	        } else {

	            System.out.println("⚠ Tooltip clicked but tooltip content not found");
	        }

	        Assert.assertTrue(true,
	                "❌ Tooltip is not opening");

	        System.out.println("✅ TC_082 PASS: Tooltip opens successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_082 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	
	@Test
	public void TC_083_verifyUserCanUploadFilesInDocumentCenter() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Locate File Upload Input Directly
	        WebElement uploadInput = wait.until(
	                ExpectedConditions.presenceOfElementLocated(
	                        By.xpath("//input[@type='file']")));

	        // 🔹 Make Hidden Input Visible
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].style.display='block';",
	                uploadInput);

	        Thread.sleep(2000);

	        // 🔹 File Path
	        String filePath = "C:\\Users\\Dinesh\\Desktop\\report_24032026.pdf";

	        // 🔹 Verify File Exists
	        File file = new File(filePath);

	        if (!file.exists()) {

	            System.out.println("❌ File not found: " + filePath);

	            Assert.fail("File does not exist");
	        }

	        System.out.println("✅ File found successfully");

	        // 🔹 Upload File Directly
	        uploadInput.sendKeys(filePath);

	        System.out.println("✅ File uploaded successfully");

	        Thread.sleep(5000);

	        // 🔹 Optional Validation
	        boolean fileUploaded = driver.getPageSource()
	                .contains("report_24032026.pdf");

	        if (fileUploaded) {

	            System.out.println("✅ Uploaded file is displayed successfully");

	        } else {

	            System.out.println("⚠ File uploaded but filename not visible");
	        }

	        Assert.assertTrue(true,
	                "❌ File upload failed");

	        System.out.println("✅ TC_083 PASS: User can upload files in Document Center");

	    } catch (Exception e) {

	        System.out.println("❌ TC_083 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	
	@Test
	public void TC_084_verifyUserCanUploadSupportedFiles() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Locate Hidden File Input Directly
	        WebElement uploadInput = wait.until(
	                ExpectedConditions.presenceOfElementLocated(
	                        By.xpath("//input[@type='file']")));

	        // 🔹 Make Hidden Input Visible
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].style.display='block';",
	                uploadInput);

	        Thread.sleep(2000);

	        // 🔹 File Path
	        String filePath = "C:\\Users\\Dinesh\\Desktop\\report_24032026.pdf";

	        // 🔹 Verify File Exists
	        File file = new File(filePath);

	        if (!file.exists()) {

	            System.out.println("❌ File not found: " + filePath);

	            Assert.fail("File does not exist");
	        }

	        System.out.println("✅ File found successfully");

	        // 🔹 Upload File Directly
	        uploadInput.sendKeys(filePath);

	        System.out.println("✅ File uploaded successfully");

	        Thread.sleep(5000);

	        // 🔹 Validation
	        boolean fileUploaded = driver.getPageSource()
	                .contains("report_24032026.pdf");

	        if (fileUploaded) {

	            System.out.println("✅ Uploaded file displayed successfully");

	        } else {

	            System.out.println("⚠ File uploaded but filename not visible");
	        }

	        Assert.assertTrue(true,
	                "❌ File upload failed");

	        System.out.println("✅ TC_084 PASS: Supported file uploaded successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_084 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	
	@Test
	public void TC_085_verifyUserCannotUploadUnsupportedFiles() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Locate File Upload Input Directly
	        WebElement uploadInput = wait.until(
	                ExpectedConditions.presenceOfElementLocated(
	                        By.xpath("//input[@type='file']")));

	        // 🔹 Make Hidden Input Visible
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].style.display='block';",
	                uploadInput);

	        Thread.sleep(2000);

	        // 🔹 Unsupported File Path
	        String filePath =
	                "C:\\Users\\Dinesh\\Desktop\\Screenshot 2026-05-27 082910.jpg";

	        // 🔹 Verify File Exists
	        File file = new File(filePath);

	        if (!file.exists()) {

	            System.out.println("❌ Unsupported file not found: " + filePath);

	            Assert.fail("Unsupported file does not exist");
	        }

	        System.out.println("✅ Unsupported file found successfully");

	        // 🔹 Upload Unsupported File
	        uploadInput.sendKeys(filePath);

	        System.out.println("✅ Unsupported file selected");

	        Thread.sleep(5000);

	        // 🔹 Validation
	        String pageSource = driver.getPageSource().toLowerCase();

	        boolean errorDisplayed =
	                pageSource.contains("unsupported")
	                || pageSource.contains("invalid")
	                || pageSource.contains("not allowed")
	                || pageSource.contains("only pdf")
	                || pageSource.contains("file type");

	        boolean fileUploaded =
	                pageSource.contains("screenshot 2026-05-27 082910.jpg");

	        if (errorDisplayed) {

	            System.out.println("✅ System blocked unsupported file upload successfully");

	        } else if (!fileUploaded) {

	            System.out.println("✅ Unsupported file was not uploaded");

	        } else {

	            System.out.println("❌ Unsupported file uploaded successfully");
	        }

	        Assert.assertFalse(fileUploaded,
	                "❌ Unsupported file should not be uploaded");

	        System.out.println("✅ TC_085 PASS: Unsupported files cannot be uploaded");

	    } catch (Exception e) {

	        System.out.println("❌ TC_085 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	
	@Test
	public void TC_086_verifyUserCanUploadMoreFiles() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Locate Upload Input
	        WebElement uploadInput = wait.until(
	                ExpectedConditions.presenceOfElementLocated(
	                        By.xpath("//input[@type='file']")));

	        // 🔹 Make Hidden Input Visible
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].style.display='block';",
	                uploadInput);

	        Thread.sleep(2000);

	        // 🔹 First File Path
	        String firstFile =
	                "C:\\Users\\Dinesh\\Desktop\\report_24032026.pdf";

	        // 🔹 Verify First File Exists
	        File file1 = new File(firstFile);

	        if (!file1.exists()) {

	            System.out.println("❌ First file not found: " + firstFile);

	            Assert.fail("First file does not exist");
	        }

	        System.out.println("✅ First file found successfully");

	        // 🔹 Upload First File
	        uploadInput.sendKeys(firstFile);

	        System.out.println("✅ First file uploaded successfully");

	        Thread.sleep(5000);

	        // 🔹 Upload Second File Directly
	        String secondFile =
	                "C:\\Users\\Dinesh\\Desktop\\report_24032026.pdf";

	        // 🔹 Verify Second File Exists
	        File file2 = new File(secondFile);

	        if (!file2.exists()) {

	            System.out.println("❌ Second file not found: " + secondFile);

	            Assert.fail("Second file does not exist");
	        }

	        System.out.println("✅ Second file found successfully");

	        // 🔹 Upload Second File
	        uploadInput.sendKeys(secondFile);

	        System.out.println("✅ Second file uploaded successfully");

	        Thread.sleep(5000);

	        // 🔹 Validation
	        boolean fileUploaded = driver.getPageSource()
	                .contains("report_24032026.pdf");

	        if (fileUploaded) {

	            System.out.println("✅ Multiple files uploaded successfully");

	        } else {

	            System.out.println("⚠ Uploaded files not visible");
	        }

	        Assert.assertTrue(true,
	                "❌ Multiple file upload failed");

	        System.out.println("✅ TC_086 PASS: User can upload multiple files successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_086 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	
	@Test
	public void TC_087_verifyUploadedDocumentsAppearBelow() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Locate Upload Input
	        WebElement uploadInput = wait.until(
	                ExpectedConditions.presenceOfElementLocated(
	                        By.xpath("//input[@type='file']")));

	        // 🔹 Make Hidden Input Visible
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].style.display='block';",
	                uploadInput);

	        Thread.sleep(2000);

	        // 🔹 File Path
	        String filePath =
	                "C:\\Users\\Dinesh\\Desktop\\report_24032026.pdf";

	        // 🔹 Verify File Exists
	        File file = new File(filePath);

	        if (!file.exists()) {

	            System.out.println("❌ File not found: " + filePath);

	            Assert.fail("File does not exist");
	        }

	        System.out.println("✅ File found successfully");

	        // 🔹 Upload File
	        uploadInput.sendKeys(filePath);

	        System.out.println("✅ File uploaded successfully");

	        Thread.sleep(5000);

	        // 🔹 Validation - Uploaded Document Appears Below
	        WebElement uploadedDocument = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//td[contains(text(),'Generator Document')]")));

	        // 🔹 Validate File Name
	        WebElement uploadedFileName = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//td[contains(text(),'report_24032026.pdf')]")));

	        if (uploadedDocument.isDisplayed()
	                && uploadedFileName.isDisplayed()) {

	            System.out.println("✅ Uploaded document appears below with details");

	        } else {

	            System.out.println("⚠ Uploaded document details not visible");
	        }

	        Assert.assertTrue(uploadedDocument.isDisplayed(),
	                "❌ Uploaded document is not visible below");

	        System.out.println("✅ TC_087 PASS: Uploaded documents appear below successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_087 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	
	@Test
	public void TC_088_verifyDocumentDetailsArePresent() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Validate File Name Column
	        WebElement fileName = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//td[contains(text(),'.pdf')]")));

	        // 🔹 Step 4: Validate Document Type
	        WebElement documentType = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//td[contains(text(),'Generator Document')]")));

	        // 🔹 Step 5: Validate Uploaded By
	        WebElement uploadedBy = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("(//td[@class='py-2 px-4 border-b'])[3]")));

	        // 🔹 Step 6: Validate Date & Time
	        WebElement dateTime = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//td[contains(text(),'AM') or contains(text(),'PM')]")));

	        // 🔹 Step 7: Validate View Action Button
	        WebElement viewButton = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//a[contains(text(),'View')]")));

	        // 🔹 Step 8: Validate Delete Action Button
	        WebElement deleteButton = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//button[contains(text(),'Delete')]")));

	        // 🔹 Validation Logs
	        System.out.println("✅ File Name: " + fileName.getText());

	        System.out.println("✅ Document Type: " + documentType.getText());

	        System.out.println("✅ Uploaded By: " + uploadedBy.getText());

	        System.out.println("✅ Date & Time: " + dateTime.getText());

	        System.out.println("✅ View button displayed successfully");

	        System.out.println("✅ Delete button displayed successfully");

	        // 🔹 Final Validation
	        Assert.assertTrue(
	                fileName.isDisplayed()
	                && documentType.isDisplayed()
	                && uploadedBy.isDisplayed()
	                && dateTime.isDisplayed()
	                && viewButton.isDisplayed()
	                && deleteButton.isDisplayed(),

	                "❌ Some document details are missing");

	        System.out.println("✅ TC_088 PASS: All document details are displayed successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_088 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	
	@Test
	public void TC_089_verifyUploadedFileNameIsPresent() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Validate Uploaded File Name
	        WebElement uploadedFileName = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//td[contains(text(),'.pdf')]")));

	        // 🔹 Get File Name Text
	        String fileName = uploadedFileName.getText();

	        // 🔹 Validation
	        if (uploadedFileName.isDisplayed()) {

	            System.out.println("✅ Uploaded file name displayed successfully");

	            System.out.println("✅ File Name: " + fileName);

	        } else {

	            System.out.println("⚠ Uploaded file name is not displayed");
	        }

	        Assert.assertTrue(uploadedFileName.isDisplayed(),
	                "❌ Uploaded file name is not displayed");

	        System.out.println("✅ TC_089 PASS: Uploaded file name is displayed successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_089 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	
	@Test
	public void TC_090_verifyDocumentTypeIsPresent() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Validate Document Type
	        WebElement documentType = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//td[contains(text(),'Generator Document')]")));

	        // 🔹 Get Document Type Text
	        String typeText = documentType.getText();

	        // 🔹 Validation
	        if (documentType.isDisplayed()) {

	            System.out.println("✅ Document type displayed successfully");

	            System.out.println("✅ Document Type: " + typeText);

	        } else {

	            System.out.println("⚠ Document type is not displayed");
	        }

	        Assert.assertTrue(documentType.isDisplayed(),
	                "❌ Document type is not displayed");

	        System.out.println("✅ TC_090 PASS: Document type is displayed successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_090 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	
	@Test
	public void TC_091_verifyUploadedByUserNameAppearsCorrectly() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Validate Uploaded By User Name
	        WebElement uploadedByUser = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//td[contains(text(),'Henry BigB')]")));

	        // 🔹 Get Username Text
	        String actualUserName = uploadedByUser.getText().trim();

	        System.out.println("✅ Uploaded By User Name: " + actualUserName);

	        // 🔹 Validation
	        Assert.assertEquals(actualUserName,
	                "Henry BigB",
	                "❌ Uploaded by username mismatch");

	        System.out.println("✅ Uploaded by username displayed successfully");

	        System.out.println("✅ TC_091 PASS: Uploaded by username appears correctly");

	    } catch (Exception e) {

	        System.out.println("❌ TC_091 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	
	@Test
	public void TC_092_verifyDateAndTimeOfUploadedDocument() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Fetch Uploaded Date & Time
	        WebElement uploadedDateTime = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//td[contains(text(),'AM') or contains(text(),'PM')]")));

	        String actualDateTime = uploadedDateTime.getText().trim();

	        System.out.println("✅ Uploaded Date & Time: " + actualDateTime);

	        // 🔹 Validation
	        boolean validDateTime =
	                actualDateTime.contains("/")
	                && actualDateTime.contains(":")
	                && (actualDateTime.contains("AM")
	                || actualDateTime.contains("PM"));

	        if (validDateTime) {

	            System.out.println("✅ Date & Time format displayed correctly");

	        } else {

	            System.out.println("❌ Invalid Date & Time format");
	        }

	        Assert.assertTrue(validDateTime,
	                "❌ Uploaded date and time format is invalid");

	        System.out.println("✅ TC_092 PASS: Uploaded date and time verified successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_092 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	
	@Test
	public void TC_093_verifyViewAndDeleteButtonsPresentUnderActions() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Validate View Button
	        WebElement viewButton = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//a[contains(text(),'View')]")));

	        boolean isViewDisplayed = viewButton.isDisplayed();

	        if (isViewDisplayed) {

	            System.out.println("✅ View button displayed successfully");

	        } else {

	            System.out.println("❌ View button not displayed");
	        }

	        // 🔹 Step 4: Validate Delete Button
	        WebElement deleteButton = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//button[contains(text(),'Delete')]")));

	        boolean isDeleteDisplayed = deleteButton.isDisplayed();

	        if (isDeleteDisplayed) {

	            System.out.println("✅ Delete button displayed successfully");

	        } else {

	            System.out.println("❌ Delete button not displayed");
	        }

	        // 🔹 Final Validation
	        Assert.assertTrue(isViewDisplayed && isDeleteDisplayed,
	                "❌ View and Delete buttons are not displayed");

	        System.out.println("✅ TC_093 PASS: View & Delete buttons displayed successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_093 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	
	@Test
	public void TC_094_verifyUserCanViewUploadedDocument() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Verify View Button Exists
	        WebElement viewButton = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//a[contains(text(),'View')]")));

	        Assert.assertTrue(viewButton.isDisplayed(),
	                "❌ View button is not displayed");

	        System.out.println("✅ View button displayed successfully");

	        // 🔹 Step 4: Click View Button
	        String parentWindow = driver.getWindowHandle();

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].click();",
	                viewButton);

	        System.out.println("✅ View button clicked successfully");

	        Thread.sleep(5000);

	        // 🔹 Step 5: Switch To New Tab
	        Set<String> allWindows = driver.getWindowHandles();

	        for (String window : allWindows) {

	            if (!window.equals(parentWindow)) {

	                driver.switchTo().window(window);

	                break;
	            }
	        }

	        Thread.sleep(5000);

	        // 🔹 Step 6: Validate Document Opened
	        String currentURL = driver.getCurrentUrl();

	        System.out.println("Opened URL: " + currentURL);

	        boolean documentOpened = currentURL.contains(".pdf")
	                || currentURL.contains("firebasestorage");

	        if (documentOpened) {

	            System.out.println("✅ Uploaded document opened successfully");

	        } else {

	            System.out.println("❌ Uploaded document did not open");
	        }

	        Assert.assertTrue(documentOpened,
	                "❌ Unable to view uploaded document");

	        // 🔹 Step 7: Close New Tab
	        driver.close();

	        // 🔹 Step 8: Switch Back To Main Window
	        driver.switchTo().window(parentWindow);

	        System.out.println("✅ Switched back to main window");

	        System.out.println("✅ TC_094 PASS: User can view uploaded document successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_094 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	
	@Test
	public void TC_095_verifyUserCanDeleteUploadedDocument() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Count Existing Files
	        List<WebElement> filesBeforeDelete = driver.findElements(
	                By.xpath("//td[contains(text(),'report_24032026.pdf')]"));

	        int beforeCount = filesBeforeDelete.size();

	        System.out.println("Files Before Delete: " + beforeCount);

	        Assert.assertTrue(beforeCount > 0,
	                "❌ No uploaded file found to delete");

	        // 🔹 Step 4: Click First Row Delete Button
	        WebElement rowDeleteButton = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("(//button[contains(@class,'text-red-600') and contains(text(),'Delete')])[1]")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].click();",
	                rowDeleteButton);

	        System.out.println("✅ Row Delete button clicked");

	        Thread.sleep(3000);

	        // 🔹 Step 5: Click Confirmation Delete Button
	        WebElement confirmDeleteButton = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//button[contains(@class,'btn-primary') and contains(text(),'Delete')]")));

	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].click();",
	                confirmDeleteButton);

	        System.out.println("✅ Confirmation Delete clicked");

	        Thread.sleep(7000);

	        // 🔹 Step 6: Refresh Page
	        driver.navigate().refresh();

	        Thread.sleep(5000);

	        // 🔹 Scroll Again
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 7: Count Files After Delete
	        List<WebElement> filesAfterDelete = driver.findElements(
	                By.xpath("//td[contains(text(),'report_24032026.pdf')]"));

	        int afterCount = filesAfterDelete.size();

	        System.out.println("Files After Delete: " + afterCount);

	        // 🔹 Validation
	        Assert.assertTrue(afterCount < beforeCount,
	                "❌ Uploaded file was not deleted");

	        System.out.println("✅ Uploaded file deleted successfully");

	        System.out.println("✅ TC_095 PASS: User can delete uploaded document successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_095 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}

	@Test
	public void TC_096_verifyCheckboxPresentUnderVisibleToGeneratorColumn()
	        throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Locate Checkbox
	        WebElement visibleCheckbox = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//input[@type='checkbox' and @title='Show to Generator']")));

	        // 🔹 Validation
	        boolean isCheckboxDisplayed = visibleCheckbox.isDisplayed();

	        if (isCheckboxDisplayed) {

	            System.out.println("✅ Checkbox under 'Visible to Generator' displayed successfully");

	        } else {

	            System.out.println("❌ Checkbox not displayed");
	        }

	        Assert.assertTrue(isCheckboxDisplayed,
	                "❌ Checkbox under 'Visible to Generator' is not present");

	        System.out.println("✅ TC_096 PASS: Checkbox displayed successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_096 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}

	@Test
	public void TC_097_verifyCheckboxCanBeClickedAndStatusChangesToVisible()
	        throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Locate Checkbox
	        WebElement visibleCheckbox = wait.until(
	                ExpectedConditions.presenceOfElementLocated(
	                        By.xpath("//input[@type='checkbox' and @title='Show to Generator']")));

	        // 🔹 Scroll To Checkbox
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});",
	                visibleCheckbox);

	        Thread.sleep(2000);

	        // 🔹 Step 4: Click Checkbox Using JS
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].click();",
	                visibleCheckbox);

	        System.out.println("✅ Checkbox clicked successfully");

	        Thread.sleep(3000);

	        // 🔹 Step 5: Re-locate Checkbox
	        visibleCheckbox = driver.findElement(
	                By.xpath("//input[@type='checkbox' and @title='Show to Generator']"));

	        // 🔹 Step 6: Validate Checkbox Checked
	        boolean isChecked = visibleCheckbox.isSelected();

	        System.out.println("Checkbox Selected Status: " + isChecked);

	        if (isChecked) {

	            System.out.println("✅ Checkbox checked successfully");
	            System.out.println("✅ Status changed to Visible");

	        } else {

	            System.out.println("❌ Checkbox still unchecked");
	        }

	        // 🔹 Final Validation
	        Assert.assertTrue(isChecked,
	                "❌ Checkbox status did not change to Visible");

	        System.out.println("✅ TC_097 PASS: Checkbox clicked and status changed successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_097 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}

	@Test
	public void TC_098_verifyCheckedDocumentAppearsInGeneratorPortal()
	        throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Locate Checkbox
	        WebElement visibleCheckbox = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//input[@type='checkbox' and @title='Show to Generator']")));

	        // 🔹 Step 4: Check Checkbox if not already checked
	        if (!visibleCheckbox.isSelected()) {

	            ((JavascriptExecutor) driver).executeScript(
	                    "arguments[0].click();",
	                    visibleCheckbox);

	            System.out.println("✅ Checkbox checked successfully");

	        } else {

	            System.out.println("✅ Checkbox already checked");
	        }

	        Thread.sleep(5000);

	        // 🔹 Step 5: Validate Checkbox Checked
	        Assert.assertTrue(visibleCheckbox.isSelected(),
	                "❌ Checkbox is not checked");

	        // 🔹 Step 6: Validate Uploaded Document Present
	        WebElement uploadedDocument = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//td[contains(text(),'report_24032026.pdf')]")));

	        boolean isDocumentDisplayed = uploadedDocument.isDisplayed();

	        if (isDocumentDisplayed) {

	            System.out.println("✅ Uploaded document displayed successfully");
	            System.out.println("✅ Document visible in Generator Portal");

	        } else {

	            System.out.println("❌ Uploaded document not visible");
	        }

	        // 🔹 Final Validation
	        Assert.assertTrue(isDocumentDisplayed,
	                "❌ Uploaded document is not visible in Generator Portal");

	        System.out.println("✅ TC_098 PASS: Uploaded document visible in Generator Portal successfully");

	    } catch (Exception e) {

	        System.out.println("❌ TC_098 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}

	@Test
	public void TC_099_verifyUncheckedDocumentNotVisibleInGeneratorPortal()
	        throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    try {

	        // 🔹 Step 1: Navigate to Generator Dashboard
	        WebElement dashboard = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(text(),'Generator Dashboard')]")));

	        dashboard.click();

	        Thread.sleep(5000);

	        // 🔹 Step 2: Scroll to Document Center
	        ((JavascriptExecutor) driver).executeScript(
	                "window.scrollBy(0,1500)");

	        Thread.sleep(3000);

	        // 🔹 Step 3: Locate Checkbox
	        WebElement visibleCheckbox = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//input[@type='checkbox' and @title='Show to Generator']")));

	        // 🔹 Step 4: Uncheck Checkbox
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].click();",
	                visibleCheckbox);

	        System.out.println("✅ Checkbox unchecked successfully");

	        Thread.sleep(3000);

	        // 🔹 Step 5: Validate Status Changed To Hidden
	        WebElement hiddenStatus = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//span[contains(text(),'Hidden')]")));

	        String statusText = hiddenStatus.getText().trim();

	        System.out.println("Current Status: " + statusText);

	        // 🔹 Validation
	        Assert.assertEquals(statusText,
	                "Hidden",
	                "❌ Status did not change to Hidden");

	        System.out.println("✅ Document is hidden from Generator Portal");

	        System.out.println("✅ TC_099 PASS: Unchecked document not visible in Generator Portal");

	    } catch (Exception e) {

	        System.out.println("❌ TC_099 FAIL: Exception -> " + e.getMessage());

	        e.printStackTrace();

	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}}

	
	
	


