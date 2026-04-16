package br.com.digithink.rentCarMain;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import br.com.digithink.factory.ConnectionFactory;

public class ListaVeiculos {
    public static void main(String[] args) throws SQLException{

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("SELECT ID, MARCA, NOME, ANO FABRICACAO, VALOR DIARIA FROM VEICULOS");
        pstm.execute();

        ResultSet rst = pstm.getResultSet();
        while (rst.next()) {
            Integer id = rst.getInt("ID");
            String marca = rst.getString("MARCA");
            String nome = rst.getString("NOME");
            Integer anoFabricacao = rst.getInt("ANO FABRICACAO");
            Integer valorDiaria = rst.getInt("VALOR DIARIA");
            
            System.out.println("ID " + id);
            System.out.println("MARCA " + marca);
            System.out.println("NOME " + nome);
            System.out.println("ANO FABRICACAO " + anoFabricacao);
            System.out.println("VALOR DIARIA " + valorDiaria);
            System.out.println("\n");
        }
        rst.close();
		pstm.close();
		connection.close();
    }
    
}
