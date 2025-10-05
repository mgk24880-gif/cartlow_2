package tests;

import org.testng.annotations.Test;
import pages.HomePage;
import pages.LaptopsPage;
import pages.SmartwatchesPage;

public class ShoppingTest extends BaseTest {

    @Test
    public void openHomepageAndClickLaptops() {
        driver.get("https://cartlow.com");

        HomePage homePage = new HomePage(driver);
        homePage.goToLaptops();

        LaptopsPage laptopsPage = new LaptopsPage(driver);
        laptopsPage.selectLaptop();
        laptopsPage.addToCart();
        SmartwatchesPage smartwatchesPage = new SmartwatchesPage(driver);
smartwatchesPage.selectWatch();
smartwatchesPage.configureOptions();
smartwatchesPage.setQuantity(2);
smartwatchesPage.addToCart();
    }
}
