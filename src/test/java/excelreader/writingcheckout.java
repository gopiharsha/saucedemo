package excelreader;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import POM.writingcheckoutPOM;


public class writingcheckout {

	writingcheckoutPOM obj;
	

    @Test
    public void testWritingCheckout() {
        WebDriver driver = driversetup.getDriver();
        obj=new writingcheckoutPOM(driver);

        
        System.out.println("Titles: " +obj.gettitles());
        System.out.println("Prices: " +obj.getprices());

        excelwriter e = new excelwriter();
        e.writing(obj.gettitles(), obj.getprices(), "product.xlsx");

        
    }
}
