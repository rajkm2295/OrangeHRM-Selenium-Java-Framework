package testCase;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import pomClasses.Homepage;
import pomClasses.LoginPage;
import pomClasses.PIMPage;
import pomClasses.AddEmployeePage;
import utility.FileUtility;

import java.io.IOException;
import java.time.Duration;

public class Login {



        @Test
    public void loginusingPomAndPropertyWithBusinessFunction() throws IOException, InterruptedException {

            FileUtility fileutility = new FileUtility();
            String url = fileutility.getPropertyData("url");


            //launch the browser
            WebDriver driver = new ChromeDriver();
            //implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
            //it will handle all global synchronization issue //global wait

            driver.get(url);
//1 sec load//2sec waste
           // Thread.sleep(3000);//3 sec wait
            LoginPage loginPage = new LoginPage(driver);
            loginPage.loginToOrange();

           // Thread.sleep(3000);

            //Add employee
            //navigate to PIM and click
            //driver.findElement(By.xpath("//span[text()='PIM']")).click();//2 sec
            Homepage homepage = new Homepage(driver);
            homepage.clickPIM();

           // Thread.sleep(3000);

            //Click Add Employee
            //driver.findElement(By.xpath("//a[text()='Add Employee']")).click();//3sec
            PIMPage pimPage = new PIMPage(driver);
            pimPage.clickAddEmployee();

            //Enter Employee details such as First name, Middle name, last name
//            driver.findElement(By.name("firstName")).sendKeys("Ambrisha");//1sec
//            driver.findElement(By.name("middleName")).sendKeys("Kumara");//4sec
//            driver.findElement(By.name("lastName")).sendKeys("Bhardwaja");//15sec
//
//            //Enter id
//            //driver.findElement(By.xpath("//label[text()='Employee Id']/../../div[2]")).sendKeys("1");
//
//            //Click on Save
//            driver.findElement(By.xpath("//button[contains(.,'Save')]")).click();

            Faker faker = new Faker();

            String firstName = faker.name().firstName();
            String lastname = faker.name().lastName();

            AddEmployeePage addEmployeePage = new AddEmployeePage(driver);
            addEmployeePage.addEmployee(firstName, lastname);

        }

}
