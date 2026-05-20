package Testng.TestNG;

import org.testng.annotations.Test;

public class NewTestNG1 {
  @Test(priority = 1 )
  public void loginage() {
	  System.out.println("this is my loginpage");
  }
  @Test(priority = 2)
  public void registerpage() {
	  System.out.println("This is my registerpage");
  }
}
