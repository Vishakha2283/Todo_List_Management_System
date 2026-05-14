package servlet;

import java.io.IOException;

import dao.TaskDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Task;

@WebServlet("/addtask")
public class AddTaskServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);

		if(session == null || session.getAttribute("user") == null)
		{
		    response.sendRedirect("login.html");
		    return;
		}
		
		int user_id =
		(Integer)session.getAttribute("user_id");
		
		System.out.println(session.getAttribute("user_id"));
		
		String task_title = request.getParameter("task_title");
		String task_description = request.getParameter("task_description");
		String priority = request.getParameter("priority");
		String status = request.getParameter("status");
		String deadline = request.getParameter("deadline");
		
		Task t=new Task(user_id, 0, task_title,task_description,priority,status,deadline);
		
		TaskDao dao=new TaskDao();
		
		boolean status1=dao.addTask(t);
		
		if(status1)
		{
			response.sendRedirect("success.html");
		}
		else
		{
			response.getWriter().println("Not add task");
		}
	}

}
