package com.sushovan.optional1;

public class Driver01 {
	public static void main(String[] args) {
		String name = getName();
		name = name.toUpperCase();
		System.out.println(name);

	}
	
	public static String getName() {
		return "Sushovan Jana"; // If we put null, or we can say if method returns null 
//		and we perform some operation on the null value then we'll get NPE 
	}
}
