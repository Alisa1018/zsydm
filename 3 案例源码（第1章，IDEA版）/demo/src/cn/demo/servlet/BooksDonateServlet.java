package cn.demo.servlet;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;

@WebServlet("/books/donate")
public class BooksDonateServlet extends HttpServlet {
	public void init() throws ServletException {
		this.getServletContext().setAttribute("books", new HashMap<String, Integer>());
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		ServletContext servletContext = request.getServletContext();
		HashMap<String, Integer> books = (HashMap<String, Integer>) request.getServletContext().getAttribute("books");
		String bookName = request.getParameter("book_name").trim();
		int number = Integer.parseInt(request.getParameter("number").trim());
		if (books.containsKey(bookName)) {
			books.put(bookName, books.get(bookName) + number);
		} else {
			books.put(bookName, number);
		}
		servletContext.setAttribute("books", books);
		request.setAttribute("mess", "赠人玫瑰，手留余香，您捐赠的图书将用于贫困区小学图书馆建设，感谢您的爱心付出！");
		request.getRequestDispatcher("/view/donate.jsp").forward(request, response);
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		this.doPost(request, response);
	}
}
