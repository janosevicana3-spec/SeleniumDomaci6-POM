package Tests;

import Base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    String validUsername;
    String validPassword;

    @BeforeMethod
    public void pageSetUp() {
        validUsername = "mandym";
        validPassword = "pAssword.1*23";
    }

    @Test
    public void userLogIn() {
        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        wait.until(ExpectedConditions.elementToBeClickable(loginPage.getLoginButton()));
        loginPage.clickOnLoginButton();
        Assert.assertTrue(profilePage.getUserName().isDisplayed());
        Assert.assertTrue(profilePage.getLogoutButton().isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/profile");
    }

    @AfterMethod
    public void deleteCookies() {
        driver.manage().deleteAllCookies();
    }
}
