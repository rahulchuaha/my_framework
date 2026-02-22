package extra;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Demo {
	
	@BeforeSuite(groups = {"smokeTest", "regression"})
	public void configBs() {
		System.out.println("bs");
	}
	
	
	@Test(groups = {"smokeTest"})
	public void create() {
		System.out.println("create");
	}
	
	
	@Test(groups = {"regression"})
	public void modify() {
		System.out.println("modify");
	}
//	@Test(groups = {"a", "b"})
//	public void a() {
//		System.out.println("a");
//	}
//	
//	@Test(groups = {"a"})
//	public void b() {
//		System.out.println("b");
//	}
//	
//	@Test(groups = {"b"})
//	public void c() {
//		System.out.println("c");
//	}

}
