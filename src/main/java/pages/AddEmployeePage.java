package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddEmployeePage {
    WebDriver driver;

    public AddEmployeePage(WebDriver driver){
        this.driver = driver;
    }


    public void addEmployee(String firstName, String lastName){
        //write business logic to add employee
        driver.findElement(Locators.firstName).sendKeys(firstName);
        driver.findElement(Locators.lastName).sendKeys(lastName);
        driver.findElement(Locators.saveButton).click();

    }





}
