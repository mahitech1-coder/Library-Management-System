package com.Library;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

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
	public String AddDoctor(@ModelAttribute("library") Library library) {
		librarydao.insert(library);
		return "redirect:/index";

	}
	
	@RequestMapping(value="/view-books",method=RequestMethod.GET)
	public String viewBooks(Model model) {
		List<Library>books=librarydao.getAllBooks();
		model.addAttribute("books", books);
		return "view-books";
		
	
	}

}
