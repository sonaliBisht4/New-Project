package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductPage {
	private WebDriver driver;
	private By productNames = By.cssSelector("a.a-link-normal.s-line-clamp-2.s-line-clamp-3-for-col-12.s-link-style.a-text-normal");
    private By productPrices = By.cssSelector("span.a-price-whole");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<String> getAllProductNames() {
        List<String> names = new ArrayList<>();
        List<WebElement> elements = driver.findElements(productNames);
        for (WebElement e : elements) {
            if (!e.getText().isEmpty()) {
                names.add(e.getText());
            }
        }
        return names;
    }

    public List<Double> getAllProductPrices() {
        List<Double> prices = new ArrayList<>();
        List<WebElement> priceElements = driver.findElements(productPrices);

        for (WebElement e : priceElements) {
            String priceText = e.getText().replace(",", "").trim();
            if (!priceText.isEmpty()) {
                try {
                    prices.add(Double.parseDouble(priceText));
                } catch (NumberFormatException ex) {
                    // skip invalid prices
                }
            }
        }
        return prices; 
    }

    public double getMaxPrice(List<Double> prices) {
        return prices.stream().mapToDouble(v -> v).max().orElse(0);
    }

    public double getMinPrice(List<Double> prices) {
        return prices.stream().mapToDouble(v -> v).min().orElse(0);
    }
}
