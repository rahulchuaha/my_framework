package data_provider;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {
	
	
	@DataProvider(name = "testData")
	public Object[][] dataProviderMethod(){
		return new Object[][] {
			{"rahul", 123},
			{"jonh", 456}
		};
	}
	
	@Test(dataProvider = "testData")
	public void testMethod(String username, int password) {
		System.out.println(username + " " + password);
	}

}
