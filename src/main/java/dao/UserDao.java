package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.User;
import util.DBConnection;

public class UserDao 
{
	Connection con;
	
	public UserDao()
	{
		con=DBConnection.getConnection();
	}
	
	//register
	
	public boolean registerUser(User u)
	{
		boolean status=false;
		try
		{
			String sql="insert into users(name,email,password,mobile) values(?,?,?,?)";
			
			PreparedStatement ps=con.prepareStatement(sql);
			
			ps.setString(1, u.getName());
			ps.setString(2, u.getEmail());
			ps.setString(3, u.getPassword());
			ps.setString(4, u.getMobile());
			
			int rows=ps.executeUpdate();
			
			if(rows > 0)
			{
				status = true;
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return status;
		
	}
	
	//login
	
	public User loginUser(String email, String password)
	{
		System.out.println(email+"\t"+password);
		User u=null;
		
		try
		{
			String sql="select * from users where  email=? and password=?";
			
			PreparedStatement ps=con.prepareStatement(sql);
			
			ps.setString(1, email);
			ps.setString(2, password);
			
			ResultSet rs=ps.executeQuery();
			
			if(rs.next())
			{
				u = new User();
				
				u.setId(rs.getInt("user_id"));
				u.setName(rs.getString("name"));
				u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                u.setMobile(rs.getString("mobile"));
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return u;
	}
}
