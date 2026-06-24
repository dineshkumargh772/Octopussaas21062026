package OctoGeneratordashboard;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Drivermanager {

    public static WebDriver getDriver() {

        WebDriverManager.chromedriver()
                .cachePath("C:\\WebDrivers\\")  // ✅ safe location
                .setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");

        return new ChromeDriver(options);
    }
}

























//package OctoGeneratordashboard;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//
//public class Drivermanager {
//
//    private static WebDriver driver;
//
//    public static WebDriver getDriver(String browser) {
//
//        if (driver == null) {
//
//            if (browser.equalsIgnoreCase("chrome")) {
//                driver = new ChromeDriver();
//            } else if (browser.equalsIgnoreCase("edge")) {
//                driver = new EdgeDriver();
//            } else {
//                throw new RuntimeException("Invalid browser: " + browser);
//            }
//
//            driver.manage().window().maximize();
//        }
//		return driver;
//
//    }
//}
//
