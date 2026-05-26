package part1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class FirstSeleniumTest {

    public void  Click(WebElement element) {
        element.click();
    }

    WebDriver driver;
    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

    }
    @AfterClass
    public void tearDown() {
//        driver.quit();
    }

    @Test
    public void Firsttest(){
        try{
            Thread.sleep(2000);
            // username
            WebElement element = driver.findElement(By.name("username"));
            element.sendKeys("admin");
            WebElement password = driver.findElement(By.name("password"));
            password.sendKeys("admin123");
            WebElement login = driver.findElement(By.tagName("button"));
            Click(login);
        }catch (InterruptedException e)  {
            System.out.println(e.fillInStackTrace());
        }
    }
}
