package com.Library;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@org.springframework.stereotype.Controller
public class Controller {
	private static final Logger logger =
	        LoggerFactory.getLogger(Controller.class);
	@Autowired
	LibraryDAO librarydao;

	@RequestMapping("/")
	public String home() {
		return "index";
	}

	@RequestMapping(value = "/add-books", method = RequestMethod.GET)
	public String ShowAddBooks(Model model) {
		model.addAttribute("library", new Library());
		return "add-books";
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public String AddBooks(@ModelAttribute("library") Library library,Model model) {
		
		try {
			logger.info("AddBooks method started");
		    librarydao.insert(library);

		    logger.info("Book added successfully: {}", library.getBookName());

		    return "redirect:/index";

		} catch (DataAccessException e) {

		    logger.error("Database error while adding book", e);

		    model.addAttribute("errorMessage",
		            "Database error. Unable to add book. Please try again.");
		}
		    return "add-books";
		}

	@RequestMapping(value = "/view-books", method = RequestMethod.GET)
	public String viewBooks(Model model) {
		    
		try {
	        List<Library> books = librarydao.getAllBooks();
	        model.addAttribute("books", books);

	    } catch (DataAccessException e) {

	        model.addAttribute("errorMessage",
	                "Database error. Unable to retrieve books. Please try again.");
	    }

	    return "view-books";
	}

	@RequestMapping(value = "/edit-books/{id}", method = RequestMethod.GET)
	public String editbook(@PathVariable("id") int id, Model model) {
		Library library = librarydao.getBookById(id);
		model.addAttribute("library", library);
		return "edit-books";
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public String UpdateBook(@ModelAttribute("library") Library library,Model model) {
		try {
	        librarydao.updateBook(library);

	        return "redirect:/view-books";

	    } catch (DataAccessException e) {

	        model.addAttribute("errorMessage",
	                "Database error. Unable to update book. Please try again.");

	        return "edit-books";
	    }
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public String DeleteBook(@RequestParam("bookId") int bookid,Model model) {
		 try {
		        librarydao.deleteBook(bookid);

		        return "redirect:/";

		    } catch (DataAccessException e) {

		        model.addAttribute("errorMessage",
		                "Database error. Unable to delete book. Please try again.");

		        return "index";
		    }
		}

	@RequestMapping(value = "/searchById", method = RequestMethod.GET)
	public String searchById(@RequestParam("bookId") int bookId, Model model) {
		try {
		Library library = librarydao.getBookById(bookId);
		model.addAttribute("library", library);
		}
		catch (EmptyResultDataAccessException e) {

	        model.addAttribute("message", "Book not found with ID: " + bookId);
	    }
		return "search-result";

	}
	@RequestMapping(value = "/searchByName", method = RequestMethod.GET)
	public String searchByName(@RequestParam("bookName") String bookName, Model model) {
		
	    if (bookName.trim().isEmpty()) {
	        model.addAttribute("message", "Book name cannot be empty");
	        return "search-by-name";
	    }
	    try {

	    List<Library> books = librarydao.getBookByName(bookName.trim());

	    if (books.isEmpty()) {
	        model.addAttribute("message", "No book found with name: " + bookName);
	    } else {
	        model.addAttribute("books", books);
	    }
	    }
	    catch (DataAccessException e) {

	        model.addAttribute("message",
	                "Database error. Unable to search book. Please try again.");
	    }

	    return "search-by-name";
	}


	@RequestMapping(value = "/searchByCategory", method = RequestMethod.GET)
	public String SearchByCategory(@RequestParam("category") String category, Model model) {

	    if (category.trim().isEmpty()) {
	        model.addAttribute("message", "Category cannot be empty");
	        return "category";
	    }
	    try {

	    List<Library> books = librarydao.getBookByCategory(category.trim());

	    if (books.isEmpty()) {
	        model.addAttribute("message", "No book found with category: " + category);
	    } else {
	        model.addAttribute("books", books);
	    }
	    }
	    catch (DataAccessException e) {

	        model.addAttribute("message",
	                "Database error. Unable to search book. Please try again.");
	    }

	    return "category";
	}


	@RequestMapping(value = "/searchByAuthor", method = RequestMethod.GET)
	public String SearchByAuthor(@RequestParam("authorName") String authorName, Model model) {

	    if (authorName.trim().isEmpty()) {
	        model.addAttribute("message", "Author name cannot be empty");
	        return "author";
	    }
	    try {

	    List<Library> books = librarydao.getAuthorByName(authorName.trim());

	    if (books.isEmpty()) {
	        model.addAttribute("message", "No book found with author: " + authorName);
	    } else {
	        model.addAttribute("books", books);
	        model.addAttribute("authorName", authorName);
	    }
	    }
	    catch (DataAccessException e) {

	        model.addAttribute("message",
	                "Database error. Unable to search book. Please try again.");
	    }

	    return "author";
	}


	@RequestMapping(value = "/searchByIsbn", method = RequestMethod.GET)
	public String SearchByIsbn(@RequestParam("isbn") String isbn, Model model) {

	    if (isbn.trim().isEmpty()) {
	        model.addAttribute("message", "ISBN cannot be empty");
	        return "isbn";
	    }
	    try {

	    List<Library> books = librarydao.getBookByISBN(isbn.trim());

	    if (books.isEmpty()) {
	        model.addAttribute("message", "No book found with ISBN number: " + isbn);
	    } else {
	        model.addAttribute("books", books);
	        model.addAttribute("isbn", isbn);
	    }
	    }
	    catch (DataAccessException e) {

	        model.addAttribute("message",
	                "Database error. Unable to search book. Please try again.");
	    }

	    

	    return "isbn";
	}


	@RequestMapping(value = "/searchBookByPublisher", method = RequestMethod.GET)
	public String SearchBookByPublisher(
	        @RequestParam("publisher") String publisher, Model model) {

	    if (publisher.trim().isEmpty()) {
	        model.addAttribute("message", "Publisher cannot be empty");
	        return "publisher";
	    }
	    try {

	    List<Library> books = librarydao.getBookByPublisher(publisher.trim());

	    if (books.isEmpty()) {
	        model.addAttribute("message", "No book found with publisher: " + publisher);
	    } else {
	        model.addAttribute("books", books);
	        model.addAttribute("publisher", publisher);
	    }
	    }
	    catch (DataAccessException e) {

	        model.addAttribute("message",
	                "Database error. Unable to search book. Please try again.");
	    }

	    return "publisher";
	}
}

	
