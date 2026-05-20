package com.selenium_demo_project;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class Testng_Demo_Krushna {
  @Test
  public void validData() {
	  System.out.println("I am in valid data test case");
  }
  @Test
  public void InvalidData() {
	  System.out.println("I am in Invalid Data test case");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("I am in Before Method test case");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("I am in After Method test case");
  }

  @BeforeClass
  public void beforeClass() {
	  System.out.println("I am in Before Class test case");
  }

  @AfterClass
  public void afterClass() {
	  System.out.println("I am in After Class test case");
  }

  @BeforeTest
  public void beforeTest() {
	  System.out.println("I am in Before Test test case");
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("I am in After Test test case");
  }

  @BeforeSuite
  public void beforeSuite() {
	  System.out.println("I am in Before Suite test case");
  }

  @AfterSuite
  public void afterSuite() {
	  System.out.println("I am in After Suite test case");
  }

}
