package servlet;

import java.io.IOException;

import dao.TaskDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

@WebServlet("/deletetask")
public class DeleteTaskServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("user") == null) {
			response.sendRedirect("login.html");
			return;
		}

		User u = (User) session.getAttribute("user");

		int user_id = u.getId();

		int task_id = Integer.parseInt(request.getParameter("id"));

		TaskDao dao = new TaskDao();

//		int user_id =
//				(Integer)session.getAttribute("user_id");
//
		boolean status = dao.deleteTask(task_id, user_id);

		if (status) {
			response.sendRedirect("viewtask");
		} else {
			response.getWriter().println("Task not deleted");
		}
	}

}
