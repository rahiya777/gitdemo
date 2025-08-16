package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertSample {
  @Test
  public void login() {
	//hard assert
	  System.out.println("Step 1");
	  Assert.assertEquals(1, 2,"Numbers are not equal");
	  System.out.println("Step 2");
	  System.out.println("Step2 will not execute");
	  
	  
	  //soft assert
	  SoftAssert sa=new SoftAssert();
	  System.out.println("Step 1");
	  sa.assertEquals(1, 2,"Numbers are not equal");
	  System.out.println("Step 2");
	  sa.assertTrue(false,"Step 2 failed");
	  sa.assertAll();
  }
}
