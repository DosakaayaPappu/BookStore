package com.hcltech.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.hcltech.Entity.Book;
@Repository
public interface BookRepo extends JpaRepository <Book ,Integer>{
	 
	@Query("SELECT b.bookname FROM Book b")
	public List<String> getAllbookname();
	
	@Query("SELECT b FROM Book b WHERE b.bookId= :id")
	Book findBookByBookID(@Param("id") int  id);

	
}
