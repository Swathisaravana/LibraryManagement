package in.kce.book.servlets;

import java.io.IOException;

import in.kce.book.bean.AuthorBean;
import in.kce.book.bean.BookBean;
import in.kce.book.dao.AuthorDAO;
import in.kce.book.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        if (operation == null) {
            response.sendRedirect("Invalid.html");
            return;
        }

        if ("AddBook".equals(operation)) {

            String result = addBook(request);

            if ("SUCCESS".equals(result)) {
                response.sendRedirect("Menu.html");
            }
            else if ("INVALID".equals(result)) {
                response.sendRedirect("Invalid.html");
            }
            else {
                response.sendRedirect("Failure.html");
            }

        } 
        else if ("Search".equals(operation)) {

            String isbn = request.getParameter("isbn");

            BookBean bookBean = viewBook(isbn);

            if (bookBean == null) {
                response.sendRedirect("Invalid.html");
            } 
            else {
                HttpSession session = request.getSession();
                session.setAttribute("book", bookBean);

                RequestDispatcher rd = request.getRequestDispatcher("ViewServlet");
                rd.forward(request, response);
            }
        }
    }

 
    private String addBook(HttpServletRequest request) {

        String isbn = request.getParameter("isbn");
        String bookName = request.getParameter("bookName");
        String bookType = request.getParameter("bookType");
        String authorName = request.getParameter("authorName");
        String cost = request.getParameter("cost");

 
        System.out.println("ISBN: " + isbn);
        System.out.println("Book Name: " + bookName);
        System.out.println("Book Type: " + bookType);
        System.out.println("Author Name: " + authorName);
        System.out.println("Cost: " + cost);

        if (isbn == null || isbn.trim().isEmpty() ||
            bookName == null || bookName.trim().isEmpty() ||
            cost == null || cost.trim().isEmpty() ||
            authorName == null || authorName.trim().isEmpty()) {

            return "INVALID";
        }

        AuthorDAO dao = new AuthorDAO();
        AuthorBean author = dao.getAuthor(authorName);

        if (author == null) {
            System.out.println("Author not found in DB");
            return "INVALID";
        }

        try {
            BookBean bookbean = new BookBean();

            bookbean.setIsbn(isbn);
            bookbean.setBookName(bookName);
            bookbean.setBookType(bookType.charAt(0));
            bookbean.setAuthor(author);
            bookbean.setCost(Float.parseFloat(cost));

            String result = new Administrator().addBook(bookbean);

            System.out.println("Administrator Result: " + result);

            return result;

        } catch (Exception e) {
            e.printStackTrace();
            return "FAILURE";
        }
    }

  
    public BookBean viewBook(String isbn) {
        return new Administrator().viewBook(isbn);
    }
}
