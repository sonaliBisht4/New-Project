package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Homepage {
    private WebDriver driver;

    private By searchbox = By.id("twotabsearchtextbox");
    private By searchbutton = By.id("nav-search-submit-button");
    

    public Homepage(WebDriver driver) {
        this.driver = driver;
    }

    public void openSite(String url) {
        driver.get(url);
    }


    public void searchProductCategory(String category) {
        driver.findElement(searchbox).sendKeys(category);
        driver.findElement(searchbutton).click();
    }
}
