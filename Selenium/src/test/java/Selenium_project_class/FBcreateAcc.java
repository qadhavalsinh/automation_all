package Selenium_project_class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Driverconnection.Driverconnection;

public class FBcreateAcc {
	public static void main(String[] args) {
		String url = "https://www.facebook.com/";
		WebDriver driver = Driverconnection.getDriver(url);
		
		WebElement createAccLink = driver.findElement(By.linkText("create new account"));
		createAccLink.click();
	}
}
