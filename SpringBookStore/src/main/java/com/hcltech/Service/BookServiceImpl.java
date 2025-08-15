package com.hcltech.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcltech.Entity.Book;
import com.hcltech.dao.BookRepo;
import com.hcltech.exceptions.BookAlreadyExistException;
import com.hcltech.exceptions.BookNotExistException;

import jakarta.transaction.Transactional;

@Service
@Transactional
public  class BookServiceImpl implements BookService {
	
	@Autowired
	private BookRepo bookRepo ;

	@Override
	public Book addBook(Book book) throws BookAlreadyExistException {
		if(bookRepo.findById(book.getBookId()).isPresent()) throw new BookAlreadyExistException("cannot add the duplicate ");
		Book newBook= bookRepo.save(book);
		return newBook;
	}

	@Override
	public List<Book> getAllBook() {
		
		return bookRepo.findAll();
		
	 
	}

	@Override
	public List<String> getAllBookName() {
		return bookRepo.getAllbookname();
		
		
	}

	@Override
	public Optional<Book>  getBookbyid(int id) throws BookNotExistException {
		Optional<Book> optbook = bookRepo.findById(id);
		if(optbook.isPresent()) {
			return optbook;
		} throw new BookNotExistException("book does not exists");
		
	}

	@Override
	public Book UpdateBook(int id, Book updateBook) throws BookNotExistException{
		Optional<Book> existingBook = bookRepo.findById(id);
		if(existingBook.isPresent()) {
		  Book newBook =existingBook.get();	
		  newBook.setBookname(updateBook.getBookname());
		  newBook.setBookprice(updateBook.getBookprice());
		  
		  return bookRepo.save(newBook);
		} throw new BookNotExistException("book with"+id+" does not exists");
		
	}

	@Override
	public void DeleteBook(int id) throws BookNotExistException{
		Optional<Book> optbook=bookRepo.findById(id);
		if(optbook.isEmpty()) {
			throw new BookNotExistException(" book not available for delete");
		}
			bookRepo.deleteById(id);;
		
	}

}
