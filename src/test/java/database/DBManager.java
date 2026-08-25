package database;

import core.ConfigReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBManager {
    private static final ThreadLocal<Connection> connection = new ThreadLocal<>();
    private DBManager() {

    }

    public static void initConnection() throws SQLException, ClassNotFoundException {
            String url = ConfigReader.getProperty("db.url");
            String username = ConfigReader.getProperty("db.username");
            String password = ConfigReader.getProperty("db.password");
            String driver = ConfigReader.getProperty("db.driver");
            Class.forName(driver);
            Connection connectionInstance = DriverManager.getConnection(url, username, password);
            connection.set(connectionInstance);
        System.out.println("DB Connection Hash: " + connectionInstance.hashCode());
        System.out.println("Thread ID: " + Thread.currentThread().getId());
    }
    public static Connection getConnection(){
        Connection connectionInstance = connection.get();
        if(connectionInstance == null){
            throw new RuntimeException("Database not Initialized, call initConnection first");
        }
        return connectionInstance;
    }
    public static void closeConnection(){
        Connection connectionInstance = connection.get();
        try{
            if(connectionInstance != null && !connectionInstance.isClosed()){
                connectionInstance.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to close DB connection. Connection is either closed or not initialized at all.",e);
        }finally {
            connection.remove();
        }
    }
}
