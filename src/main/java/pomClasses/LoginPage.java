package pomClasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utility.FileUtility;

import java.io.IOException;

public class LoginPage {

    //objective of pom class - LoginPage
    //to store all required webelement
    //to give access of those webelement
    //business logic

     //driver.findElement(By.name("username"))
    //driver.findElement(By.name("password"))
     //driver.findElement(By.xpath("//button[@type='submit']"))

    @FindBy (name = "username")
    private WebElement usernameTextBox;

    @FindBy (name = "password")
    private WebElement passwordTextBox ;

    @FindBy (xpath = "//button[@type='submit']")
    private WebElement loginBtn ;

    public LoginPage(WebDriver driver){
        PageFactory.initElements(driver, this);
    }

    public WebElement getPasswordTextBox() {
        return passwordTextBox;
    }

    public WebElement getUsernameTextBox() {
        return usernameTextBox;
    }

    public WebElement getLoginBtn() {
        return loginBtn;
    }

    //login -- Business functionality
    public void loginToOrange() throws IOException {
        FileUtility fileutility = new FileUtility();
        String username = fileutility.getPropertyData("username");
        String password = fileutility.getPropertyData("password");

        getUsernameTextBox().sendKeys(username);
        getPasswordTextBox().sendKeys(password);
        getLoginBtn().click();

    }


}
