package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginpom {

	WebDriver driver;
	
	@FindBy(id="user-name")
	WebElement username;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement password;
	
	@FindBy(xpath="//input[@id='login-button']")
	WebElement submit;
	
	public  loginpom(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public void clicksubmit() {
		submit.click();
	}
	public void entervalues(String user,String pass) {
		username.sendKeys(user);
		password.sendKeys(pass);
		}
     }
