package tests;

import java.util.List;

import org.testng.annotations.Test;

import pages.Basepage;
import pages.Homepage;
import pages.ProductPage;

public class ProductPriceTest extends Basepage {

    @Test
    public void verifyHighestandlowest() throws InterruptedException {
        Homepage home = new Homepage(driver);
        ProductPage productPage = new ProductPage(driver);

        home.openSite("https://www.amazon.in/");
        home.searchProductCategory("laptop");

        Thread.sleep(5000); 

        List<String> names = productPage.getAllProductNames();
        List<Double> prices = productPage.getAllProductPrices();
      System.out.println("=====Product names===");
      for(String name : names) {
    	  System.out.println(name);
    	  
      }
      
      double maxPrice = productPage.getMaxPrice(prices);
      double minPrice = productPage.getMinPrice(prices);
      
      System.out.println("higest price :" + maxPrice);
      System.out.println("lowest price :" + minPrice);
    }
}
