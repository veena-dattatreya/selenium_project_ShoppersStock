package vTigerTest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.testng.annotations.Test;

import crm.vtiger.genericUtility.DataBaseUtility;

public class DataBaseConnectionTest {
	DataBaseUtility db = new DataBaseUtility();

	@Test
	public void databasedata() throws SQLException, ClassNotFoundException {
		String query = "select * from emp";
		/*Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("hi");
		Connection c = DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/orcl", "scott","tiger");
		PreparedStatement p = c.prepareStatement(query);
		ResultSet rs  = p.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getString(1));
		}*/
		db.getConnection();
		db.dbConnectionClose();
	}

}
