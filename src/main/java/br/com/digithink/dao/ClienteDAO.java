package br.com.digithink.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.com.digithink.factory.ConnectionFactory;
import br.com.digithink.modelo.Cliente;

public class ClienteDAO {
    
    /*Retorna a lista de clientes do banco de dados */
    public List<Cliente> listarClientes() throws SQLException{

        List<Cliente> listaClientes = new ArrayList<>();

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("SELECT ID, NOME, IDADE, TELEFONE FROM CLIENTES");
        pstm.execute();

        ResultSet rst = pstm.getResultSet();
        while (rst.next()) {
            Integer id = rst.getInt("ID");
            String nome = rst.getString("NOME");
            Integer idade = rst.getInt("IDADE");
            String telefone = rst.getString("TELEFONE");

            Cliente cliente = new Cliente();
            cliente.setId(id);
            cliente.setNome(nome);
            cliente.setIdade(idade);
            cliente.setTelefone(telefone);
            listaClientes.add(cliente);
        }
        rst.close();
		pstm.close();
		connection.close();

        return listaClientes;

    }
 
    /*Salva um cliente */
    public void salvarCliente(Cliente cliente) throws SQLException{

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("INSERT INTO CLIENTES (nome, idade, telefone) VALUES (?,?,?)",Statement.RETURN_GENERATED_KEYS);
        pstm.setString(1,cliente.getNome());
        pstm.setInt(2,cliente.getIdade());
        pstm.setString(3,cliente.getTelefone());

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

    public Cliente buscarPorId(int codigoCliente) throws SQLException {

        Cliente cliente = new Cliente();
        
        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("SELECT ID, NOME, IDADE, TELEFONE FROM CLIENTES WHERE ID = ?");
        pstm.setInt(1, codigoCliente);
        pstm.execute();

        ResultSet rst = pstm.getResultSet();
        while (rst.next()) {  
            cliente.setId(rst.getInt("ID"));
            cliente.setNome(rst.getString("NOME"));
            cliente.setIdade(rst.getInt("IDADE"));
            cliente.setTelefone(rst.getString("TELEFONE"));
        }
        rst.close();
		pstm.close();
		connection.close();

        return cliente;
    }

    public void deletarCliente(Integer idCliente ) throws SQLException{

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("DELETE FROM clientes WHERE id = ?");
        pstm.setInt(1, idCliente);
        pstm.execute();

        pstm.close();
        connection.close();
    }

    public void atualizarCliente(Cliente cliente) throws SQLException{

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();

        PreparedStatement pstm = connection.prepareStatement("UPDATE clientes SET nome = ?, idade = ?, telefone = ? WHERE id = ?");
        pstm.setString(1, cliente.getNome());
        pstm.setInt(2, cliente.getIdade());
        pstm.setString(3, cliente.getTelefone());
        pstm.setInt(4, cliente.getId());
        pstm.execute();
        pstm.close();
        connection.close();
    }

}
