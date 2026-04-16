package br.com.digithink.rentCarMain;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import br.com.digithink.factory.ConnectionFactory;

public class DadosAluguel {
    public static void main(String[] args) throws SQLException {
        
        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("INSERT INTO ALUGUEIS (id_cliente, id_veiculo, quantidade_dias, valor_total) VALUES (?,?,?,?)", Statement.RETURN_GENERATED_KEYS);
        pstm.setInt(1, 1);
        pstm.setInt(2, 1);
        pstm.setInt(3, 2);
        pstm.setDouble(4, 3500.00);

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
