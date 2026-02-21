package com.pa.jdbc_preparedStatement_crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class SaveEmployee {
	
	public static void main(String[] args) throws Exception {
		
		// create scanner class object to save data dynamically
		Scanner sc= new Scanner(System.in);
		
		// save the diverClass, url, username,password in string variables
		String diverClass="com.mysql.cj.jdbc.Driver";
		String url="jdbc:mysql://localhost:3306/jdbc_ps_crud";
		String username="root";
		String password="root";
		String sql_insert_query="insert into employee values(?,?,?,?)";
		
		//Load the driver
		Class.forName(diverClass);
		
		//Establish the connection
		Connection connection= DriverManager.getConnection(url,username,password);
		
		//create prepared statement using connection
		PreparedStatement preparedStatement= connection.prepareStatement(sql_insert_query); 
		
		System.out.println("enter the no. employee you want to save");
		int enteries=sc.nextInt();
		int count=0;
		
		//while loop will run untill count is smaller the enteries
		while(count<enteries)
		{
			//Scanner class has different methods to store different different datatypes respectively
			//we have used those methods accordingly
			System.out.println("enter the employee id");
			int id=sc.nextInt();
			System.out.println("enter the employee name");
			String name =sc.next();
			System.out.println("enter the employee department");
			String department=sc.next();
			System.out.println("enter the employee salary");
			double salary=sc.nextDouble();
			
			//close the scanner class after finishing the input
			sc.close();
			
			// we have the set the parameter using column index number/ column label;
			//here we have use column index number
			//we use set() of prepared statement to insert values for respectively columns of database
			//id variable stores int datatype, hence we use setInt()
			preparedStatement.setInt(1, id);
			
			//name variable stores String datatype, hence we use setString()
			preparedStatement.setString(2, name);
			
			//department variable stores String datatype, hence we use setString()
			preparedStatement.setString(3, department);
			
			//salary variable stores double datatype, hence we use setDouble()
			preparedStatement.setDouble(4, salary);
			
			//execute method will save the details in the database
			preparedStatement.execute();
			
			//count ++ will increment the count variable by 1 after each loop
			count++;
		}
		System.out.println("Employee saved successfully using prepared statement");
	}

}
