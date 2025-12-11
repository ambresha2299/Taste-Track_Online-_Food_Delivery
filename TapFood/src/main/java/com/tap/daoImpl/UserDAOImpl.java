package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDAO;
import com.tap.model.User;
import com.tap.utility.DBConnection;

public class UserDAOImpl implements UserDAO {

	
	private static final String INSERT_USER_QUERY="INSERT into `user` (`name`,`username`,`password`,`email`,`address`,`phone`,`role`,`createddate`,`lastlogindate`) values(?,?,?,?,?,?,?,?,?)";
	private static final String GET_USER_QUERY="SELECT * FROM `user` WHERE `userid`=?";
	private static final String UPDATE_USER_QUERY="UPDATE `user` SET `name`=? ,`password`=?,  `phone`=?, `address`=?, `role`=? WHERE `userid=?`";
	private static final String DELETE_USET_QUERY="DELETE FROM `user` WHERE `userid`=?";
	private static final String GET_ALL_USER_QUERY="SELECT * FROM `user`";


	@Override
	public  int addUser(User user) {
		
		int res=0;
		try(Connection connetion=DBConnection.getConnection();
			PreparedStatement prepareStatement=connetion.prepareStatement(INSERT_USER_QUERY);) {
			
			
			prepareStatement.setString(1, user.getName());
			prepareStatement.setString(2, user.getUsername());
			prepareStatement.setString(3, user.getPassword());
			prepareStatement.setString(4, user.getEmail());
			prepareStatement.setString(5, user.getAddress());
			prepareStatement.setString(6, user.getPhone());
			prepareStatement.setString(7, user.getRole());
			prepareStatement.setTimestamp(8, new Timestamp(System.currentTimeMillis()));			
			prepareStatement.setTimestamp(9, new Timestamp(System.currentTimeMillis()));			
			
			 res=prepareStatement.executeUpdate();
			
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public User getUser(int userId) {
		
	User user=null;
	try(Connection connection =DBConnection.getConnection();
		PreparedStatement prepareStatement=connection.prepareStatement(GET_USER_QUERY);) {
		
		
		prepareStatement.setInt(1, userId);
		
		ResultSet resultSet=prepareStatement.executeQuery();
		
		
		while(resultSet.next())
		{
			int id=resultSet.getInt("userId");
			String name=resultSet.getString("name");
			String username=resultSet.getString("username");
			String password=resultSet.getString("password");
			String email=resultSet.getString("email");
			String address=resultSet.getString("address");
			String phone=resultSet.getString("phone");
			String role=resultSet.getString("role");
			
			user=new User(id, name, username, password, email, address, phone, role, null, null);
		}
		

		
		
		
	} catch (SQLException e) {
		e.printStackTrace();
	}
		return user;
	}

	@Override
	public void updateUser(User user) {
		
		
		try(Connection connection =DBConnection.getConnection();
			PreparedStatement prepareStatement=connection.prepareStatement(UPDATE_USER_QUERY);) {
			
			prepareStatement.setString(1, user.getName());
			prepareStatement.setString(2, user.getPassword());
			prepareStatement.setString(3, user.getPhone());
			prepareStatement.setString(4, user.getAddress());
			prepareStatement.setString(5, user.getRole());
			prepareStatement.setInt(6, user.getUserId());
			
			int res=prepareStatement.executeUpdate();
			
			System.out.println(res);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteUser(int userId) {
		
		try(Connection connection =DBConnection.getConnection();
			PreparedStatement prepareStatement=connection.prepareStatement(DELETE_USET_QUERY);	) {
			
			prepareStatement.setInt(1, userId);
			
			prepareStatement.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<User> getAllUsers() {
		
		
		ArrayList<User>userList=new ArrayList<User>();
		
		try (Connection connection =DBConnection.getConnection();
			Statement statement=connection.createStatement();){
			
			
			ResultSet resultSet=statement.executeQuery(GET_ALL_USER_QUERY);
			
			while(resultSet.next())
			{
				int userId=resultSet.getInt("userId");
				String name=resultSet.getString("name");
				String username=resultSet.getString("username");
				String password=resultSet.getString("password");
				String email=resultSet.getString("email");
				String phone=resultSet.getString("phone");
				String address=resultSet.getString("address");
				String role=resultSet.getString("role");
				
				User user=new User(userId, name, username, password, email, phone, address, role, null, null);
				
				userList.add(user);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return userList;
	}
	
	@Override
	public User validateUser(String username, String password) {

	    User user = null;

	    String sql = "SELECT * FROM `user` WHERE `username`=? AND `password`=?";

	    try (Connection connection = DBConnection.getConnection();
	         PreparedStatement ps = connection.prepareStatement(sql)) {

	        ps.setString(1, username);
	        ps.setString(2, password);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            user = new User();
	            user.setUserId(rs.getInt("userId"));
	            user.setName(rs.getString("name"));
	            user.setUsername(rs.getString("username"));
	            user.setPassword(rs.getString("password"));
	            user.setEmail(rs.getString("email"));
	            user.setAddress(rs.getString("address"));
	            user.setPhone(rs.getString("phone"));
	            user.setRole(rs.getString("role"));
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return user;
	}


	
}
