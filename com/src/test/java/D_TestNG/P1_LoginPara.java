package D_TestNG;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
;

public class P1_LoginPara {
	@Parameters({"email", "pass"})
	@Test
	public void login(String email, String pass) {
		String url = "https://www.facebook.com/";
		WebDriver driver = DriverConnection.getDriver(url);
		WebElement emailEle = driver.findElement(By.name("email"));
		emailEle.sendKeys(email);
		WebElement passEle = driver.findElement(By.name("pass"));
		passEle.sendKeys(pass);
		
	}

}
