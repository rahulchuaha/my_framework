package assertion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionDemo {

	@Test
	public void assertTest() {

		int a = 2;
		int b = 3;
		String c = null;
//		SoftAssert at = new SoftAssert();
//		at.assertNotEquals(a, b);
//		at.assertTrue(false);
//		at.assertNotNull(c);
//		System.out.println("asertion");
//		
//		at.assertAll();

//		Assert.assertEquals(a, b);
//		Assert.assertTrue(true);
//		Assert.assertFalse(true);
		Assert.assertNotNull(c);
		System.out.println("hard assert");

	}

}
