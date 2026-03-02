import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
	public static void main(String[] args) {
		String url = "jdbc:h2:file:./data/jdbcdedemo";
		String user = "sa";
		String password = "";

		try (Connection conn = DriverManager.getConnection(url, user, password))
		{
			DatabaseMetaData metaData = conn.getMetaData();
			System.out.println("Connected to: " + metaData.getDatabaseProductName() + " version"
					+ metaData.getDatabaseProductVersion());
			System.out.println("Connection demo completed");

		} catch (SQLException e) {
			System.err.println("Connection failed" + e.getMessage());
		}

	}
}
