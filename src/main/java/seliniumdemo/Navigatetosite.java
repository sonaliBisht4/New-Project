package seliniumdemo;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Navigatetosite {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://fleekitsolutions.com/");
        Thread.sleep(3000);

        driver.findElement(By.linkText("BLOGS")).click();
        Thread.sleep(3000);

        String pageTitle = driver.getTitle();
        System.out.println("Page Title: " + pageTitle);

        if (pageTitle.toLowerCase().contains("blog")) {
            System.out.println(" This is a Blog Page.");
        } else {
            System.out.println(" This is NOT a Blog Page.");
        }

        int totalBlogs = 0;
        int pageNumber = 1;

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        while (true) {
            System.out.println("\n Reading Page: " + pageNumber);

            // Get all "Learn more" links on the current page
            List<WebElement> blogs = driver.findElements(By.linkText("Learn more"));
            int blogCount = blogs.size();
            totalBlogs += blogCount;

            System.out.println("Blogs found on Page " + pageNumber + ": " + blogCount);
           
            // Find the "Next" button
            List<WebElement> nextButton = driver.findElements(By.cssSelector("a.next.page-numbers"));

            if (nextButton.size() > 0 && nextButton.get(0).isDisplayed()) {
                WebElement next = nextButton.get(0);

                System.out.println("Clicking Next (Page " + (pageNumber + 1) + ")");

                // Scroll to the button to avoid header overlap
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", next);
                Thread.sleep(1000);

                // Wait until clickable(explicit wait)
                wait.until(ExpectedConditions.elementToBeClickable(next));

                // Click using JS (to avoid interception by sticky header)
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", next);

                // Wait for the page to load (blogs change)
                Thread.sleep(4000);
                pageNumber++;
            } else {
                System.out.println(" Next button not found — ending pagination.");
                break;
            }
        }

        System.out.println("\n=======================================");
        System.out.println("Total number of blogs across all pages: " + totalBlogs);
        System.out.println("=======================================");

        driver.quit();
    }
}
