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

@WebServlet("/viewtask")
public class ViewTaskServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if(session == null || session.getAttribute("user") == null)
		{
		    response.sendRedirect("login.html");
		    return;
		}
		
		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		TaskDao dao = new TaskDao();

		int user_id =
				(Integer)session.getAttribute("user_id");
		ArrayList<Task> list = dao.getAllTasks(user_id);

		out.println("<html>");
		out.println("<head>");
		out.println("<title>View Tasks</title>");
		out.println("<style>");

		out.println("body{font-family:Arial;background:linear-gradient(135deg,#4facfe,#00f2fe);padding:40px;}");

		out.println(".container{background:white;padding:30px;border-radius:20px;}");

		out.println("table{width:100%;border-collapse:collapse;}");

		out.println("th{background:#667eea;color:white;padding:15px;}");

		out.println("td{padding:15px;border-bottom:1px solid #ddd;text-align:center;}");

		out.println("tr:hover{background:#f5f5f5;}");

		out.println("h1{text-align:center;margin-bottom:30px;}");
		
		out.println("button{padding:10px 18px;border:none;border-radius:8px;color:white;cursor:pointer;font-size:14px;margin-right:8px;}");

		out.println(".update-btn{background:#667eea;}");

		out.println(".delete-btn{background:#ff4d4d;}");

		out.println(".update-btn:hover{background:#5563d6;}");

		out.println(".delete-btn:hover{background:#e63939;}");
		
		out.println("@media(max-width:768px){");

		out.println(".container{padding:15px;}");

		out.println("table{font-size:12px;}");

		out.println("th,td{padding:8px;}");

		out.println("button{"
		+ "width:100%;"
		+ "margin-top:5px;"
		+ "margin-right:0;}");

		out.println("td{word-break:break-word;}");

		out.println("body{padding:10px;}");

		out.println("h1{font-size:24px;}");

		out.println("}");


		out.println("</style>");

		out.println("</head>");

		out.println("<body>");
		out.println("<div class='container'>");
		out.println("<h1>All Tasks</h1>");
		out.println("<table>");

		out.println("<tr>");

		out.println("<th>ID</th>");
		out.println("<th>Title</th>");
		out.println("<th>Description</th>");
		out.println("<th>Priority</th>");
		out.println("<th>Status</th>");
		out.println("<th>Deadline</th>");
		out.println("<th>Action</th>");

		out.println("</tr>");

		for (Task t : list) {
			out.println("<tr>");

			out.println("<td>" + t.getTask_id() + "</td>");

			out.println("<td>" + t.getTask_title() + "</td>");

			out.println("<td>" + t.getTask_description() + "</td>");

			out.println("<td>" + t.getPriority() + "</td>");

			out.println("<td>"+t.getStatus()+"</td>");

			out.println("<td>" + t.getDeadline() + "</td>");

			out.println("<td>");

			out.println("<a href='update_task.html?id="+t.getTask_id()+"'>");

			out.println("<button class='update-btn'>Update</button>");

			out.println("</a>");

			out.println("<a href='deletetask?id="+t.getTask_id()+"'>");

			out.println("<button class='delete-btn'>Delete</button>");

			out.println("</a>");

			out.println("</td>");
			out.println("</tr>");
			
		}
		out.println("</table>");

		out.println("</div>");

		out.println("</body>");

		out.println("</html>");

	}

}
