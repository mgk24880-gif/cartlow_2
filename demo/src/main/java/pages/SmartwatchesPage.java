package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SmartwatchesPage {
    private WebDriver driver;

    private By appleWatchItem = By.linkText("Apple Watch Series 6 (40mm, GPS + Cellular) Gold Aluminum Case with Pink Sand Sport Band");


    private By connectivityGpsCellular = By.id("attribute_2796_10534");
    private By colorSilver = By.id("attribute_2797_10544"); 
    private By size44mm = By.id("attribute_2801_10552"); 

    private By quantityHiddenInput = By.name("quantity");

    private By addToCartButton = By.xpath("//button[text()='Add To Cart']");

    public SmartwatchesPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectWatch() {
        driver.findElement(appleWatchItem).click();
    }

    public void configureOptions() {
        driver.findElement(connectivityGpsCellular).click();
        driver.findElement(colorSilver).click();
        driver.findElement(size44mm).click();
    }

    public void setQuantity(int quantity) {
        WebElement quantityInput = driver.findElement(quantityHiddenInput);
        ((JavascriptExecutor) driver).executeScript("arguments[0].setAttribute('value', arguments[1])", quantityInput, String.valueOf(quantity));
    }

    public void addToCart() {
        driver.findElement(addToCartButton).click();
    }
}
