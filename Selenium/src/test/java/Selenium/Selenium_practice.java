package Selenium;

import java.util.logging.ErrorManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_practice {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\dhavalr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://leset.com/account/login");
		driver.manage().window().maximize();
		
		WebElement emailEle = driver.findElement(By.id("CustomerEmail"));
		emailEle.sendKeys("test@gmail.com");
		
		WebElement passEle = driver.findElement(By.id("CustomerPassword"));
		passEle.sendKeys("Password@12345");
		
		WebElement loginbtn = driver.findElement(By.id("1gflu"));
		loginbtn.click();
		
//		WebElement errElement = driver.findElement((By.xpath(("//*[@id='loginform']/div[2]/div[2]"))));
//		if (errElement.isDisplayed()){
//			System.out.println("Error msg is displayed : " + errElement.getText());
//		}	else {
//			System.out.println("Error msg is not displayed");
//		}
		
// 		driver.close(); // We use close after all selection

	}
}
