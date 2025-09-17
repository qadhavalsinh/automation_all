package Selenium_project_class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Driverconnection.Driverconnection;

public class Keyboard {
	public static void main(String[] args) {
	String url = "https://in.search.yahoo.com/?fr2=inr";
	WebDriver driver = Driverconnection.getDriver(url);
	
	WebElement google = driver.findElement(By.name("p"));
	
	Actions action = new Actions(driver);
	
	action.click(google)
	.keyDown(Keys.LEFT_SHIFT)
	.sendKeys("learn selenium")
	.pause(Duration.ofSeconds(2))
	.sendKeys(Keys.ARROW_DOWN)
	.keyUp(Keys.LEFT_SHIFT)
	.sendKeys(Keys.ENTER)
	.build()
	.perform();
	
	
	
	
	
}
}
