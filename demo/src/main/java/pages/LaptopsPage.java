package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LaptopsPage {
    private WebDriver driver;

    private By dellLaptopItem = By.linkText("Dell Latitude 7490 Intel Core i7-8650U 14\" FHD Display, 16GB RAM, 512GB SSD, Windows 10 Pro");

    private By addToCartButton = By.xpath("//button[text()='Add To Cart']"); 
    public LaptopsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectLaptop() {
        driver.findElement(dellLaptopItem).click();
    }

    
    public void addToCart() {
        driver.findElement(addToCartButton).click();
    }
} 