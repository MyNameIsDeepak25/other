package com.constructorEnum;

public enum Status {

	
	SUCCESS("Operation Successful"),
	ERROR("SOMETHING WENT WRONG");
	
	private String message;
	
	Status(String message){
		this.message = message;
	}

	public String getMessage() {
		return message;
	}
	
	
}

