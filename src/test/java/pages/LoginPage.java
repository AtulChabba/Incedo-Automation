package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.DriverFactory;

public class LoginPage {

        WebDriver driver;

        // Constructor
        public LoginPage() {
            this.driver = DriverFactory.getDriver();
            PageFactory.initElements(driver, this);
        }

        // Locators
        @FindBy(id = "username")
        WebElement username;

        @FindBy(id = "password")
        WebElement password;

        @FindBy(className = "radius")
        WebElement loginBtn;

        @FindBy(id = "flash")
        WebElement errorMessage;

         public String getErrorMessage() {
        return errorMessage.getText();
    }

        // Actions
        public void enterUsername(String user) {
            username.sendKeys(user);
        }

        public void enterPassword(String pass) {
            password.sendKeys(pass);
        }

        public void clickLogin() {
            loginBtn.click();
        }
    }
