package testng_pkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testng_Demo {
//	@BeforeSuite
//	@BeforeClass
//	@BeforeTest
//	@BeforeMethod
//	@Test
//	@AfterMethod
//	@AfterTest
//	@AfterClass
	
	
	@BeforeTest
	public void setUp () {
		
		System.out.println("Open Browser");
	}
	
	@BeforeMethod // comes for every test
	public void urlLoading () {
		System.out.println("Open Url");
		
	}
	
	@Test (priority=4,invocationCount = 3) // invocation to run 3 times
	public void test1 () {
		
		System.out.println("Test 1");
	}
	
	@Test(priority=1,groups = {"smoke","sanity"}) //  if this only less priortized otherwise--- 1234 order
    public void test2 () {
		
		System.out.println("Test 2");
	}
	
	@Test (priority=2 ,enabled = false) //to disable
    public void test3 () {
		
		System.out.println("Test 3");
	}
	
	@Test (priority=3, dependsOnMethods = "test1") // changes priority and executed test1 first
    public void test4 () {
		
		System.out.println("Test 4");
	}
	
	@Test (groups = "smoke")
	public void test5 (){
		System.out.println("Test 5");
	}
    
    
    @AfterMethod 
    public void afterMethod () { //comes for every test
    	System.out.println("Test Report");   	
    }
    
    @AfterTest
    public void TearDown () {
    	
    	System.out.println("Close Browser");
    }
    	

}
