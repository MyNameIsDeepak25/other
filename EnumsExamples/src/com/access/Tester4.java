package com.access;

public class Tester4 {

	public static void main(String[] args) {
		Role theRole=Role.ADMIN;
		switch (theRole) {
		case ADMIN:
			System.out.println("Full Access");
			break;
			
		case USER:
			System.out.println("Limited Access");
			break;
		case GUEST:
			System.out.println("Read Only");

		default: 
			break;
		}
	}
}
