package generic_utility;


import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class Demo {

	@AfterMethod
	public void afterMethod() {
		System.out.println("after method");
	}

	@BeforeTest
	public void bTest() {
		System.out.println("before test");
	}

	@BeforeClass
	public void bClass() {
		System.out.println("before class");
	}

	@BeforeMethod
	public void bmethod() {
		System.out.println("before method");
	}

	@BeforeSuite
	public void bsuit() {
		System.out.println("before suit");
	}

	public void aTest() {
		System.out.println("after test");
	}

	@AfterSuite
	public void aSuit() {
		System.out.println("after suit");
	}

	@AfterClass
	public void aClass() {
		System.out.println("afterclass");
	}
	
	@BeforeGroups
	public void bGroup() {
		System.out.println("before group");
	}
	@AfterGroups
	public void aGroup() {
		System.out.println("after group");
	}

}
