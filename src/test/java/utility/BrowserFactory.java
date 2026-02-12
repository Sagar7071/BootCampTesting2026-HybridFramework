package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class BrowserFactory {

	WebDriver driver = null;
	@Test
	public static WebDriver BrowserOptions(WebDriver driver, String browserName, String AppUrl) {

		if (browserName.equalsIgnoreCase("Chrome") || browserName.equalsIgnoreCase("GC")
				|| browserName.equalsIgnoreCase("Google Chrome")) {

			System.setProperty("webdriver.chrome.driver", "./BrowserDrivers/chromedriver.exe");
			driver = new ChromeDriver();

		} else if (browserName.equalsIgnoreCase("FF") || browserName.equalsIgnoreCase("Firefox")
				|| browserName.equalsIgnoreCase("Mozila")) {

			System.setProperty("webdriver.chrome.driver", "./BrowserDrivers/geckodriver.exe");
			driver = new FirefoxDriver();

		} else if (browserName.equalsIgnoreCase("Edge") || browserName.equalsIgnoreCase("EG")
				|| browserName.equalsIgnoreCase("Microsoft Edge")) {

			System.setProperty("webdriver.chrome.driver", "./BrowserDrivers/msedgedriver.exe");
			driver = new EdgeDriver();

		} else {

			System.out.println("Sorry this browser do not support");
			
		}

		//driver.manage().timeouts().pageLoadTimeout(20,TimeUnit.SECONDS);
		driver.get(AppUrl);
        driver.manage().window().maximize();
        
        //driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		return driver;

	}

	public static void closeBrowser(WebDriver driver) {

		driver.quit();

	}
}