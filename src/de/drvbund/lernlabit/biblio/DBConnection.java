package de.drvbund.lernlabit.biblio;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static DBConnection verbindung;
    private Connection connection;

    private String url = "jdbc:mysql://192.168.12.149:3306/fa2542juw_javaprojekt_bib";
    private String user = "fa2542juw";
    private String password = "Spiegel2025!";

    private DBConnection() {
        try {
            connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static DBConnection getDC() {
        if (verbindung == null) {
            verbindung = new DBConnection();
        }
        return verbindung;
    }

    public Connection getConnection() {
        try {
        	if(connection == null || connection.isClosed()) {				//von KI unterstützt
        	 connection = DriverManager.getConnection(url, user, password);       	 
        	}
        } catch(SQLException e) {
        	e.printStackTrace();
        }
        return connection;
    }
}