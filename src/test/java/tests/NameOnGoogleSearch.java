package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import pages.Basepage;

public class NameOnGoogleSearch  extends Basepage{

	
	@Test
	public void countname() throws InterruptedException {
		String nam = "Sonali bisht";
		driver.get("https://www.google.com/");
		driver.findElement(By.name("q")).sendKeys(nam);
		driver.findElement(By.name( "q")).submit();
		
		Thread.sleep(6000);
		
		List<WebElement> elements  = driver.findElements(By.xpath("//*[contains(text(),'" + nam  + "')]"));
		System.out.println("the name " +  nam +" appears" +elements.size() + "time on the first page of google ");
	}
}
