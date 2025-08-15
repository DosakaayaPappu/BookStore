package com.hcltech.Service;

import java.util.List;
import java.util.Optional;

import com.hcltech.Entity.Book;
import com.hcltech.exceptions.BookAlreadyExistException;
import com.hcltech.exceptions.BookNotExistException;

public interface BookService {
	
	Book addBook(Book b ) throws BookAlreadyExistException;
	List<Book> getAllBook();
	List<String> getAllBookName();
    Optional<Book>getBookbyid(int id);
    Book UpdateBook(int id,Book updateBook) throws BookNotExistException;
    void DeleteBook(int id);
}
