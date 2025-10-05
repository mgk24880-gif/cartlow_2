package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;

    private By viewCartLink = By.linkText("View Cart");
    private By checkoutButton = By.linkText("Checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToCart() {
        driver.findElement(viewCartLink).click();
    }

    public void removeLaptopByName(String laptopName) {
        By removeButton = By.xpath("//p[contains(text(),'" + laptopName + "')]/ancestor::div[contains(@class,'main-1')]//span[text()='Remove']");
        driver.findElement(removeButton).click();
    }

    public void proceedToCheckout() {
        driver.findElement(checkoutButton).click();
    }
}
