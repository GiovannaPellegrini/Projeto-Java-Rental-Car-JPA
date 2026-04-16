package br.com.digithink.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.com.digithink.factory.ConnectionFactory;
import br.com.digithink.modelo.Veiculo;

public class VeiculoDAO {
    public List<Veiculo> listarVeiculos() throws SQLException{

        List<Veiculo> listaVeiculos = new ArrayList<>();

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("SELECT ID, MARCA, NOME, ANO_FABRICACAO, VALOR_DIARIA FROM VEICULOS");
        pstm.execute();

        ResultSet rst = pstm.getResultSet();
        while (rst.next()) {
            Integer id = rst.getInt("ID");
            String marca = rst.getString("MARCA");
            String nome = rst.getString("NOME");
            Integer anoFabricacao = rst.getInt("ANO_FABRICACAO");
            Double valorDiaria = rst.getDouble("VALOR_DIARIA");

            Veiculo veiculo = new Veiculo();
            veiculo.setId(id);
            veiculo.setMarca(marca);
            veiculo.setNome(nome);
            veiculo.setAnoFabricacao(anoFabricacao);
            veiculo.setValorDiaria(valorDiaria);
            listaVeiculos.add(veiculo);
    
        }
        rst.close();
		pstm.close();
		connection.close();

        return listaVeiculos;
    }

      public void salvarVeiculo(Veiculo veiculo) throws SQLException{

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("INSERT INTO VEICULOS (marca, nome, ano_fabricacao, valor_diaria) VALUES (?,?,?,?)", Statement.RETURN_GENERATED_KEYS);
        pstm.setString(1,veiculo.getMarca());
        pstm.setString(2,veiculo.getNome());
        pstm.setInt(3,veiculo.getAnoFabricacao());
        pstm.setDouble(4,veiculo.getValorDiaria());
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

      public static Veiculo buscarPorId(int codigoVeiculo) throws SQLException{

        Veiculo veiculo = new Veiculo();

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("SELECT ID, MARCA, NOME, ANO_FABRICACAO, VALOR_DIARIA FROM VEICULOS WHERE ID = ?");
        pstm.setInt(1, codigoVeiculo);
        pstm.execute();

        ResultSet rst = pstm.getResultSet();
        while (rst.next()) {  
            veiculo.setId(rst.getInt("ID"));
            veiculo.setMarca(rst.getString("MARCA"));
            veiculo.setNome(rst.getString("NOME"));
            veiculo.setAnoFabricacao(rst.getInt("ANO_FABRICACAO"));
            veiculo.setValorDiaria(rst.getDouble("VALOR_DIARIA"));
        }
        rst.close();
		pstm.close();
		connection.close();

        return veiculo;
      }

      public void deletarVeiculo(int idVeiculo) throws SQLException{

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

                
        PreparedStatement pstm = connection.prepareStatement("DELETE FROM veiculos WHERE id = ?");
        pstm.setInt(1, idVeiculo);
        pstm.execute();

        pstm.close();
        connection.close();

      }

        public void atualizarVeiculo(Veiculo veiculo) throws SQLException{

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("UPDATE veiculos SET marca = ?, nome = ?, ano_fabricacao = ?, valor_diaria = ? WHERE id = ?");
        pstm.setString(1, veiculo.getMarca());
        pstm.setString(2, veiculo.getNome());
        pstm.setInt(3, veiculo.getAnoFabricacao());
        pstm.setDouble(4, veiculo.getValorDiaria());
        pstm.setInt(5, veiculo.getId());
        pstm.execute();
        pstm.close();
        connection.close();
    }

}
