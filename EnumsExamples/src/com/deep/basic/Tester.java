package com.deep.basic;

public class Tester {
 
	public static void main(String[] args) {
		Day theDay = Day.MONDAY;
		if(theDay == Day.MONDAY) {
			System.out.println("Start of work week");
		}else {
			System.out.println("Normal Day");
		}
	}
}
