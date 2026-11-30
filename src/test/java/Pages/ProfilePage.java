package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProfilePage {

    WebDriver driver;
    WebElement userName;
    WebElement logoutButton;

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getUserName() {
        return driver.findElement(By.id("userName-value"));
    }
    public WebElement getLogoutButton() {
        return driver.findElement(By.id("submit"));
    }
    //-----------------------
}
