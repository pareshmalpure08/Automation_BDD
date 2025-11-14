package StepDefinetions;

import PageObjects.LoginPage;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Steps {
    public WebDriver driver;
    public LoginPage lg;

    @Given("User launch chrome browser")
    public void user_launch_chrome_browser() {
//        System.setProperty("webdriver.gecko.driver","/usr/local/bin/geckodriver");
        WebDriverManager.chromedriver().setup();

        driver=new ChromeDriver();
        lg= new LoginPage(driver);
    }
    @When("User open URL {string}")
    public void user_open_url(String url) throws InterruptedException {
        driver.get(url);
        driver.manage().window().maximize();
        Thread.sleep(10000);
    }
    @When("User enters Email as {string} and Password as {string}")
    public void user_enters_email_as_and_password_as(String email, String pass) throws InterruptedException {
        lg.setEmail(email);
        lg.setPassword(pass);
        Thread.sleep(10000);


    }
    @When("Click on Login")
    public void click_on_login() throws InterruptedException {
        lg.clickLogin();
        Thread.sleep(10000);

    }
    @Then("Page Title should be {string}")
    public void page_title_should_be(String title) {
        if(driver.getPageSource().contains("Invalid credentials"))
        {
            driver.close();
            Assert.assertTrue(false);
        }
        else
        {
            Assert.assertEquals(title, driver.getTitle());
        }
    }
}
