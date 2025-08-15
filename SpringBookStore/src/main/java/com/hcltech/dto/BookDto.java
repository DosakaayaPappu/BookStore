package com.hcltech.dto;

import org.springframework.lang.NonNull;

import com.hcltech.Entity.Book;

import jakarta.validation.constraints.NotNull;

public class BookDto {
	
	
	
	@NotNull(message ="book id is mandatory")
	private  int bookId;
	
	@NotNull(message ="bookname is mandatory")
	private  String bookname;
	

	@NotNull(message ="book price is mandatory")
	private  int bookprice;

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getBookname() {
		return bookname;
	}

	public void setBookname(String bookname) {
		this.bookname = bookname;
	}

	public int getBookprice() {
		return bookprice;
	}

	public void setBookprice(int bookprice) {
		this.bookprice = bookprice;
	}
	
	

}

