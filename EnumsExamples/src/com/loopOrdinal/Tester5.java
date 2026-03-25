package com.loopOrdinal;

/*✅ Q5: String to Enum (INTERVIEW FAVORITE 🔥)

Given:

String input = "HIGH";

👉 Convert it to enum:

Level level = ?

👉 Handle invalid input safely (no crash)*/

public class Tester5 {
	
	public static void main(String[] args) {
		String input = "HIGH";
		Level level = null;
		try {
			level = Level.valueOf(input.toUpperCase());
			System.out.println("Converted " + level);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Invalid Input " + input);
		}
	}

}
