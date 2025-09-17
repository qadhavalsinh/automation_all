package Driverconnection;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Driverconnection {
	public static WebDriver getDriver(String Url) {
		System.setProperty("webdriver.edge.driver","C:\\Users\\dhavalr\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get(Url);
		return driver;	
	}

}
