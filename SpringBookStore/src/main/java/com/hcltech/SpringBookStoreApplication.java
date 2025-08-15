package com.hcltech;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.hcltech.Entity.Book;
import com.hcltech.Service.BookService;
import com.hcltech.exceptions.BookNotExistException;
import com.hcltech.web.MyController;
import jakarta.transaction.Transactional;


@SpringBootApplication
public class SpringBookStoreApplication {
//
//    private final MyController myController;
//	
//   @Autowired
//   BookService bookService;
//
//    SpringBookStoreApplication(MyController myController) {
//        this.myController = myController;
//    }
 
	public static void main(String[] args) {
		SpringApplication.run(SpringBookStoreApplication.class, args);
	}

//	@Override
//	public void run(String... args) throws Exception {
//		
////		bookService.addBook(new Book(6,"ARVINT",500));
////		bookService.getAllBook();
////		bookService.getAllBookName();
//		
//		try {
//		 Optional<Book> book=bookService.getBookbyid(2);
//			System.out.println(book);
//		}
//		catch(BookNotExistException e) {
//			System.out.println(e);
//		}
//	}

}
