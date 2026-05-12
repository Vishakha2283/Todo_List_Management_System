package servlet;

import java.io.IOException;

import dao.TaskDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deletetask")
public class DeleteTaskServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		int task_id=Integer.parseInt(request.getParameter("id"));
		
		TaskDao dao=new TaskDao();
		
		boolean status=dao.deleteTask(task_id);
		
		if(status)
		{
			response.sendRedirect("viewtask");
		}
		else
		{
			response.getWriter().println("Task not deleted");
		}
	}

}
