import config.DataSourceProvider;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        DataSourceProvider dataSourceProvider = new DataSourceProvider();
        try {
            dataSourceProvider.getConnection();
            System.out.println("Connected to database");
        } catch (SQLException e) {
            System.out.println("Error connecting to database");
            throw new RuntimeException(e);
        }
    }
}
