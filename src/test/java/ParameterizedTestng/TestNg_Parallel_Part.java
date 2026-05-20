package ParameterizedTestng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNg_Parallel_Part {
	WebDriver d;
	@Test(threadPoolSize = 2,invocationCount = 2)
	public void TC1() {
		System.out.println("This output for testcase1"+Thread.currentThread().getId());
		WebDriverManager.chromedriver().setup();
		d=new ChromeDriver();
		d.get("hhtps://flipkart.com");
		
	}
	@Test
	public void TC2() {
		System.out.println("This output for testcase2"+Thread.currentThread().getId());
		WebDriverManager.chromedriver().setup();
		d=new ChromeDriver();
		d.get("hhtps://www.goole.com/");
	}

}
