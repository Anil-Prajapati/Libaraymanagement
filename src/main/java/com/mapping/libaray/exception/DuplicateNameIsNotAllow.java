package com.mapping.libaray.exception;

public class DuplicateNameIsNotAllow extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public DuplicateNameIsNotAllow(String message) {
		super(message);
	}
	
	public DuplicateNameIsNotAllow(String message, Throwable throwable) {
		super(message, throwable);
	}

}
