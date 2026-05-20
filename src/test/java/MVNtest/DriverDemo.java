package MVNtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverDemo {
	@Test
	public void testdemo() {
		System.out.println("======================================");
		WebDriverManager.chromedriver().setup();
		WebDriver d=new ChromeDriver();
		d.get("hhtps://www.google.com");
		System.out.println(d.getTitle());
	}

}
