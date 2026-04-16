package br.com.digithink.rentCarMain;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.digithink.factory.ConnectionFactory;
import br.com.digithink.modelo.Cliente;

public class ListaClientes {
        public static void main(String[] args) throws SQLException{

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


        System.out.println("Lista de clientes cadastrados:");
    
        System.out.println("ID \t \t |Nome \t \t |Idade \t |Telefone");
        System.out.println("---------------------------------------------");                
        for (Cliente cliente : listaClientes) {
            System.out.println(cliente.getId()+"\t \t|" + cliente.getNome() +"\t \t |" + cliente.getIdade() + "\t \t |" + cliente.getTelefone() );  
        };
        System.out.println("---------------------------------------------");
    }
    
}
