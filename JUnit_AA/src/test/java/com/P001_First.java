package com;

import org.junit.Ignore;
import org.junit.Test;

public class P001_First {

	@Test
	public void test1() {
		System.out.println("test 1 method");
	}
	
	@Test
	public void test2() {
		System.out.println("test 2 method");
	}
	
	@Test
	@Ignore
	public void test3() {
		System.out.println("test 3 method");
	}
	
	@Test
	public void test4() {
		System.out.println("test 4 method");
		
	}
}
