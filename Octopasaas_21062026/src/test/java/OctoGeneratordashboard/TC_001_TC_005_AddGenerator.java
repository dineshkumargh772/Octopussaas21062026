package OctoGeneratordashboard;

import java.time.Duration;
import java.util.List;
import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import com.Octopussaas.ObjectRepository.GeneratorDashboard;

public class TC_001_TC_005_AddGenerator extends Baseclass {

    // ✅ Shared across all tests in this class
    private static String createdGeneratorName = "";

    // ==================== TC_001 ====================
    @Test(priority = 1)
    public void TC_001() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

        GeneratorDashboard gd = new GeneratorDashboard(driver);
        Thread.sleep(15000);

        gd.getAddnew().click();
        gd.getGenerator().click();
        Thread.sleep(2000);

        // -------- Generator Name --------
        int randomNumber = (int) (Math.random() * 10000);
        String generatorName = "Generator_" + randomNumber;
        createdGeneratorName = generatorName; // ✅ store for TC_002 and TC_003
        System.out.println("✅ Generator created: " + createdGeneratorName);
        gd.getEnterGeneratorName().sendKeys(generatorName);
        gd.getAddnewGen().click();
        Thread.sleep(70000);

        // -------- Step 1: Street --------
        String streetValue = "245 E 6th St";
        WebElement street = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("serviceAddress-street")));
        street.clear();
        street.sendKeys(streetValue);
        Thread.sleep(2000);

        // -------- Step 1a: Select random dropdown option --------
        List<WebElement> suggestions = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.xpath("//div[contains(@class,'cursor-pointer') and contains(@class,'px-4')]"), 0));
        suggestions = driver.findElements(By.xpath("//div[contains(@class,'cursor-pointer') and contains(@class,'px-4')]"));
        int randomIndex = new Random().nextInt(suggestions.size());
        WebElement selected = suggestions.get(randomIndex);
        System.out.println("✅ Selecting: " + selected.getText().trim());
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", selected);
        Thread.sleep(2000);

        // -------- Step 1b: Click outside to auto-save --------
        ((JavascriptExecutor) driver).executeScript("document.body.click();");
        Thread.sleep(2000);

        // -------- Step 3: Random Email --------
        String randomEmail = "testuser" + (int) (Math.random() * 100000) + "@mailtest.com";
        WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='serviceAddress-email']")));
        email.clear();
        email.sendKeys(randomEmail);
        System.out.println("✅ Email entered: " + randomEmail);
       
        // -------- Step 4: Random 10-digit Phone --------
        String randomPhone = "9" + String.format("%09d", (long) (Math.random() * 1_000_000_000L));
        WebElement phone = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='serviceAddress-phone']")));
        phone.sendKeys(randomPhone);
        System.out.println("✅ Phone entered: " + randomPhone);
     

        // -------- Step 5: Random 5-digit Phone Ext --------
        String randomExt = String.format("%05d", (int) (Math.random() * 100000));
        WebElement phoneExt = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='serviceAddress-phone-ext']")));
        phoneExt.sendKeys(randomExt);
        System.out.println("✅ Phone Ext entered: " + randomExt);
        WebElement body = driver.findElement(By.tagName("body"));
        body.click();
       
        
        // -------- Step 6: Copy to Billing Information --------
        WebElement copyButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(@class,'enabled:hover:text-primary')]")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", copyButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", copyButton);
        System.out.println("✅ Copy to Billing Information clicked");
        Thread.sleep(10000);

        // -------- Monday Opening Time --------
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Monday Opening Time']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='8:00 AM']"))).click();

        // -------- Monday Lunch Start Time --------
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Monday Lunch Start Time']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='12:00 PM']"))).click();

        // -------- Monday Lunch End Time --------
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Monday Lunch End Time']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='1:00 PM']"))).click();

        // -------- Monday Closing Time --------
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Monday Closing Time']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='5:00 PM']"))).click();
        Thread.sleep(5000);

        // -------- Copy Monday to all days --------
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[contains(@class,'w-1/4') and contains(@class,'justify-center')])[1]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[contains(@class,'w-1/4') and contains(@class,'justify-center')])[4]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[contains(@class,'w-1/4') and contains(@class,'justify-center')])[6]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[contains(@class,'w-1/4') and contains(@class,'justify-center')])[8]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[contains(@class,'w-1/4') and contains(@class,'justify-center')])[10]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[contains(@class,'w-1/4') and contains(@class,'justify-center')])[12]"))).click();
        Thread.sleep(1000);

       

     
    }

    // ==================== TC_002 ====================
    @Test(dependsOnMethods = "TC_001")
    public void TC_002() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

        // -------- Click parent generator input --------
        WebElement parentInput = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@placeholder='Add parent generator']")));
        parentInput.click();

        // -------- Wait for dropdown options --------
        List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.xpath("//li[@role='option']")));

        // -------- Select random option --------
        if (!options.isEmpty()) {
            Random rand = new Random();
            WebElement randomOption = options.get(rand.nextInt(options.size()));
            String selectedParent = randomOption.getText();
            System.out.println("✅ Selected Parent Account: " + selectedParent);
            randomOption.click();
            Thread.sleep(40000);
        }
        
     // -------- Step 7: Contracted Checkbox --------
        By checkboxBy = By.xpath("//div[@role='checkbox']");

        // wait until checkbox is visible
        WebElement checkbox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(checkboxBy));

        // scroll to checkbox
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", checkbox);

        // click checkbox
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", checkbox);

        System.out.println("✅ Contracted checkbox clicked");

        // -------- Confirm YES on modal --------
        WebElement yesBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Yes']")));
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", yesBtn);
        System.out.println("✅ Clicked YES");
        Thread.sleep(60000);

        // -------- Click Generator Dashboard link --------
        WebElement dashboardLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href,'generator-dashboard')]")));
        dashboardLink.click();
        System.out.println("✅ Navigated to Generator Dashboard");
        Thread.sleep(20000);
    }

    // ==================== TC_003 / TC_004 / TC_005 ====================
    @Test(dependsOnMethods = "TC_002")
    public void TC_003_TC_004_TC_005_EndToEnd() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        Random rand = new Random();

        System.out.println("🔍 Searching for generator: " + createdGeneratorName);

        if (createdGeneratorName == null || createdGeneratorName.isEmpty()) {
            throw new RuntimeException("❌ createdGeneratorName is empty! TC_001 may have failed.");
        }

        // -------- Navigate to Generator Management --------
     // -------- Step 1: Click Generator Management --------
     		WebElement generatorManagement = wait.until(
     				ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),'Generator Management')]")));
     		((JavascriptExecutor) driver).executeScript("arguments[0].click();", generatorManagement);
     		System.out.println("✅ Generator Management clicked");
     		Thread.sleep(2000);
        System.out.println("✅ Generator Management clicked");

        // -------- Wait for generator list --------
        wait.until(driver -> driver.findElements(By.xpath(
                "//a[contains(@href,'/admin/generators/') and contains(@href,'generator-dashboard')]"))
                .size() > 0);
        Thread.sleep(20000);

     // -------- Search Generator --------
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Search by Name, Phone Number, Email, or Address']")));
        searchInput.clear();
        searchInput.sendKeys(createdGeneratorName);
        Thread.sleep(2000);

        // -------- Wait for orange highlighted result --------
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//mark[contains(@class,'bg-orange-300')]")));

        // -------- Click the orange highlighted result (TC_003 - exact match only) --------
        WebElement orangeResult = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//mark[contains(@class,'bg-orange-300') and contains(@class,'font-semibold') " +
                        "and text()='" + createdGeneratorName + "']/ancestor::a")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", orangeResult);
        orangeResult.click();
        Thread.sleep(2000);

        // -------- Wait for filtered results --------
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.xpath("//a[contains(@href,'/generator-dashboard')]"), 0));

        // -------- Get generator list --------
        List<WebElement> generatorLinks = driver.findElements(
                By.xpath("//a[contains(@href,'/generator-dashboard')]"));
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
        Thread.sleep(2000);

        // ================== CHILD DROPDOWN ==================
        List<WebElement> childDropdownList = driver.findElements(By.id("child-dropdown-button"));
        if (!childDropdownList.isEmpty()) {
            WebElement childDropdownButton = childDropdownList.get(0);
            wait.until(ExpectedConditions.visibilityOf(childDropdownButton));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", childDropdownButton);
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

            if (!displayedAccountName.contains(selectedChildName)) {
                throw new AssertionError("❌ Account information NOT updated after selecting child!");
            }
            System.out.println("✅ Account information updated correctly");

        } else {
            System.out.println("⚠ No child dropdown available for selected generator");
            Thread.sleep(2000);
        }

        
    }}
