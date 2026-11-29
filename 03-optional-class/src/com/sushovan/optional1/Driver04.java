package com.sushovan.optional1;

import java.util.Optional;

public class Driver04 {
	public static void main(String[] args) {
		
//		ifPresent()
		Optional<String> nameContainer = getString();
		/**
		 * ifPresent() takes a consumer type input: 
		 * consumer -> takes input and returns nothing...
		 */
		nameContainer.ifPresent(x -> System.out.println(" UpperCase : " + x.toUpperCase()));
		
//		ifPresentOrElse()
		nameContainer.ifPresentOrElse(
//				when value is existed
					(value) -> {
						System.out.println("value is present");
						System.out.println(value.toUpperCase());

					},
//					2nd method param : Default logic
					() -> {
						System.out.println("Value not present, just returning default value / logic");
					}
				);
		
	}
	 
	@SuppressWarnings("unused")
	public static Optional<String> getString() {
		/**
		 * Returning a value.
		 * Keep the actual object inside optional object. Container object
		 */
		String name = null;
		Optional<String> defaultValue = null;
		if (name == null) {
			defaultValue = Optional.empty();
		} else {
			defaultValue = Optional.of(name);
		}
		
		return defaultValue;
		
	}
}
