package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testLogin() {
        driver.get("https://cartlow.com/intl/en");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("01010686541", "Test@123");

        By accountButton = By.cssSelector("span[aria-label='Profile']");
        driver.findElement(accountButton).click();
        
    
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
By profileInfo = By.linkText("Profile Info");
wait.until(ExpectedConditions.elementToBeClickable(profileInfo)).click();


    
        Assert.assertTrue(driver.getCurrentUrl().contains("https://cartlow.com/customer/account/profile"),
            "Login failed! Did not navigate to Profile page.");
    }
    }

