package br.com.digithink.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.digithink.factory.ConnectionFactory;
import br.com.digithink.modelo.Aluguel;
import br.com.digithink.modelo.Cliente;
import br.com.digithink.modelo.Veiculo;

public class AluguelDAO {
    public void salvarAlguel(Aluguel aluguel) throws SQLException {
        
        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("INSERT INTO ALUGUEIS (id_cliente, id_veiculo, quantidade_dias, valor_total) VALUES (?,?,?,?)");
        pstm.setInt(1,aluguel.getCliente().getId());
        pstm.setInt(2,aluguel.getVeiculo().getId());
        pstm.setInt(3,aluguel.getQuantidadeDias());
        pstm.setDouble(4,aluguel.getValorTotal());
        pstm.execute();

        pstm.close();
        connection.close();
    }

    public List<Aluguel> listarAlugueis() throws SQLException{

        List<Aluguel> listaAluguels = new ArrayList<>();

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("SELECT id, id_cliente, id_veiculo, quantidade_dias, valor_total FROM alugueis");
        pstm.execute();

        ResultSet rst = pstm.getResultSet();
        while (rst.next()) {

            ClienteDAO clienteDAO = new ClienteDAO();

            Cliente cliente = clienteDAO.buscarPorId(rst.getInt("id_cliente"));
            Veiculo veiculo =  VeiculoDAO.buscarPorId(rst.getInt("id_veiculo"));

            Aluguel aluguel = new Aluguel();
            aluguel.setId(rst.getInt("id"));
            aluguel.setCliente(cliente);
            aluguel.setVeiculo(veiculo);
            aluguel.setQuantidadeDias(rst.getInt("quantidade_dias"));
            aluguel.setValorTotal(rst.getDouble("valor_total"));

            listaAluguels.add(aluguel);
        }   
        return listaAluguels;
    }

    public void deletarPorCodigoCliente(int idCliente) throws SQLException{

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        
        PreparedStatement pstm = connection.prepareStatement("DELETE FROM alugueis WHERE id_cliente = ?");
        pstm.setInt(1, idCliente);
        pstm.execute();

        pstm.close();
        connection.close();
    }

        public void deletarPorCodigoVeiculo(int idVeiculo) throws SQLException{

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        
        PreparedStatement pstm = connection.prepareStatement("DELETE FROM alugueis WHERE id_veiculo = ?");
        pstm.setInt(1, idVeiculo);
        pstm.execute();

        pstm.close();
        connection.close();
    }

        public void deletarAluguel(int idAluguel) throws SQLException{

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        
        PreparedStatement pstm = connection.prepareStatement("DELETE FROM alugueis WHERE id = ?");
        pstm.setInt(1, idAluguel);
        pstm.execute();

        pstm.close();
        connection.close();
    }
    
        public Aluguel buscarPorId(int idAluguel) throws SQLException {

        Aluguel aluguel = new Aluguel();
        
        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("SELECT ID, ID_CLIENTE, ID_VEICULO, QUANTIDADE_DIAS, VALOR_TOTAL FROM ALUGUEIS WHERE ID = ?");
        pstm.setInt(1, idAluguel);
        pstm.execute();

        ResultSet rst = pstm.getResultSet();
        while (rst.next()) {  
            aluguel.setId(rst.getInt("ID"));
            aluguel.setCliente(new Cliente(rst.getInt("ID_CLIENTE")));
            aluguel.setVeiculo(new Veiculo(rst.getInt("ID_VEICULO")));
            aluguel.setQuantidadeDias(rst.getInt("QUANTIDADE_DIAS"));
            aluguel.setValorTotal(rst.getDouble("VALOR_TOTAL"));
        }
        rst.close();
		pstm.close();
		connection.close();

        return aluguel;
    }

    public void atualizarAlguel(Aluguel aluguel) throws SQLException {
        
        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("UPDATE alugueis SET id_cliente = ?, id_veiculo = ?, quantidade_dias = ? , valor_total = ? WHERE id = ?");
        pstm.setInt(1,aluguel.getCliente().getId());
        pstm.setInt(2,aluguel.getVeiculo().getId());
        pstm.setInt(3,aluguel.getQuantidadeDias());
        pstm.setDouble(4,aluguel.getValorTotal());
        pstm.setInt(5,aluguel.getId());

        pstm.execute();

        pstm.close();
        connection.close();
    }
}
