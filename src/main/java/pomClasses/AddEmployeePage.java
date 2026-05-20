package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddEmployeePage {

    @FindBy(name = "firstName")
    private WebElement firstName;

    @FindBy(name = "middleName")
    private WebElement middleName;

    @FindBy(name = "lastName")
    private WebElement lastName;

    @FindBy(xpath = "//button[contains(.,'Save')]")
    private WebElement saveButton;


    public AddEmployeePage(WebDriver driver){
        PageFactory.initElements(driver, this);
    }

    public WebElement getFirstName(){
        return firstName;
    }

    public WebElement getLastName() {
        return lastName;
    }

    public WebElement getSaveButton() {
        return saveButton;
    }

    public void addEmployee(String firstName, String lastName){
        //write business logic to add employee
        getFirstName().sendKeys(firstName);
        getLastName().sendKeys(lastName);
        getSaveButton().click();

    }





}
