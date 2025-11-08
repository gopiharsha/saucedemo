package excelreader;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

//...
public class driversetup {

	public static WebDriver driver; // static is correct
	
	@BeforeTest
	@Parameters({"browsers"})
	public void setup(String browsers) {
		// FIX 1: Use equalsIgnoreCase
		if(browsers.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
			
         // Best Practice
		}
		// FIX 1: Use equalsIgnoreCase
		else if(browsers.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		
		}
	}
	
	@AfterSuite
	public void teardown() {
		// FIX 2: Add null check
     if (driver != null) { 
		    driver.quit();
     }
	}
	
 // FIX 3: Ensure 'static' is explicitly on the method
	public static WebDriver getDriver() { 
		return driver;
	}
}