package ParameterizedTestng;

import org.testng.annotations.Test;

public class Group_Concept {
  @Test(groups = {"smoke"})
  public void tc1() {
	  System.out.println("this is tc1");
  }
  @Test(groups = {"smoke","sanity"})
  public void tc2() {
	  System.out.println("this is tc2");
  }
  @Test(groups = {"smoke","sanity","regression"})
  public void tc3() {
	  System.out.println("this is tc3");
  }
  @Test(groups = {"sanity"})
  public void tc4() {
	  System.out.println("this is tc4");
  }
  @Test(groups = {"regression"})
  public void tc5() {
	  System.out.println("this is tc5");
  }
 
}
