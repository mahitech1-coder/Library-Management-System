package com.Library;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

public class LibraryDAO {
	private JdbcTemplate jdbctemplate;

	public void setJdbcTemplate(JdbcTemplate jdbctemplate) {
		this.jdbctemplate=jdbctemplate;
	}
	public int insert(Library library) {

        String sql = "INSERT INTO books "
                + "(book_name, author_name, category, isbn, publisher, price, quantity, published_year) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        return jdbctemplate.update(sql,
                library.getBookName(),
                library.getAuthorName(),
                library.getCategory(),
                library.getIsbn(),
                library.getPublisher(),
                library.getPrice(),
                library.getQuantity(),
                library.getPublishedYear());
    }
	public List<Library> getAllBooks(){
		String sql="select *from books";
		return jdbctemplate.query(sql, new BeanPropertyRowMapper<>(Library.class));
		
	}
	public int updateBook(Library library) {

	    String sql = "UPDATE books SET book_name=?, author_name=?, "
	            + "category=?, isbn=?, publisher=?, price=?, "
	            + "quantity=?, published_year=? WHERE book_id=?";

	    return jdbctemplate.update(sql,
	            library.getBookName(),
	            library.getAuthorName(),
	            library.getCategory(),
	            library.getIsbn(),
	            library.getPublisher(),
	            library.getPrice(),
	            library.getQuantity(),
	            library.getPublishedYear(),
	            library.getBookId());
	}
	public Library getBookById(int bookId) {
		String sql="select * from books where book_id=?";
		return jdbctemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Library.class),bookId);
	}
	public int deleteBook(int bookId) {
		String sql="DELETE  from books where book_id=?";
		return jdbctemplate.update(sql,bookId);
	}
	public List<Library> getBookByName(String bookName){
		String sql="select * from books where book_name Like?";
		return jdbctemplate.query(sql, new BeanPropertyRowMapper<>(Library.class),"%"+bookName +"%");
		
	}
	public List<Library> getBookByCategory(String category){
		String sql="select * from books where category Like?";
		return jdbctemplate.query(sql, new BeanPropertyRowMapper<>(Library.class),"%"+category +"%");
		
		
	}
	public List<Library> getAuthorByName(String AuthorName){
		String sql="select *from books where author_name Like?";
return jdbctemplate.query(sql, new BeanPropertyRowMapper<>(Library.class),"%"+AuthorName +"%");
		
		
	}
	public List<Library> getBookByISBN(String isbn){
		String sql="select *from books where isbn Like?";
return jdbctemplate.query(sql, new BeanPropertyRowMapper<>(Library.class),"%"+isbn +"%");
		
		
	}
	public List<Library> getBookByPublisher(String Publisher){
		String sql="select *from books where publisher Like?";
return jdbctemplate.query(sql, new BeanPropertyRowMapper<>(Library.class),"%"+Publisher +"%");
		
		
	}
	}
	


