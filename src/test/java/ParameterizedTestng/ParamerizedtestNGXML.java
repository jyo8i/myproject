package ParameterizedTestng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ParamerizedtestNGXML {

    public static WebDriver d;

    @Test
    @Parameters({"Broswer","url","emailid","password"})
    public void Rediff( @Optional("Chrome")String Broswer,String url,String emailid,String password) {
        if( Broswer.equals("Chrome")) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions ch=new ChromeOptions();
        ch.addArguments("--headless");

        d = new ChromeDriver();
        }else if(Broswer.equals("Firefox")) {
        	WebDriverManager.firefoxdriver().setup();

            d = new FirefoxDriver();
        }

        d.manage().window().maximize();

        d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        d.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        d.get(url);//input is parameter

        // Explicit Wait
        WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(20));

        WebElement signin = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[normalize-space()='Sign in']")));

        signin.click();

        System.out.println("Sign In clicked successfully");
        d.findElement(By.id("login1")).sendKeys(emailid);
        d.findElement(By.id("password")).sendKeys(password);
        d.findElement(By.xpath("//button[normalize-space()='Log In']")).click();

        d.quit();
    }
}