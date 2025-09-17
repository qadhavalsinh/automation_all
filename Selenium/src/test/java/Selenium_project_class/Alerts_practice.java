package Selenium_project_class;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Driverconnection.Driverconnection;

public class Alerts_practice {
	public static void main(String[] args) {
	String url = "https://leset.com/?country=us";
	WebDriver driver = Driverconnection.getDriver(url);
	
	WebElement closebutton = driver.findElement(By.cssSelector("css-ji2yye"));
	closebutton.click();	
	
	System.out.println("Popup closed successfully.");
	
//	Alert popup1 = driver.switchTo().alert();
//	popup1.dismiss();
//	
	
//	//btn1
//	WebElement btn1 = driver.findElement(By.name("alertbox"));
//	btn1.click();
//	Alert alert = driver.switchTo().alert();
//	alert.accept();
//	
//	//btn2
//	WebElement btn2 = driver.findElement(By.name("confirmalertbox"));
//	btn2.click();
//	Alert alert2 = driver.switchTo().alert();
//	alert2.dismiss();
//	
//	//btn3
//	WebElement btn3 = driver.findElement(By.name("promptalertbox1234"));
//	btn3.click();
//	
//	Alert Alert3 = driver.switchTo().alert();
//	alert.sendKeys("Yes");
//	Alert3.accept();
	
	}
}
