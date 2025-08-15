package com.hcltech.web;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.hcltech.dto.ErrorResponseDto;
import com.hcltech.exceptions.BookAlreadyExistException;
import com.hcltech.exceptions.BookNotExistException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(exception = BookAlreadyExistException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ErrorResponseDto handleBookAlreadyExistException(BookAlreadyExistException ex) {
		return new ErrorResponseDto(ex.getMessage(), HttpStatus.NOT_FOUND.toString());
	}

	@ExceptionHandler(exception = BookNotExistException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ErrorResponseDto handleBookNotExistException(BookNotExistException ex) {
		return new ErrorResponseDto(ex.getMessage(), HttpStatus.NOT_FOUND.toString());
	}

}
