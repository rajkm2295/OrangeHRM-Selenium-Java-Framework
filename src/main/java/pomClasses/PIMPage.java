package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIMPage {

    @FindBy(xpath = "//a[text()='Add Employee']")
    private WebElement addEmployee;



    public PIMPage(WebDriver driver){
        PageFactory.initElements(driver, this);
    }

    public WebElement getAddEmployee() {
        return addEmployee;
    }

    public void clickAddEmployee(){
        getAddEmployee().click();
    }



}
