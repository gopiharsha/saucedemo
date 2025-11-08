package POM;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class writingcheckoutPOM {

    WebDriver driver;

    public writingcheckoutPOM(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[@class='inventory_item_name']")
    List<WebElement> items;

    @FindBy(xpath = "//div[@class='inventory_item_price']")
    List<WebElement> prices;

    public List<String> gettitles(){
        List<String> titles = new ArrayList<>();
        for(WebElement a : items) {
            titles.add(a.getText());
        }
        return titles;
    }

    public List<Double> getprices(){
        List<Double> priceList = new ArrayList<>();
        for(WebElement a : prices) {
            String p = a.getText().replace("$", ""); // Remove $ if present
            Double d = Double.parseDouble(p);
            priceList.add(d);
        }
        return priceList;
    }
    
    
}
