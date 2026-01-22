package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import pageObjects.HomePage;
import pageObjects.LoginPage;

import java.time.Duration;

public class LoginStepDefinition {

    static WebDriver driver;
    LoginPage login;
    HomePage hp;

    @Given("User is on login page")
    public void user_is_on_login_page() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        login=new LoginPage(driver);
        hp=new HomePage(driver);

    }

    @When("User enters the valid {string} and {string}")
    public void userEntersTheValidAnd(String username, String password) {

//        driver.findElement(By.cssSelector("input.input_error.form_input")).sendKeys("standard_user");
//        driver.findElement(By.cssSelector("input[type='password']")).sendKeys("secret_sauce");
        login.setUserName(username);
        login.setPassword(password);
    }

    @And("Clicks on login button")
    public void clicks_on_login_button() {
//        driver.findElement(By.cssSelector("input#login-button")).click();
        login.clickLogin();
    }

    @Then("User is navigated to Home Page and cart should be displayed")
    public void userIsNavigatedToHomePageAndLogoShouldBeDisplayed() {
//        WebElement logo = driver.findElement(By.className("app_logo"));
//        System.out.println(logo.getText())
           // login.isLogoDisplayed();
            hp.isCartDisplayed();

    }

    @After
    public void close_the_browser() {
        driver.quit();
    }
}
