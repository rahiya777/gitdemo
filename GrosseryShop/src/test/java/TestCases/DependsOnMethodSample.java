package TestCases;

import org.testng.annotations.Test;

public class DependsOnMethodSample {
  @Test
  public void method1() {
		  System.out.println("First method");
	  }
	  @Test(dependsOnMethods = "method1")
	  
	 public void method2() {
		 System.out.println("Second method");
	  }
  }

