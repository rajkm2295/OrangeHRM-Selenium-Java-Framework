package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Locators {

  //login page

    public static By usernameTextBox = By.name("username");
    public static By passwordTextBox = By.name("password");
    public static By loginBtn = By.xpath("//button[@type='submit']");

    //Homepage

    public static By PIM = By.xpath("//span[text()='PIM']");

    //PIM page

    public static By addEmployee = By.xpath("//a[text()='Add Employee']");

    //AddEmployee page

    public static By firstName = By.name("firstName");
    public static By middleName = By.name("middleName");
    public static By lastName = By.name("lastName");
    public static By saveButton = By.xpath("//button[contains(.,'Save')]");
}
