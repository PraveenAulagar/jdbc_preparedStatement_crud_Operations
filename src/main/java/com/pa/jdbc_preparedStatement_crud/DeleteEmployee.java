package com.pa.jdbc_preparedStatement_crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteEmployee {
	
	public static void main(String[] args) throws Exception {
		
		// create scanner class object to save data dynamically
		Scanner sc= new Scanner(System.in);
		
		// save the diverClass, url, username,password in string variables
		String diverClass="com.mysql.cj.jdbc.Driver";
		String url="jdbc:mysql://localhost:3306/jdbc_ps_crud";
		String username="root";
		String password="root";
		String sql_delete_query="delete from employee where emp_id=?";
		
		//Load the driver
		Class.forName(diverClass);
		
		//Establish the connection
		Connection connection= DriverManager.getConnection(url,username,password);
		
		//create prepared statement using connection
		PreparedStatement preparedStatement= connection.prepareStatement(sql_delete_query); 
		
		System.out.println("enter the employee id to be deleted");
		int id=sc.nextInt();
		
		//close the scanner class after finishing the input
		sc.close();
		
		// to delete individual employee we need to set the emp_id parameter in index column parameter as below
		preparedStatement.setInt(1, id);
		
		preparedStatement.execute();
		connection.close();
		
		System.out.println("Employee deleted succesfully");
		
	}

}
