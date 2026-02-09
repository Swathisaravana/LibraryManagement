package in.kce.book.service;

import  in.kce.book.bean.BookBean;
import in.kce.book.dao.BookDAO;

public class Administrator {

	public String addBook(BookBean bookbean) {
		
	

		    if (bookbean == null ||
		        bookbean.getBookName() == null ||
		        bookbean.getBookName().trim().isEmpty() ||
		        bookbean.getBookType() == ' ' ||
		        (bookbean.getBookType() != 'G' && bookbean.getBookType() != 'T') ||
		        bookbean.getCost() == 0 ||
		        bookbean.getAuthor() == null ||
		        bookbean.getAuthor().getAuthorName() == null ||
		        bookbean.getAuthor().getAuthorName().trim().isEmpty()) {

		        return "INVALID";
		    }

		    
		    int result = new BookDAO().createBook(bookbean);

		    if (result ==1) {
		        return "SUCCESS";
		    }

		    return "FAILURE";
		}
	public BookBean viewBook(String isbn) {
		
	

		    if (isbn == null || isbn.isEmpty()) {
		        return null;
		    }

		    BookDAO bookDAO = new BookDAO();
		    return bookDAO.fetchBook(isbn);
		}

	}