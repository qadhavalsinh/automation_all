package Selenium_project_class;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Driverconnection.Driverconnection;

public class ScrollEvent {
	public static void main(String[] args) {
		String url = "https://demoqa.com/automation-practice-form";
		WebDriver driver = Driverconnection.getDriver(url);
		
//		1. scroll by pixels
		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,800)", "");
		
//		2. scroll by bottom 'amazon'
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		
// 		3. scroll by element- change URL 'https://demoqa.com/automation-practice-form'
		WebElement state = driver.findElement(By.xpath("//*[@id=\"state\"]/div/div[1]/div[1]"));
		js.executeScript("arguments[0].scrollIntoView();", state);
		
	}
}
