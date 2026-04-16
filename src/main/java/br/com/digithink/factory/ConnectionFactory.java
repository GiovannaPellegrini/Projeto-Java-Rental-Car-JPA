package br.com.digithink.factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    public ConnectionFactory(){
    }

    public Connection abreconexao() throws SQLException {
        return DriverManager.getConnection("jdbc:postgresql://localhost/rental_car", "root", "123456");
    }  
}
