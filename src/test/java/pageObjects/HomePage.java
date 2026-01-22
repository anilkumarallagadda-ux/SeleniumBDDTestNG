package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import static org.openqa.selenium.By.xpath;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath="//a[@class='shopping_cart_link']")
    WebElement lbl_cart;

    public void isCartDisplayed() {
        lbl_cart.isDisplayed();
    }
}
