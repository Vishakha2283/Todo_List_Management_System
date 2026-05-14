package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.Task;
import util.DBConnection;

public class TaskDao {
	Connection con;

	public TaskDao() {
		con = DBConnection.getConnection();
	}

	// add task

	public boolean addTask(Task t) {
		boolean status = false;
		try {
			String sql = "insert into tasks(user_id,task_title,task_description,priority,status,deadline) values(?,?,?,?,?,?)";

			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, t.getUser_id());
			ps.setString(2, t.getTask_title());
			ps.setString(3, t.getTask_description());
			ps.setString(4, t.getPriority());
			ps.setString(5, t.getStatus());
			ps.setString(6, t.getDeadline());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = true;
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return status;
	}

	// view task

	public ArrayList<Task> getAllTasks(int user_id) {
		ArrayList<Task> list = new ArrayList<>();

		try {
			String sql = "select * from tasks where user_id=?";

			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setInt(1, user_id);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Task t = new Task();

				t.setTask_id(rs.getInt("task_id"));
				t.setTask_title(rs.getString("task_title"));
				t.setTask_description(rs.getString("task_description"));
				t.setPriority(rs.getString("priority"));
				t.setStatus(rs.getString("status"));
				t.setDeadline(rs.getString("deadline"));

				list.add(t);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return list;
	}

	// update task

	public boolean updateTask(Task t) {
		boolean status = false;

		try {
			String sql = "update tasks set task_description=?, priority=?, status=? where task_id=? and user_id=?";

			PreparedStatement ps = con.prepareStatement(sql);

			ps.setString(1, t.getTask_description());
			ps.setString(2, t.getPriority());
			ps.setString(3, t.getStatus());
			ps.setInt(4, t.getTask_id());
			ps.setInt(5, t.getUser_id());

			int i = ps.executeUpdate();

			if (i > 0) {
				status = true;
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return status;
	}

	// delete task

	public boolean deleteTask(int task_id, int user_id) {
		boolean status = false;

		try {
			String sql = "delete from tasks where task_id=? and user_id=?";

			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, task_id);
			ps.setInt(2, user_id);

			int i = ps.executeUpdate();

			if (i > 0) {
				status = true;
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return status;
	}

	// search task

	public ArrayList<Task> searchTaskByName(int user_id, String keyword) {
		ArrayList<Task> list = new ArrayList<>();

		try {
			String sql = "select * from tasks where user_id=? and task_title like ?";

			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, user_id);
			ps.setString(2, "%" + keyword + "%");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Task t = new Task();

				t.setTask_id(rs.getInt("task_id"));
				t.setTask_title(rs.getString("task_title"));
				t.setTask_description(rs.getString("task_description"));
				t.setStatus(rs.getString("status"));

				list.add(t);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return list;
	}

	// filter task

	public ArrayList<Task> filterTasks(
			int user_id,
			String priority,
			String status,
			String deadline) {
		ArrayList<Task> list = new ArrayList<>();

		try {
			String sql =
					"select * from tasks where user_id=? and priority like ? and status like ? and deadline like ?";

			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, user_id);
			ps.setString(2, "%" + priority + "%");
			ps.setString(3, "%" + status + "%");
			ps.setString(4, "%" + deadline + "%");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Task t = new Task();

				t.setTask_id(rs.getInt("task_id"));
				t.setTask_title(rs.getString("task_title"));
				t.setTask_description(rs.getString("task_description"));
				t.setStatus(rs.getString("status"));
				t.setPriority(rs.getString("priority"));
				t.setDeadline(rs.getString("deadline"));
				
				list.add(t);

			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return list;
	}
	
	// Total Task Methods
	
	public int getTotalTasks(int user_id)
	{
		int count=0;
		
		try
		{
			String sql="select count(*) from tasks where user_id=?";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setInt(1, user_id);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next())
			{
				count=rs.getInt(1);
			}
					
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return count;
	}
	
	// Completed Task
	
	public int getCompletedTasks(int user_id)
	{
		int count=0;
		
		try
		{
			String sql="select count(*) from tasks where user_id=? and status='completed'";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, user_id);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next())
			{
				count=rs.getInt(1);
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return count;
	}
	
	// Pending task
	
	public int getPendingTasks(int user_id)
	{
		int count=0;
		
		try
		{
			String sql="Select count(*) from tasks where user_id=? and status='Pending'";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, user_id);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next())
			{
				count=rs.getInt(1);
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return count;
	}
	
	// In_Process Task
	
	public int getInProcessTasks(int user_id)
	{
		int count=0;
		
		try
		{
			String sql="select count(*) from tasks where user_id=? and status='In-Process'";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, user_id);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next())
			{
				count=rs.getInt(1);
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return count;
	}
	
	// High Task
	
	public int getHighPriorityTasks(int user_id)
	{
		int count=0;
		
		try
		{
			String sql = "select count(*) from tasks where user_id=? and priority='High'";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setInt(1, user_id);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next())
			{
				count=rs.getInt(1);
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return count;
	}
}
