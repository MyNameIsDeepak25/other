package com.loopOrdinal;


/*
 * 
 * 
 * 
 * ✅ Q2: Loop + ordinal()

Create enum:

enum Level {
    LOW, MEDIUM, HIGH
}

👉 Print all levels with their ordinal values like:

LOW -> 0
MEDIUM -> 1
HIGH -> 2
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * */
public class Tester2 {
 
	public static void main(String[] args) {
		for (Level l1 : Level.values()) {
			System.out.println(l1 + " -> "+ l1.ordinal());
			
		}
	}
}
