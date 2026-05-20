package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {

    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement PIM;

    public Homepage(WebDriver driver){
        PageFactory.initElements(driver, this);
    }

    public WebElement getPIM() {
        return PIM;
    }

    public void clickPIM(){
        getPIM().click();
    }
}
