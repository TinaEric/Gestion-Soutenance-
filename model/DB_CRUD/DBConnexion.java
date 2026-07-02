
package model.DB_CRUD;

import java.sql.*;

public class DBConnexion {
    
    private static final String URL = "jdbc:mysql://localhost:3306/gestionsoutenance";
    private static final String username = "root";
    private static final String password = "";
    
    public static Connection getConnection(){
        try{
            Connection conn = DriverManager.getConnection(URL,username,password);
            if(conn != null && !conn.isClosed()){
                return conn;
            }else{
                throw new SQLException("Connection invalide ou formé!!!");
            }
        }catch(SQLException e){
            System.err.println("Erreur de base de donnée: \n" + e.getMessage());
            return null;
        }
    }
    
    
    public static boolean testConnection(){
        try(Connection conn = getConnection()){
            return conn != null && !conn.isClosed();
        }catch(Exception ex){
            return false;
        }
    }
}
