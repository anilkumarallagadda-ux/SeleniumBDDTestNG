package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {


   public LoginPage(WebDriver driver) {
       super(driver);
    }

    //locators
    @FindBy(xpath="//input[@id='user-name']")
    WebElement txt_username;

    @FindBy(xpath="//input[@id='password']")
    WebElement txt_password;

    @FindBy(xpath="//input[@id='login-button']")
    WebElement login_bt;

    @FindBy(xpath="//div[@class='app_logo']")
    WebElement lbl_logo;

    //Action methods

    public void setUserName(String username) {
        txt_username.sendKeys(username);
    }

    public void setPassword(String password) {
        txt_password.sendKeys(password);
    }

    public void clickLogin() {
        login_bt.click();
    }

    public void isLogoDisplayed() {
        lbl_logo.isDisplayed();
    }





}
