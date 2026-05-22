package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utility.FileUtility;

import java.io.IOException;

public class LoginPage {
    WebDriver driver;


    public LoginPage(WebDriver driver){
        this.driver = driver;
    }


    //login -- Business functionality
    public void loginToOrange() throws IOException {
        FileUtility fileutility = new FileUtility();
        String username = fileutility.getPropertyData("username");
        String password = fileutility.getPropertyData("password");

        driver.findElement(Locators.usernameTextBox).sendKeys(username);
        driver.findElement(Locators.passwordTextBox).sendKeys(password);
        driver.findElement(Locators.loginBtn).click();

    }


}
