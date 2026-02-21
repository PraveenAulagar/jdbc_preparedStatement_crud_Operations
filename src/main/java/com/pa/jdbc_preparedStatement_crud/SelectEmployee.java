package com.pa.jdbc_preparedStatement_crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SelectEmployee {
	
	public static void main(String[] args) throws Exception {
		
		// create scanner class object to save data dynamically
		Scanner sc= new Scanner(System.in);
		
		// save the diverClass, url, username,password in string variables
		String diverClass="com.mysql.cj.jdbc.Driver";
		String url="jdbc:mysql://localhost:3306/jdbc_ps_crud";
		String username="root";
		String password="root";
		String sql_update_query="select * from employee where emp_id=?";
		
		//Load the driver
		Class.forName(diverClass);
		
		//Establish the connection
		Connection connection= DriverManager.getConnection(url,username,password);
		
		//create prepared statement using connection and pass sql query in it;
		PreparedStatement preparedStatement= connection.prepareStatement(sql_update_query); 
		
		System.out.println("enter the employee id to be selected");
		int id = sc.nextInt();
		
		//close the scanner class after finishing the input
		sc.close();
		
		// to fetch individual employee we need to set the emp_id parameter in index column parameter as below
		preparedStatement.setInt(1, id);
		
		// we use result set object to store the data from the database
		ResultSet resultSet=preparedStatement.executeQuery();
		
		//the loop will run untill their will be next line 
		while(resultSet.next())
		{
			System.out.println(resultSet.getInt("emp_id"));
			System.out.println(resultSet.getString("emp_name"));
			System.out.println(resultSet.getString("emp_department"));
			System.out.println(resultSet.getString("emp_salary"));
		}
		
		System.out.println("Employee details fetched successfully using prepared statement");
	}

}
