package com.det;

import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class SampleOne {

	public static void main(String[] args) throws InterruptedException,IOException {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\sanve\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.flipkart.com/");
		
		WebElement Home = driver.findElement(By.xpath("//span[text()=\"Home & Furniture\"]"));
		Actions a=new Actions(driver);
		a.moveToElement(Home).perform();
		
		WebElement decor = driver.findElement(By.xpath("//a[text()=\"Home Decor\"]"));
		a.moveToElement(decor).perform();
		
		WebElement clock = driver.findElement(By.xpath("//a[text()=\"Clocks\"]"));
		a.moveToElement(clock).doubleClick(clock).build().perform();
		
		//WebElement designclock = driver.findElement(By.xpath("//image[@src=\"https://rukminim2.flixcart.com/image/612/612/xif0q…vinecrafts-29-original-imagwqmkthkkkkcr.jpeg?q=70\"]"));
		//designclock.click();
		
		WebElement designclock = driver.findElement(By.xpath("//img[@src=\"https://rukminim2.flixcart.com/image/612/612/xif0q/table-clock/v/f/t/golden-alarm-clock-60-latest-kd210-copper-timetales-original-imahede3xcuj68s4.jpeg?q=70\"]"));
		designclock.click();		
		
		String parentwindow=driver.getWindowHandle();
		Set<String> AllWin = driver.getWindowHandles();
		for (String x:AllWin) {
			if(!x.equals(parentwindow)) {
				driver.switchTo().window(x);
			
			}
			
				
		}
		
		WebElement addtocart = driver.findElement(By.xpath("//button[text()=\"Add to Cart\"]"));
		addtocart.click();
	}
}