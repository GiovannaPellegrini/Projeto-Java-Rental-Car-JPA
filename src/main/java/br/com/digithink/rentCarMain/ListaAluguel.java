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

public class ListaAluguel {

    public static void main(String[] args) throws SQLException {

        
        List<Aluguel> listaAluguels = new ArrayList<>();

        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.abreconexao();
        
        PreparedStatement pstm = connection.prepareStatement("""
            SELECT clientes.id as cliente_id, clientes.nome as cliente_nome, clientes.idade as cliente_idade, 
                    clientes.telefone as cliente_telefone, veiculos.id as veiculo_id, veiculos.marca as veiculo_marca,
                    veiculos.nome as veiculo_nome, veiculos.ano_fabricacao as veiculo_ano_fabricacao, veiculos.valor_diaria
                    as veiculo_valor_diaria, alugueis.id as aluguel_id, alugueis.id_cliente as aluguel_id_cliente,
                    alugueis.quantidade_dias as aluguel_quantidade_dias, alugueis.valor_total as aluguel_valor_total 
                    FROM alugueis

                    INNER JOIN clientes
                    ON alugueis.id_cliente = clientes.id

                    INNER JOIN veiculos
                    ON alugueis.id_veiculo = veiculos.id
                """);
            
        pstm.execute();
            
        ResultSet rst = pstm.getResultSet();
        while (rst.next()) {

            Cliente cliente = new Cliente();
            cliente.setId(rst.getInt("cliente_id"));
            cliente.setNome(rst.getString("cliente_nome"));
            cliente.setIdade(rst.getInt("cliente_idade"));
            cliente.setTelefone(rst.getString("cliente_telefone"));

            Veiculo veiculo = new Veiculo();
            veiculo.setId(rst.getInt("veiculo_id"));
            veiculo.setMarca(rst.getString("veiculo_marca"));
            veiculo.setNome(rst.getString("veiculo_nome"));
            veiculo.setAnoFabricacao(rst.getInt("veiculo_ano_fabricacao"));
            veiculo.setValorDiaria(rst.getDouble("veiculo_valor_diaria"));

            Aluguel aluguel = new Aluguel();
            aluguel.setId(rst.getInt("aluguel_id"));
            aluguel.setCliente(cliente);
            aluguel.setVeiculo(veiculo);
            aluguel.setQuantidadeDias(rst.getInt("aluguel_quantidade_dias"));
            aluguel.setValorTotal(rst.getDouble("aluguel_valor_total"));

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
