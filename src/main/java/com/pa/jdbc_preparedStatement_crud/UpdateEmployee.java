package com.pa.jdbc_preparedStatement_crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateEmployee {
	public static void main(String[] args) throws Exception {
		
		// create scanner class object to save data dynamically
		Scanner sc= new Scanner(System.in);
		
		String diverClass="com.mysql.cj.jdbc.Driver";
		String url="jdbc:mysql://localhost:3306/jdbc_ps_crud";
		String username="root";
		String password="root";
		String sql_update_query="update employee set emp_department=?,emp_salary=? where emp_id=?";
		//Load the driver
		Class.forName(diverClass);
		//Establish the connection
		Connection connection= DriverManager.getConnection(url,username,password);
		//create prepared statement using connection
		PreparedStatement preparedStatement= connection.prepareStatement(sql_update_query); 
		
		System.out.println("enter the id to be updated");
		int id=sc.nextInt();
		System.out.println("enter the employee department to be updated");
		String department=sc.next();
		System.out.println("enter the employee salary to be updated");
		double salary=sc.nextDouble();
		
		// here we will set the column index parameters as mentioned in sql query
		// in the above sql query we mentioned department at first place, in second place we have mention salary followed by salary.
		// so we have set the index parameters accordingly for(department we set as 1, for salary we set 2 & for id we set 3)
		
		//department variable stores String datatype, hence we use setString()
		preparedStatement.setString(1, department);;
		
		//salary variable stores double datatype, hence we use setDouble()
		preparedStatement.setDouble(2, salary);
		
		//id variable stores int datatype, hence we use setInt()
		preparedStatement.setInt(3, id);;
		
		//execute update method will update the details in the database and return int value
		// we will use int count variable to store the returned value
		int count=preparedStatement.executeUpdate();
		
		//if the conditon is true it will execute the if block 
		//if the conditon is false it will execute the else block 
		if (count>0) {
			System.out.println("Employee updated successfully using prepared statement");
		} else {
			System.out.println("Employee not updated due to some error");
		}	
	}

}
