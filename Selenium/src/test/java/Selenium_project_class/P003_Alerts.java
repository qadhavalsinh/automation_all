package Selenium_project_class;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Driverconnection.Driverconnection;

public class P003_Alerts {
	public static void main(String[] args) {
	String url = "https://www.techlistic.com/2017/02/automate-demo-web-table-with-selenium.html";
	WebDriver driver = Driverconnection.getDriver(url);
	
	List<WebElement> header= driver.findElements(By.xpath("//table[@id='customers']/tbody/tr[1]/th/span"));
	for (WebElement e : header)
			System.out.print(e.getText() + " ");
	
	System.out.println();
	
	System.out.println();
	List<WebElement> tr = driver.findElements(By.xpath("//table[@id='customers']/tbody/tr"));
	for (int i = 2; i <= tr.size(); i++) {
		List<WebElement> td = driver.findElements(By.xpath("//table[@id='customers']/tbody/tr[" + i + "]/td"));
		for (int j = 1; j <= td.size(); j++) {
			WebElement data = driver
					.findElement(By.xpath("//table[@id='customers']/tbody/tr[" + i + "]/td[" + j + "]/span"));
			System.out.print(data.getText() + " ");
		}
		System.out.println();
		}
	}
}
	

