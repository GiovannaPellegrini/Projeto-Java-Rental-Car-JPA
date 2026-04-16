package br.com.digithink.rentCarMain;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import br.com.digithink.factory.ConnectionFactory;

public class DadosVeiculo {
    public static void main(String[] args) throws SQLException {
        
        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("INSERT INTO VEICULOS (marca, nome, ano_fabricacao, valor_diaria) VALUES (?,?,?,?)", Statement.RETURN_GENERATED_KEYS);
        pstm.setString(1,"Hyundai");
        pstm.setString(2,"Santa fe");
        pstm.setInt(3,2002);
        pstm.setDouble(4,100.00);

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
