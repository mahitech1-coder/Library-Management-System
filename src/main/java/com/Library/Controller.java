package com.Library;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@org.springframework.stereotype.Controller
public class Controller {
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
	public String AddBooks(@ModelAttribute("library") Library library) {
		librarydao.insert(library);
		return "redirect:/index";

	}

	@RequestMapping(value = "/view-books", method = RequestMethod.GET)
	public String viewBooks(Model model) {
		List<Library> books = librarydao.getAllBooks();
		model.addAttribute("books", books);
		return "view-books";

	}

	@RequestMapping(value = "/edit-books/{id}", method = RequestMethod.GET)
	public String editbook(@PathVariable("id") int id, Model model) {
		Library library = librarydao.getBookById(id);
		model.addAttribute("library", library);
		return "edit-books";
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public String UpdateBook(@ModelAttribute("library") Library library) {
		librarydao.updateBook(library);
		return "redirect:/view-books";
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public String DeleteBook(@RequestParam("bookId") int bookid) {
		librarydao.deleteBook(bookid);
		return "redirect:/";
	}

	@RequestMapping(value = "/searchById", method = RequestMethod.GET)
	public String searchById(@RequestParam("bookId") int bookId, Model model) {
		Library library = librarydao.getBookById(bookId);
		model.addAttribute("library", library);
		return "search-result";

	}

	@RequestMapping(value = "/searchByName", method = RequestMethod.GET)
	public String searchByName(@RequestParam("bookName") String bookName, Model model) {
		List<Library> books = librarydao.getBookByName(bookName);
		model.addAttribute("books", books);
		return "search-by-name";
	}

	@RequestMapping(value="/searchByCategory",method=RequestMethod.GET)
	public String SearchByCategory(@RequestParam("category") String category,Model model) {
		List<Library> books=librarydao.getBookByCategory(category);
		model.addAttribute("books",books);
		return "category";
	}
	@RequestMapping(value="/searchByAuthor",method=RequestMethod.GET)
	public String SearchByAuthor(@RequestParam("authorName")String authorName, Model model) {
		List<Library> books=librarydao.getAuthorByName(authorName);
		model.addAttribute("books", books);
		model.addAttribute("authorName", authorName);
		return "author";
		
	}
	@RequestMapping(value="/searchByIsbn",method=RequestMethod.GET)
	public String SearchByIsbn(@RequestParam("isbn")String isbn, Model model) {
		List<Library> books=librarydao.getBookByISBN(isbn);
		model.addAttribute("books", books);
		model.addAttribute("isbn", isbn);
		return "isbn";
		
	}
	@RequestMapping(value="/searchBookByPublisher",method=RequestMethod.GET)
	public String SearchBookByPublisher(@RequestParam("publisher")String publisher, Model model) {
		List<Library> books=librarydao.getBookByPublisher(publisher);
		model.addAttribute("books", books);
		model.addAttribute("publisher", publisher);
		return "publisher";
		
	}

}
