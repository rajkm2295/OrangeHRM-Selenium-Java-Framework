package utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.IOException;
import java.time.Duration;

public class BaseClass {

public WebDriver driver;
public FileUtility fileUtility;
public ExtentReports extentReports;
public ExtentTest test;


@BeforeSuite
public void reportSetup(){
    extentReports = ReportUtility.getReportObject();
}

@BeforeMethod
public void setup() throws IOException {
    fileUtility = new FileUtility();
    String url = fileUtility.getPropertyData("url");
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    driver.get(url);
}

@AfterMethod
public void teardown(ITestResult result){

    if(result.getStatus() == ITestResult.SUCCESS){
        test.pass("Test Passed");
    }
    else if(result.getStatus() == ITestResult.FAILURE){
        test.fail(result.getThrowable());
    }

    if(driver != null){
        driver.quit();
    }
}

@AfterSuite
    public void reportTearDown(){
    extentReports.flush();
}


}
