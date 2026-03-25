package com.advanced;


public class Tester6 {

	 public static void main(String[] args) {
		PaymentStatus s1=PaymentStatus.FAILED;
		PaymentStatus s2=PaymentStatus.PENDING;
		System.out.println(s1 + " " +   s1.isFinalStatus());
		System.out.println( s2 + " " + s2.isFinalStatus());
	}
}
