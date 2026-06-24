

package OctoGeneratordashboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Octopussaas.ObjectRepository.GeneratorDashboard;
import com.Octopussaass.WebdriverUtility.utilityclassobject;
import com.aventstack.extentreports.Status;
@Listeners(ListnerUtility.ListnerUilityImp.class)

public class Demo_GD

{
	@Test
	public void TC_001() throws InterruptedException {
		WebDriver driver;
		String url = "https://dev.octopussaas.com/admin";
		String emailId = "henry@test.com";
		String passwordText = "Nayan123!@";
		
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Enter your email address']")).sendKeys(emailId);
		driver.findElement(By.xpath("//input[@placeholder='Enter password']")).sendKeys(passwordText);
		driver.findElement(By.xpath("//button[contains(text(),'Log In')]")).click();
		System.out.println("Login successful!");
		Thread.sleep(10000);
		
		
		
		
	
GeneratorDashboard gd = new GeneratorDashboard(driver);
gd.getAddnew().click();
Thread.sleep(2000);
gd.getGenerator().click();
driver.quit();
System.out.println("Exit from application");
utilityclassobject.gettest().log(Status.INFO, "Successfully exit");
	}
}
