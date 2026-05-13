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
		
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		UserDao dao = new UserDao();

		User u = dao.loginUser(email, password);

		System.out.println(u);

		if (u != null) {

			HttpSession session = request.getSession();

			// store full user object
			session.setAttribute("user", u);

			// store user id separately
			session.setAttribute("user_id", u.getId());

			response.sendRedirect("home.html");

		} else {

			response.getWriter().println("Invalid Email or Password");
		}
	}

}
