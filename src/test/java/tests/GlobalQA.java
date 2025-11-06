package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import pages.Basepage;

public class GlobalQA extends Basepage {

    @Test
    public void dragPhotos() throws InterruptedException {
        driver.get("https://www.globalsqa.com/demo-site/draganddrop/");

        // Switch to the correct iframe (the drag-and-drop section)
        driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame")));

        //  Locate draggable images and destination
        WebElement src1 = driver.findElement(By.cssSelector("img[alt='The peaks of High Tatras']"));
        WebElement src2 = driver.findElement(By.cssSelector("img[alt='The chalet at the Green mountain lake']"));
        WebElement src3 = driver.findElement(By.cssSelector("img[alt='Planning the ascent']"));
        WebElement src4 = driver.findElement(By.cssSelector("img[alt='On top of Kozi kopka']"));
        WebElement destination = driver.findElement(By.id("trash"));

        //  Create Actions instance
        Actions act = new Actions(driver);

        //  Perform drag-and-drop actions
        act.dragAndDrop(src1, destination).perform();
        Thread.sleep(1000);

        act.dragAndDrop(src2, destination).perform();
        Thread.sleep(1000);

        act.dragAndDrop(src3, destination).perform();
        Thread.sleep(1000);

        act.dragAndDrop(src4, destination).perform();
        Thread.sleep(2000);
    }
}
