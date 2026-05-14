package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import dao.TaskDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		HttpSession session = request.getSession(false);
		
		
		if(session == null || session.getAttribute("user") == null)
    	{
    	    response.sendRedirect("login.html");
    	    return;
    	}
		
		int user_id =
				(Integer)session.getAttribute("user_id");
		
		TaskDao dao=new TaskDao();
		
		int total=dao.getTotalTasks(user_id);
		int completed = dao.getCompletedTasks(user_id);
		int pending = dao.getPendingTasks(user_id);
		int inProcess = dao.getInProcessTasks(user_id);
		int high = dao.getHighPriorityTasks(user_id);
		
		response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Dashboard</title>");

       
        out.println("<style>");

        out.println("body {"
                + "margin:0;"
                + "font-family:Arial;"
                + "background:#f4f7fc;"
                + "}");

        out.println("h1 {"
                + "text-align:center;"
                + "margin-top:30px;"
                + "color:#2c3e50;"
                + "}");

        out.println(".stats-container {"
                + "display:flex;"
                + "justify-content:center;"
                + "flex-wrap:wrap;"
                + "gap:20px;"
                + "margin-top:40px;"
                + "}");

        out.println(".stat-card {"
                + "width:200px;"
                + "padding:25px;"
                + "border-radius:15px;"
                + "text-align:center;"
                + "color:white;"
                + "box-shadow:0 8px 20px rgba(0,0,0,0.15);"
                + "transition:0.3s;"
                + "}");

        out.println(".stat-card:hover {"
                + "transform:scale(1.05) translateY(-5px);"
                + "}");

        out.println(".stat-card h2 {"
                + "margin-bottom:10px;"
                + "font-size:18px;"
                + "}");

        out.println(".stat-card p {"
                + "font-size:32px;"
                + "font-weight:bold;"
                + "}");

       
        out.println(".total {background:linear-gradient(135deg,#3498db,#2c80b4);}");
        out.println(".completed {background:linear-gradient(135deg,#2ecc71,#27ae60);}");
        out.println(".pending {background:linear-gradient(135deg,#f39c12,#e67e22);}");
        out.println(".inprocess {background:linear-gradient(135deg,#9b59b6,#8e44ad);}");
        out.println(".high {background:linear-gradient(135deg,#e74c3c,#c0392b);}");

      
        out.println(".back-btn {"
                + "display:block;"
                + "margin:30px auto;"
                + "padding:10px 18px;"
                + "border:none;"
                + "border-radius:8px;"
                + "background:#34495e;"
                + "color:white;"
                + "cursor:pointer;"
                + "font-size:14px;"
                + "}");

        out.println(".back-btn:hover {background:#2c3e50;}");

        out.println("</style>");
        

        out.println("</head>");
        out.println("<body>");

        out.println("<h1>Task Dashboard</h1>");

        out.println("<div class='stats-container'>");

        out.println("<div class='stat-card total'><h2>Total Tasks</h2><p>" + total + "</p></div>");

        out.println("<div class='stat-card completed'><h2>Completed</h2><p>" + completed + "</p></div>");

        out.println("<div class='stat-card pending'><h2>Pending</h2><p>" + pending + "</p></div>");

        out.println("<div class='stat-card inprocess'><h2>In-Process</h2><p>" + inProcess + "</p></div>");

        out.println("<div class='stat-card high'><h2>High Priority</h2><p>" + high + "</p></div>");

        out.println("</div>");

        out.println("<a href='home.html'><button class='back-btn'>Back to Home</button></a>");

        out.println("</body>");
        out.println("</html>");
	}
}
