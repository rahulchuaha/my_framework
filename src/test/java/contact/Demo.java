package contact;

import org.testng.annotations.Test;

public class Demo {
	
	@Test
	public void delete() {
		System.out.println("test1");
	}
	
	@Test(dependsOnMethods = "delete")
	public void create() {
		System.out.println("test2");
	}

}
