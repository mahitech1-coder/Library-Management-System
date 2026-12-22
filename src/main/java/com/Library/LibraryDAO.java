package com.Library;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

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
}
	


