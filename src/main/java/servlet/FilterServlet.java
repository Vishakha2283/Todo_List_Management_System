package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import dao.TaskDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Task;

@WebServlet("/filtertask")
public class FilterServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);

		if(session == null || session.getAttribute("user") == null)
		{
		    response.sendRedirect("login.html");
		    return;
		}
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		String priority=request.getParameter("priority");
		String status=request.getParameter("status");
		String deadline=request.getParameter("deadline");
		
		TaskDao dao=new TaskDao();
		
		int user_id =
				(Integer)session.getAttribute("user_id");

				ArrayList<Task> list =
				dao.filterTasks(user_id,
				priority,
				status,
				deadline);
				
		out.println("<h2>Filtered Tasks</h2>");
		
		for(Task t:list)
		{
			out.println("<div style='"
                    + "background:white;"
                    + "padding:20px;"
                    + "margin:20px;"
                    + "border-radius:15px;'>");
			
			out.println("<h3>"+t.getTask_title()+"</h3>");

            out.println("<p>"+t.getTask_description()+"</p>");

            out.println("<p>Status : "+t.getStatus()+"</p>");

            out.println("<p>Priority : "+t.getPriority()+"</p>");

            out.println("<p>Deadline : "+t.getDeadline()+"</p>");

            out.println("</div>");
		}
	}

}
