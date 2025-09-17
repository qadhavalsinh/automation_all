package com;

import static org.junit.Assert.assertArrayEquals;

import org.junit.Test;

public class P002_Assert {
	
	@Test
	public void test1() {
		System.out.println("test1 method");	
	}
	
	@Test
	public void test2() {
		System.out.println("test2 method");

	int a [] = {1,2,3,4,5};
	int b [] = {1,2,3,4};
	
	assertArrayEquals(a, b);
	
	}
}
