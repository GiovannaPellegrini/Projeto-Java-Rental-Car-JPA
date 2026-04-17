package br.com.digithink.service;

import java.sql.SQLException;

import javax.persistence.EntityManager;

import br.com.digithink.dao.AluguelDAO;
import br.com.digithink.modelo.Aluguel;
import br.com.digithink.modelo.Cliente;
import br.com.digithink.modelo.Veiculo;
import br.com.digithink.util.JPAUtil;

public class AluguelService {
    /**
    Método que recebe um cliente, veiculo e quantidade de dias
    e gera um objeto do tipo Aluguel
    @return Um aluguel
     * @throws SQLException 
     */
    public static Aluguel salvarAluguel(Cliente clienteSelecionado, Veiculo veiculoSelecionado, int quantidadeDias) throws SQLException {

        // Gera objeto tipo aluguel
        Aluguel aluguel = new Aluguel();
        aluguel.setCliente(clienteSelecionado);
        aluguel.setVeiculo(veiculoSelecionado);
        aluguel.setQuantidadeDias(quantidadeDias);
        aluguel.setValorTotal(quantidadeDias*veiculoSelecionado.getValorDiaria());

        EntityManager em = JPAUtil.getEntityManager();
        AluguelDAO aluguelDAO = new AluguelDAO(em);
        aluguelDAO.salvarAlguel(aluguel);

        System.out.println("Dados do Aluguel:");
        System.out.println("Cliente: " + aluguel.getCliente().getNome());
        System.out.println("Veículo: " + aluguel.getVeiculo().getNome());
        System.out.println("Quantidade de Dias: " + aluguel.getQuantidadeDias());
        System.out.println("Valor Total: " + aluguel.getValorTotal());
        return aluguel;
    }
    /*** 
    Método que recebe uma lista de aluguéis cadastrados
    e imprime um ArrayList de aluguel
    */
    public static void listarAlugueis() {

        EntityManager em = JPAUtil.getEntityManager();
        AluguelDAO aluguelDAO = new AluguelDAO(em);
        
        System.out.println("Lista de aluguéis cadastrados:");
    
        System.out.println("ID \t Cliente \t\t Veículo\tQuantidade de Dias \tValor Total");
        System.out.println("-----------------------------------------------------------------------------------");                
        for (Aluguel aluguel1 : aluguelDAO.listarAlugueis()) {
            System.out.println(aluguel1.getId() + " \t "+aluguel1.getCliente().getNome() +" \t\t  "+aluguel1.getVeiculo().getNome()+" \t\t  "+aluguel1.getQuantidadeDias()+" \t\t "+aluguel1.getValorTotal());  
        };
        System.out.println("-----------------------------------------------------------------------------------");
    }
    
    public static void deletarPorCodigoCliente(int idCliente){

        EntityManager em = JPAUtil.getEntityManager();

        AluguelDAO aluguelDAO = new AluguelDAO(em);
        aluguelDAO.deletarPorCodigoCliente(idCliente);
    }

    public static void deletarPorCodigoVeiculo(int idVeiculo){

        EntityManager em = JPAUtil.getEntityManager();

        AluguelDAO aluguelDAO = new AluguelDAO(em);
        aluguelDAO.deletarPorCodigoCliente(idVeiculo);
    }

    public static void deletarAluguel(int idAluguel){

        EntityManager em = JPAUtil.getEntityManager();
        AluguelDAO aluguelDAO = new AluguelDAO(em); 

        aluguelDAO.deletarAluguel(idAluguel);
        System.out.println("Aluguel removido com sucesso!");
    }

    public static Aluguel buscarAluguelPorID(int idAluguel) throws SQLException {

        EntityManager em = JPAUtil.getEntityManager();
        AluguelDAO aluguelDAO = new AluguelDAO(em);

        Aluguel aluguelSelecionado = aluguelDAO.buscarPorId(idAluguel);

        Cliente cliente = ClienteService.buscarClientePorID(aluguelSelecionado.getCliente().getId());

        Veiculo veiculo = VeiculoService.buscarVeiculoPorID(aluguelSelecionado.getVeiculo().getId());
    
        System.out.println("Dados do Aluguel:");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Veículo: " + veiculo.getNome());
        System.out.println("Quantidade de Dias: " + aluguelSelecionado.getQuantidadeDias());
        System.out.println("Valor Total: " + aluguelSelecionado.getValorTotal());
        return aluguelSelecionado;
    
    }

    public static void atualizarAluguel(Aluguel aluguel){

        EntityManager em = JPAUtil.getEntityManager();
        AluguelDAO aluguelDAO = new AluguelDAO(em);

        aluguelDAO.atualizarAlguel(aluguel);

        System.out.println("Dados do Aluguel:");
        System.out.println("Cliente: " + aluguel.getCliente().getNome());
        System.out.println("Veículo: " + aluguel.getVeiculo().getNome());
        System.out.println("Quantidade de Dias: " + aluguel.getQuantidadeDias());
        System.out.println("Valor Total: " + aluguel.getValorTotal());

        System.out.println("Veículo atualizado com sucesso!");


       
    }

}
