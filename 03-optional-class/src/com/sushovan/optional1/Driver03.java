package com.sushovan.optional1;

import java.util.Optional;

public class Driver03 {
	public static void main(String[] args) {
		Optional<String> nameContainer = getName();
		if (nameContainer.isPresent()) // value is present in the container or not
		{
			String valueInString = nameContainer.get();
			String upperCaseString = valueInString.toUpperCase();
			System.out.println(upperCaseString);
		} else {
			System.out.println(" value is empty");

		}
		
		if (nameContainer.isEmpty()) // checks the container is empty or not
		{
			System.out.println("nameContainer is empty ");

		} else {
			System.out.println("Not empty ");

		}
	} 
	
	@SuppressWarnings("unused")
	public static Optional<String> getName() {
		String name = null;
		Optional<String> defaultName = null;
		if (name == null) {
			defaultName = Optional.empty(); // giving empty value or we can say adding default value
		} else {
			defaultName = Optional.of(name); // converting the String into Optional type...
		}
		
		return defaultName; // returns optional type
	}
}
