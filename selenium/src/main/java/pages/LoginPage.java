package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {
    private WebDriver driver;

    private By usernameTextBox = By.id("Email");
    private By passwordTextBox = By.id("Password");
    private By loginButton = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username) {
        WebElement email = driver.findElement(usernameTextBox);
        email.clear();
        email.sendKeys(username);
    }

    public void enterpass(String pass) {
        WebElement password = driver.findElement(passwordTextBox);
        password.clear();
        password.sendKeys(pass);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }
}