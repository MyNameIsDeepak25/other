package com.advanced;


/*Create enum PaymentStatus:

PENDING, COMPLETED, FAILED

👉 Add method:

boolean isFinalStatus()
COMPLETED & FAILED → true
PENDING → false*/
public enum PaymentStatus {
	PENDING, COMPLETED, FAILED;
	
	public boolean isFinalStatus() {
		return this == COMPLETED  || this == FAILED;
	}

}
