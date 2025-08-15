package com.hcltech.exceptions;

import org.springframework.validation.FieldError;

public class BookAlreadyExistException extends RuntimeException {

	public BookAlreadyExistException( String msg) {
		super(msg);
	}

	
	

}
