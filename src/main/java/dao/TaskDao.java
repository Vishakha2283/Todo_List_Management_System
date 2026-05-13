package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.Task;
import util.DBConnection;

public class TaskDao 
{
	Connection con;
	
	public TaskDao()
	{
		con=DBConnection.getConnection();
	}
	
	// add task
	
	public boolean addTask(Task t)
	{
		boolean status=false;
		try
		{
			String sql="insert into tasks(user_id,task_title,task_description,priority,status,deadline) values(?,?,?,?,?,?)";
			
			PreparedStatement ps=con.prepareStatement(sql);
			
			ps.setInt(1, t.getUser_id());
			ps.setString(2, t.getTask_title());
			ps.setString(3, t.getTask_description());
			ps.setString(4, t.getPriority());
			ps.setString(5, t.getStatus());
			ps.setString(6, t.getDeadline());
			
			int rows=ps.executeUpdate();
			
			if(rows > 0)
			{
				status=true;
			}
			
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return status;
	}
	
	// view task
	
	public ArrayList<Task> getAllTasks()
	{
		ArrayList<Task> list=new ArrayList<>();
		
		try
		{
			String sql="select * from tasks";
			
			PreparedStatement ps=con.prepareStatement(sql);
			
			ResultSet rs=ps.executeQuery();
			
			while(rs.next())
			{
				Task t=new Task();
				
				t.setTask_id(rs.getInt("task_id"));
				t.setTask_title(rs.getString("task_title"));
				t.setTask_description(rs.getString("task_description"));
				t.setPriority(rs.getString("priority"));
				t.setStatus(rs.getString("status"));
				t.setDeadline(rs.getString("deadline"));
				
				list.add(t);
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return list;
	}
	
	//update task
	
	public boolean updateTask(Task t)
	{
		boolean status=false;
		
		try
		{
			String sql="update tasks set task_description=?, priority=?, status=? where task_id=?";
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1, t.getTask_description());
			ps.setString(2, t.getPriority());
			ps.setString(3, t.getStatus());
			ps.setInt(4, t.getTask_id());
			
			int i=ps.executeUpdate();
			
			if(i > 0)
			{
				status=true;
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return status;
	}
	
	//delete task
	
	public boolean deleteTask(int task_id)
	{
		boolean status=false;
		
		try
		{
			String sql="delete from tasks where task_id=?";
			
			PreparedStatement ps=con.prepareStatement(sql);
			
			ps.setInt(1, task_id);
			
			int i=ps.executeUpdate();
			
			if(i>0)
			{
				status=true;
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return status;
	}
}
