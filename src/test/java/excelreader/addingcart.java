package excelreader;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import POM.addingcartPOM;

public class addingcart {

	addingcartPOM obj;
	
	@Test(dependsOnMethods = "login",groups="hello")
	public void addtocart() {
		WebDriver driver=driversetup.getDriver();
		obj=new addingcartPOM(driver);
		obj.addtocart();
		
		
	}
}
