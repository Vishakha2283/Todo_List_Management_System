package servlet;

import java.io.IOException;

import dao.UserDao;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;


@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		
		UserDao dao=new UserDao();
		
		User u=dao.loginUser(email, password);
		System.out.println(u);
		if(u != null)
		{
			HttpSession session=request.getSession();
			
			session.setAttribute("user", u);
			/*
			 * RequestDispatcher r=request.getRequestDispatcher("home.html");
			 * r.forward(request, response);
			 */
			response.sendRedirect("home.html");
		}
		else
		{
			response.getWriter().println("Invalid Email or Password");
		}
	}

}
