package connectivity;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
public class BankingSystem{
	static Scanner sc=new Scanner(System.in);
	public static void registeruser(Connection con) throws SQLException{
		String query="insert into user(name,email,pin) values(?,?,?)";
		System.out.println("Enter the name: ");
		String name=sc.next();
		System.out.println("Enter the email: ");
		String email=sc.next();
		System.out.println("Enter the pin: ");
		int pin=sc.nextInt();
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, name);
		ps.setString(2, email);
		ps.setInt(3, pin);
		int rows=ps.executeUpdate();
		if(rows>0){
			System.out.println("Registerd succesfully");
		}
	}
	public static void createaccount(Connection con) throws SQLException{
		String query="insert into accounts(name,email,pin) values(?,?,?)";
		System.out.println("Enter the name: ");
		String name=sc.next();
		System.out.println("Enter the email: ");
		String email=sc.next();
		System.out.println("Enter the pin: ");
		int pin=sc.nextInt();
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, name);
		ps.setString(2, email);
		ps.setInt(3, pin);
		int rows=ps.executeUpdate();
		if(rows>0){
			System.out.println("account created");
			String query1="select accountnumber from accounts where email=?";
			PreparedStatement ps1=con.prepareStatement(query1);
			ps1.setString(1, email);
			ResultSet rs=ps1.executeQuery();
			rs.next();
			System.out.println("Account number: "+rs.getInt(1));
	}
	}
	public static void loginaccount(Connection con) throws SQLException{
		System.out.println("Enter the mail id: ");
		String email=sc.next();
		System.out.println("Enter the pin: ");
		int pin=sc.nextInt();
		String query1="select*from user where email=? and pin=?";
		PreparedStatement ps1=con.prepareStatement(query1);
		ps1.setString(1, email);
		ps1.setInt(2, pin);
		ResultSet rs=ps1.executeQuery();
		if(rs.next()) {
			System.out.println("logged in succesfully");
		}
		else {
			System.out.println("password or username is wrong");
		}
	}
	public static void loginuser(Connection con) throws SQLException{
		System.out.println("Enter the mail id: ");
		String email=sc.next();
		System.out.println("Enter the pin: ");
		int pin=sc.nextInt();
		String query="select*from user where email=? and pin=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, email);
		ps.setInt(2, pin);
		ResultSet rs=ps.executeQuery();
		if(rs.next()) {
			System.out.println("logged in succesfully");
			int choice;
			do {
			System.out.println("Enter choice: 1.create account 2.login to account 3.logout");
		    choice=sc.nextInt();
		    switch(choice){
		    case 1:{
		    	createaccount(con);
		    	break;
		    }
		    case 2:{
		    	loginaccount(con);
		    	break;
		    }
		    case 3:{
		    	System.out.println("Thank You");
		    }
		    }
			}while(choice!=3);
		}
		else {
			System.out.println("password or username is wrong");
		}
	}
	public static void main(String[]args){
		int choice;
		String url="jdbc:mysql://localhost:3306/bankingsystem";
		String username="root";
		String password="tiger";
		Connection con;
		try {
		  con=DriverManager.getConnection(url,username,password);
		do {
			System.out.println("Enter the choice:  1.Register 2.Login 3.Exit");
			choice=sc.nextInt();
				switch(choice){
				case 1:{
					registeruser(con);
					break;
				}
				case 2:{
					loginuser(con);
					break;
				}
				case 3:{
				System.out.println("Thank You");
				}
				}
				}while(choice!=3);
		} catch (Exception e){
        System.out.println(e);
        }
		}
	}