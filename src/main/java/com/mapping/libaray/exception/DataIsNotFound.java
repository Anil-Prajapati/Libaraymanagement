package com.mapping.libaray.exception;

public class DataIsNotFound extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public DataIsNotFound(String message) {
		super(message);
	}
	
	public DataIsNotFound(String message, Throwable throwable) {
		super(message,throwable);
	}

}
