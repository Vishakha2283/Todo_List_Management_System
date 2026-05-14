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

@WebServlet("/searchtask")
public class SearchServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		HttpSession session = request.getSession(false);

		if(session == null || session.getAttribute("user") == null)
		{
		    response.sendRedirect("login.html");
		    return;
		}
		
		response.setContentType("text/html");
		
		PrintWriter out=response.getWriter();
		
		String keyword=request.getParameter("keyword");
		
		int user_id =
				(Integer)session.getAttribute("user_id");
		
		TaskDao dao=new TaskDao();

				ArrayList<Task> list =
				dao.searchTaskByName(user_id, keyword);
		
		out.println("<h2>Search Result</h2>");
		
		for(Task t:list)
		{
			out.println("<div style='"
					+ "background:white;"
					+ "padding:20px;"
					+ "margin:20px;"
					+ "border-radius:15px;"
					+ "box-shadow:0 5px 15px rgba(0,0,0,0.2);'>");

					out.println("<h3 style='color:#667eea;'>"
					        +t.getTask_title()
					        +"</h3>");

					out.println("<p><b>Description :</b> "
					        +t.getTask_description()
					        +"</p>");

					out.println("<p><b>Status :</b> "
					        +t.getStatus()
					        +"</p>");

					out.println("</div>");
		}
		
		if(list.isEmpty())
		{
		    out.println("<h2>No Task Found</h2>");
		}

}
}
