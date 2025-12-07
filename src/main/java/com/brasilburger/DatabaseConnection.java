package com.brasilburger; 
 
import java.sql.*; 
import com.zaxxer.hikari.HikariConfig; 
import com.zaxxer.hikari.HikariDataSource; 
 
public class DatabaseConnection { 
    private static HikariDataSource dataSource; 
 
    static { 
        HikariConfig config = new HikariConfig(); 
        // MODIFIEZ CES INFORMATIONS SELON VOTRE INSTALLATION 
        config.setJdbcUrl("jdbc:postgresql://localhost:5432/brasil_burger"); 
        config.setUsername("postgres"); 
        config.setPassword("RAMAdiop@1975"); // METTEZ VOTRE MOT DE PASSE ICI
        config.setMaximumPoolSize(10); 
        config.setConnectionTimeout(30000); // 30 secondes 
 
        dataSource = new HikariDataSource(config); 
    } 
 
    public static Connection getConnection() throws SQLException { 
        return dataSource.getConnection(); 
    } 
 
    public static void closeConnection(Connection conn) { 
        if (conn != null) { 
            try { 
                conn.close(); 
            } catch (SQLException e) { 
                e.printStackTrace(); 
            } 
        } 
    } 
} 
