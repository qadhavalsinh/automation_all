package Selenium_project_class;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Driverconnection.Driverconnection;

public class DatePicker {
	public static void main(String[] args) {
		String url = "https://www.globalsqa.com/demo-site/datepicker";
		WebDriver driver = Driverconnection.getDriver(url);
		
		String myDate = "25";
		String myMonth = "November";
		String myYear = "2015";

		WebElement iFrame = driver.findElement(By.xpath("//*[@id=\"post-2661\"]/div[2]/div/div/div[1]/p/iframe"));
		driver.switchTo().frame(iFrame);

		driver.findElement(By.id("datepicker")).click();
		
		WebElement currentYear = driver.findElement(By.className("ui-datepicker-year"));
		System.out.println(currentYear.getText());
		
		int y1 = Integer.parseInt(myYear);
		int y2 = Integer.parseInt(currentYear.getText());
		
		//year
		while(!myYear.equals(driver.findElement(By.className("ui-datepicker-year")).getText())) {
			if(y1> y2) {
				driver.findElement(By.xpath("//a[@data-handler='next']")).click();
			}
			else {
				driver.findElement(By.xpath("//a[@data-handler='prev']")).click();
			}
		}
		
		//month
		while(!myMonth.equals(driver.findElement(By.className("ui-datepicker-month")).getText())) {
			if(y1> y2) {
				driver.findElement(By.xpath("//a[@data-handler='next']")).click();
			}
			else {
				driver.findElement(By.xpath("//a[@data-handler='prev']")).click();
			}
		}
		
		
		List<WebElement> dates= driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td/a"));
		for(WebElement d:dates) {
			if(myDate.equals(d.getText())) {
				d.click();
			}
		}
		
				
		
	}

}
