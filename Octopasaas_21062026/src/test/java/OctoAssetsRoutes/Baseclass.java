package OctoAssetsRoutes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeSuite;

import OctoGeneratordashboard.Drivermanager;

public class Baseclass {

	protected static WebDriver driver; // ✅ FIXED

	@BeforeSuite
	public void setUp() throws InterruptedException {

		driver = Drivermanager.getDriver();

		driver.get("https://dev.octopussaas.com");

		driver.findElement(By.xpath("//input[@placeholder='Enter your email address']")).sendKeys("henry@test.com");

		driver.findElement(By.xpath("//input[@placeholder='Enter password']")).sendKeys("Nayan123!@");
		
//		driver.get("https://staging.octopussaas.com/auth");
//
//		driver.findElement(By.xpath("//input[@placeholder='Enter your email address']")).sendKeys("priyamv@pravaahconsulting.com");
//
//		driver.findElement(By.xpath("//input[@placeholder='Enter password']")).sendKeys("12345678");

		driver.findElement(By.xpath("//button[contains(text(),'Log In')]")).click();
	}
}