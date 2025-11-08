package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class addingcartPOM {

	WebDriver driver;
	public addingcartPOM(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	WebElement item1;
	
	@FindBy(id="add-to-cart-sauce-labs-bike-light")
	WebElement item2;
	
	@FindBy(id="add-to-cart-sauce-labs-bolt-t-shirt")
	WebElement item3;
	
	@FindBy(xpath="//a[@class=\"shopping_cart_link\"]")
	WebElement nextpage;
	
	public void addtocart() {
		item1.click();
		item2.click();
		item3.click();
		nextpage.click();
	}
}
