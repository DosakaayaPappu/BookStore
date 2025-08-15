package com.hcltech.web;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hcltech.dto.BookDto;

import com.hcltech.Entity.Book;
import com.hcltech.Service.BookService;
import com.hcltech.exceptions.BookAlreadyExistException;
import com.hcltech.exceptions.BookNotExistException;
import com.hcltech.security.AuthRequest;
import com.hcltech.security.JwtService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api")
public class MyController {
	
	@Autowired
	private BookService bookService;
	
    @SecurityRequirement(name = "BearerAuth")
	@GetMapping("/viewAll")
	public List<Book> getAllBooks(){
		return bookService.getAllBook();
	}
	
    @SecurityRequirement(name = "BearerAuth")
	@PostMapping("/add")
	public Book  addBook(@RequestBody BookDto bookDto)  {
		Book book=new Book();
		
		book.setBookId(bookDto.getBookId());
		book.setBookname(bookDto.getBookname());
		book.setBookprice(bookDto.getBookprice());
		
			return bookService.addBook(book);
	}
	
    @SecurityRequirement(name = "BearerAuth")
	@GetMapping("/viewbookbyid/{bid}")
	public Optional<Book> getbookbyid(@PathVariable("bid")int id ) {
		return bookService.getBookbyid(id);
		}
	
	
    @SecurityRequirement(name = "BearerAuth")
	@GetMapping("/viewbookname")
	public List<String> getbookName(){
	return	bookService.getAllBookName();
	
	}
	
    @SecurityRequirement(name = "BearerAuth")
	@PutMapping("/viewupdate/{uid}")
	public Book updateBook(@PathVariable ("uid")int id, @RequestBody BookDto updatebook) throws BookAlreadyExistException {
    	
		 Book book =new Book();
		 book.setBookname(updatebook.getBookname());
		 book.setBookprice(updatebook.getBookprice());
		 
		return bookService.UpdateBook(id, book);
	}
    @SecurityRequirement(name = "BearerAuth")
	@DeleteMapping("/viewdelete/{did}")
	public void deleteBook(@PathVariable("did")int id) throws  BookNotExistException {
     bookService.DeleteBook(id);
	}
	

  	

	

}
