package com;

import org.junit.Test;

public class P003_Exception {

	@Test(expected = ArithmeticException.class)
	public void test() {
		int a = 10 / 0;
		System.out.println(a);
	}
	
	@Test(expected = ArrayIndexOutOfBoundsException.class)
	public void test1() {
		int b[] = {1,2,3,4,5};
		System.out.println(b[10]);
	}
}
