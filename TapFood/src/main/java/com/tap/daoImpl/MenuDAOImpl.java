package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.model.Menu;
import com.tap.utility.DBConnection;

public class MenuDAOImpl implements MenuDAO  {

	
	private static final String INSERT_MENU_QUERY="INSERT into `user` (`restaurantid`,`name`,`description`,`price`,`isActive`,`imagePath`) values(?,?,?,?,?,?)";
	private static final String GET_MENU_QUERY="SELECT * FROM `menu` WHERE `menuid`=?";
	private static final String UPDATE_MENU_QUERY="UPDATE `menu` SET `name`=? ,`description`=?,  `price`=?, `isActive`=?, `imagePath`=?";
	private static final String DELETE_MENU_QUERY="DELETE FROM `menu` WHERE `menuid`=?";
	private static final String GET_ALL_MENU_QUERY="SELECT * FROM `menu`";
	
	@Override
	public void addMenu(Menu menu) {
		
		try(Connection connetion=DBConnection.getConnection();
				PreparedStatement prepareStatement=connetion.prepareStatement(INSERT_MENU_QUERY);) {
				
				
				prepareStatement.setInt(1, menu.getRestaurantId());
				prepareStatement.setString(2, menu.getName());
				prepareStatement.setString(3, menu.getDescription());
				prepareStatement.setDouble(4, menu.getPrice());
				prepareStatement.setBoolean(5, menu.isActive());
				prepareStatement.setString(6, menu.getImagePath());
						
				
				int res=prepareStatement.executeUpdate();
				
				
				
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		
	}

	@Override
	public Menu getMenu(int menuId) {
		
		
		Menu menu=null;
		try(Connection connection =DBConnection.getConnection();
			PreparedStatement prepareStatement=connection.prepareStatement(GET_MENU_QUERY);) {
			
			
			prepareStatement.setInt(1, menuId);
			
			ResultSet resultSet=prepareStatement.executeQuery();
			
			
			while(resultSet.next())
			{
				int menuid=resultSet.getInt("menuid");
				int restaurantid=resultSet.getInt("restaurantid");
				String name=resultSet.getString("name");
				String description=resultSet.getString("description");
				double price=resultSet.getDouble("price");
				boolean isActive=resultSet.getBoolean("isActive");
				String imagePath=resultSet.getString("imagePath");
				
				menu=new Menu(menuid, restaurantid, name, description, price, isActive, imagePath) ;
			}
			

			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		return menu;
	}

	@Override
	public void updateMenu(Menu menu) {
		
		try(Connection connection =DBConnection.getConnection();
				PreparedStatement prepareStatement=connection.prepareStatement(UPDATE_MENU_QUERY);) {
				
				prepareStatement.setString(1, menu.getName());
				prepareStatement.setString(2, menu.getDescription());
				prepareStatement.setDouble(3, menu.getPrice());
				prepareStatement.setBoolean(4, menu.isActive());
				prepareStatement.setString(5, menu.getImagePath());
				
				int res=prepareStatement.executeUpdate();
				
				System.out.println(res);
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		
	}

	@Override
	public void deleteMenu(int menuId) {
		
		try(Connection connection =DBConnection.getConnection();
				PreparedStatement prepareStatement=connection.prepareStatement(DELETE_MENU_QUERY);	) {
				
				prepareStatement.setInt(1, menuId);
				
				prepareStatement.executeUpdate();
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		
	}
	@Override
	public List<Menu> getAllMenu(int restaurantId) {

	    ArrayList<Menu> menuList = new ArrayList<>();

	    String sql = "SELECT * FROM menu WHERE restaurantid = ?";

	    try (Connection connection = DBConnection.getConnection();
	         PreparedStatement ps = connection.prepareStatement(sql)) {

	        ps.setInt(1, restaurantId);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            int menuid = rs.getInt("menuid");
	            int restaurantid = rs.getInt("restaurantid");
	            String name = rs.getString("name");
	            String description = rs.getString("description");
	            double price = rs.getDouble("price");
	            boolean isActive = rs.getBoolean("isActive");
	            String imagePath = rs.getString("imagePath");

	            Menu menu = new Menu(menuid, restaurantid, name, description, price, isActive, imagePath);

	            menuList.add(menu);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return menuList;
	}

}
