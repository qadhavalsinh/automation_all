package Driverconnection;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class P004_alerts {
	public static void main(String[] args) {
//		String url = "https://demoqa.com/alerts";
		String url = "https://demo.automationtesting.in/Alerts.html";
		WebDriver driver = Driverconnection.getDriver(url);
		
//		btn1
		WebElement btn1 = driver.findElement(By.className("btn.btn-danger"));
		btn1.click();
		Alert alert= driver.switchTo().alert();
		alert.accept();
		
//		btn2
//		WebElement btn2 = driver.findElement(By.id("timerAlertButton"));
//		btn2.click();
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//		wait.until(ExpectedConditions.alertIsPresent());
//		Alert alert2 = driver.switchTo().alert();
//		alert2.accept();
		
		//btn3
//		WebElement btn3 = driver.findElement(By.id("confirmButton"));
//		btn3.click();
//		
//		Alert alert = driver.switchTo().alert();
//		alert.dismiss();
		
		//btn4
//		WebElement btn4 = driver.findElement(By.id("promtButton"));
//		btn4.click();
//		
//		Alert alert = driver.switchTo().alert();
//		alert.sendKeys("Hello Test");
//		alert.accept();
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
