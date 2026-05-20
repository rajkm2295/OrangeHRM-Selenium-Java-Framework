package testcases;

import com.github.javafaker.Faker;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import pages.Homepage;
import pages.LoginPage;
import pages.PIMPage;
import pages.AddEmployeePage;
import utility.BaseClass;
import utility.FileUtility;

import java.io.IOException;
import java.time.Duration;

public class AddEmployee extends BaseClass {

    @Test
    public void addEmployee() throws IOException, InterruptedException {
           test = extentReports.createTest("Add Employee Test");

            LoginPage loginPage = new LoginPage(driver);
            loginPage.loginToOrange();

            Homepage homepage = new Homepage(driver);
            homepage.clickPIM();

            PIMPage pimPage = new PIMPage(driver);
            pimPage.clickAddEmployee();

            Faker faker = new Faker();

            String firstName = faker.name().firstName();
            String lastname = faker.name().lastName();

            AddEmployeePage addEmployeePage = new AddEmployeePage(driver);
            addEmployeePage.addEmployee(firstName, lastname);

        }

}
