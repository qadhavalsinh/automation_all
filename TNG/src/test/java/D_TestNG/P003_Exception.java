package D_TestNG;

import static org.testng.Assert.assertEquals;
import org.testng.annotations.Test;

public class P003_Exception {
	@Test(expectedExceptions = ArithmeticException.class)
	public void test() {
		int i = 10 / 0;
		System.out.println("test");
	}
	
	@Test
	public void test2()
	{
		assertEquals(10, 20);
	}
}


