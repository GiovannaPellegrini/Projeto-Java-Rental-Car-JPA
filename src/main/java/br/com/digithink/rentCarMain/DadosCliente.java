package br.com.digithink.rentCarMain;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import br.com.digithink.factory.ConnectionFactory;

public class DadosCliente {
    public static void main(String[] args) throws SQLException {
        
        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("INSERT INTO CLIENTES (nome, idade, telefone) VALUES (?,?,?)", Statement.RETURN_GENERATED_KEYS);
        pstm.setString(1,"Giovanna");
        pstm.setInt(2,16);
        pstm.setString(3,"97381-6735");

        pstm.execute();

        ResultSet rst = pstm.getGeneratedKeys();
        while (rst.next()) {
            Integer id = rst.getInt(1);
            System.out.println("O id criado foi: " + id);
        }
        rst.close();
        pstm.close();
        connection.close();
    }
    
}
