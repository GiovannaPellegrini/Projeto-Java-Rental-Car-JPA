package br.com.digithink.rentCarMain;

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
import br.com.digithink.service.ClienteService;
import br.com.digithink.service.VeiculoService;

public class ListaAluguel2 {

    public static void main(String[] args) throws SQLException {

        List<Aluguel> listaAluguels = new ArrayList<>();

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();
        
        PreparedStatement pstm = connection.prepareStatement("SELECT id, id_cliente, id_veiculo, quantidade_dias, valor_total FROM alugueis");
        pstm.execute();
            
        ResultSet rst = pstm.getResultSet();
        while (rst.next()) {

            Cliente cliente = ClienteService.buscarClientePorID(rst.getInt("id_cliente"));
            Veiculo veiculo = VeiculoService.buscarVeiculoPorID(rst.getInt("id_veiculo"));

            Aluguel aluguel = new Aluguel();
            aluguel.setId(rst.getInt("id"));
            aluguel.setCliente(cliente);
            aluguel.setVeiculo(veiculo);
            aluguel.setQuantidadeDias(rst.getInt("quantidade_dias"));
            aluguel.setValorTotal(rst.getDouble("valor_total"));

            listaAluguels.add(aluguel);
        }
            

        System.out.println("Lista de aluguéis cadastrados:");
    
        System.out.println("|Cliente \t|Veículo \t|Quantidade de Dias \t|Valor Total");
        System.out.println("-------------------------------------------------------------------------");                
        for (Aluguel aluguel1 : listaAluguels) {
        System.out.println("|"+aluguel1.getCliente().getNome() +"\t|"+aluguel1.getVeiculo().getNome()+"\t|"+aluguel1.getQuantidadeDias()+"\t\t\t|"+aluguel1.getValorTotal());  
        };
        System.out.println("-------------------------------------------------------------------------");


    }
    
}
