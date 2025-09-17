package Selenium_project_class;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Driverconnection.Driverconnection;

public class Table_practice {
		public static void main(String[] args) {
			String url = "https://vinothqaacademy.com/alert-and-popup/";
			WebDriver driver = Driverconnection.getDriver(url);
		
		WebElement alert = driver.findElement(By.name("alertbox")); 
		alert.click();
		
		Alert alert2 = driver.switchTo().alert();
		alert2.accept();
		
		System.out.println("success");
		
		}
			
//		WebElement rows = driver.findElement(By.xpath("//table[@id='countries']/tbody/tr"));
				
	
}
