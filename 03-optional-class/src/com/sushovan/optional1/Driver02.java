package com.sushovan.optional1;

/**
 * @see Driver01
 */
public class Driver02 {
	public static void main(String[] args) {
//		we can handle whether the method returns null or not
		String name = getName();
//		handling with if-else block
		if (name != null) {
			name = name.toUpperCase();
		} else {
			System.out.println(" getName() returns null value, toUpperCase() not performed");

		}

	}
	
	public static String getName() {
		return null; // If we put null, or we can say if method returns null 
//		and we perform some operation on the null value then we'll get NPE 
	}
}
