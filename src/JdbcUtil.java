import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class JdbcUtil {
    private static final SQLServerDataSource dataSource = new SQLServerDataSource();

    private static SQLServerDataSource createDataSource() {
        SQLServerDataSource ds = new SQLServerDataSource();
        ds.setServerName("localhost");
        ds.setDatabaseName("JavaAdv");
        ds.setUser("sa");
        ds.setPassword("SQL");
        ds.setEncrypt(false);
        return ds;
    }

    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }



}
