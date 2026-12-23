package crm.vtiger.genericUtility;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.openqa.selenium.remote.service.DriverCommandExecutor;

import oracle.jdbc.driver.OracleDriver;

public class DataBaseUtility {
	Connection con = null;

	public void getConnection(String url, String un, String pw) throws SQLException {
		try {
			Driver driver = new OracleDriver();
			DriverManager.registerDriver(driver);
			con = DriverManager.getConnection("url", "un", "pw");
		} catch (Exception e) {
			System.out.println("connection failed");
		}
	}

	public void getConnection() throws SQLException {

		try {
		
			java.sql.Driver driver = new oracle.jdbc.OracleDriver();
			DriverManager.registerDriver(driver);
			String url="jdbc:oracle:thin:@localhost:1521:Oracle Database 10g/HR";
					String un="scott";
							String pw="tiger";
									
			con = DriverManager.getConnection(url,un,pw );
			System.out.println("connected");
		} catch (Exception e) 
		{
			System.out.println("connection failed");
		}
	}

	public ResultSet executeSelectQuery(String query)

	{
		ResultSet res = null;
		try {
			Statement stat = con.createStatement();
			res = stat.executeQuery(query);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;

	}

	public int executenonSelectQuery(String query)

	{
		int res = 0;
		try {
			
			Statement stat = con.createStatement();
			res = stat.executeUpdate(query);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;

	}

	public void dbConnectionClose() {
		try {
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
