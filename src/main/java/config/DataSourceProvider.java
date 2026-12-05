package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DataSourceProvider {


    private static final String URL = "jdbc:postgresql://localhost:5432/product_db";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "********";


    public Connection getConnection() throws SQLException {


        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }



}
