package com.hcltech.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="book")
public class Book {

	@Override
	public String toString() {
		return "Book [bookId=" + bookId + ", bookname=" + bookname + ", bookprice=" + bookprice + "]";
	}
	@Id
	@Column(name="bookid")
	private  int bookId;
	
	@Column(name="book_name")
	private  String bookname;
	
	@Column(name="book_price")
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

	public Book(int bookId, String bookname, int bookprice) {
		super();
		this.bookId = bookId;
		this.bookname = bookname;
		this.bookprice = bookprice;
	}
	public Book() {
		
	}
	

	

}
