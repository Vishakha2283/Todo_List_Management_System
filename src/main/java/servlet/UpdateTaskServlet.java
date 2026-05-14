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

@WebServlet("/updatetask")
public class UpdateTaskServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if(session == null || session.getAttribute("user") == null)
		{
		    response.sendRedirect("login.html");
		    return;
		}
		
		int task_id = Integer.parseInt(request.getParameter("task_id"));

		String description = request.getParameter("task_description");

		String priority = request.getParameter("priority");

		String task_status = request.getParameter("status");
		
		Task t=new Task();
		
		t.setTask_id(task_id);
		t.setTask_description(description);
		t.setPriority(priority);
		t.setStatus(task_status);
		
		TaskDao dao=new TaskDao();
		
		boolean status=dao.updateTask(t);
		
		if(status)
		{
			response.sendRedirect("viewtask");
		}
		else
        {
            response.getWriter().println("Task Not Updated");
        }
	}

}
