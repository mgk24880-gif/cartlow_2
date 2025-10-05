package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;

    private By laptopsTab = By.linkText("Laptops");
    private By smartwatchesTab = By.linkText("Smartwatches");  

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToLaptops() {
        driver.findElement(laptopsTab).click();
    }

    public void goToSmartwatches() {
        driver.findElement(smartwatchesTab).click();
    }
}
