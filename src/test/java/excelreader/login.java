package excelreader;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import POM.loginpom;

public class login {
   

	
	
	static loginpom obj;
	
	
	@DataProvider(name="logindataprovider") 
	 public static Object[][] logindata() throws IOException {
		 return  ExcelDataProvider.getExcelData();
		
	 }
	
	@Test(dataProvider = "logindataprovider")
	public static void login(String user,String pass) {
	 WebDriver driver=driversetup.getDriver();
	 driver.get("https://www.saucedemo.com/");
	 driver.manage().window().maximize(); 
	 obj= new loginpom(driver);
	obj.entervalues(user, pass);
	 obj.clicksubmit();
	 
	
	 
	}
	
	
	 
}
