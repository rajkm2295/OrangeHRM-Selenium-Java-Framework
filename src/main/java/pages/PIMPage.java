package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIMPage {

    WebDriver driver;

    public PIMPage(WebDriver driver){
        this.driver = driver;
    }

    public void clickAddEmployee(){
        driver.findElement(Locators.addEmployee).click();
    }

}
