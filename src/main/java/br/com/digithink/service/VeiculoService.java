package br.com.digithink.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;

import br.com.digithink.dao.ClienteDAO;
import br.com.digithink.dao.VeiculoDAO;
import br.com.digithink.modelo.Veiculo;
import br.com.digithink.util.JPAUtil;

public class VeiculoService {

    /***
     * Método que recebe a marca, nome, ano de fabricação e valor da diária
     * e gera um objeto do tipo Veiculo
     * @param scanner
     * @param veiculosList
     * @param veiculoInput
     * @throws SQLException 
     */

    public static void gerarVeiculoInput(Scanner scanner) throws SQLException {
        System.out.print("Marca: ");
        String marca = scanner.nextLine();
    
        System.out.print("Nome: ");
        String nomeVeiculo = scanner.nextLine();

        int anoFabricacao = Utilitarios.verificaNumeroInput(scanner, "Ano de Fabricação: ");

        double valorDiaria = Utilitarios.verificaDoubleInput(scanner,"Valor da Diária: ");
        Utilitarios.pressionarEnter(scanner);
    

        Veiculo veiculoInput = new Veiculo();
        veiculoInput.setMarca(marca);
        veiculoInput.setNome(nomeVeiculo);
        veiculoInput.setAnoFabricacao(anoFabricacao);
        veiculoInput.setValorDiaria(valorDiaria);
      
        EntityManager em = JPAUtil.getEntityManager();
        VeiculoDAO veiculoDAO = new VeiculoDAO(em);
        veiculoDAO.salvarVeiculo(veiculoInput);
    
        System.out.println("Veículo cadastrado com sucesso");
    }
    /***
     * Método que recebe uma lista de veiculos cadastrados
     * e imprime um ArrayList de Veiculo
     * @param veiculosList
     */
    public static void imprimirVeiculos() throws SQLException {

        EntityManager em = JPAUtil.getEntityManager();
        VeiculoDAO veiculoDao = new VeiculoDAO(em);

        List<Veiculo> listaVeiculos = veiculoDao.listarVeiculos();
        
        System.out.println("Lista de veiculos cadastrados:");
        System.out.println("ID \t\t Marca \t\t Nome \t\tAno de Fabricação \t Valor da Diária");
        System.out.println("--------------------------------------------------------------------------------------------------------");                
        for (Veiculo veiculo : listaVeiculos) {
            System.out.println(veiculo.getId()+" \t\t "+veiculo.getMarca() +" \t"+veiculo.getNome()+" \t\t"+veiculo.getAnoFabricacao()+" \t\t"+veiculo.getValorDiaria());  
        };
        System.out.println("-------------------------------------------------------------------------------------------------------");
    }
    /***
     * Método que recebe o código do veiculo
     * @param scanner
     * @param veiculosList
     * @return codigoVeiculo
     * @throws SQLException 
     */
    public static int gerarCodigoVeiculo(Scanner scanner) throws SQLException {

        imprimirVeiculos();

        int codigoVeiculo = Utilitarios.verificaNumeroInput(scanner,"Informe o código do veículo: ");
        return codigoVeiculo;
    }
    /***
     * Método que recebe o veículo selecionado
     * e gera um objeto do tipo Veiculo
     * @param veiculosList
     * @param codigoVeiculo
     * @return veiculoSelecionado
     */
    public static Veiculo buscarVeiculoPorID(int codigoVeiculo) throws SQLException {

        EntityManager em = JPAUtil.getEntityManager();
        VeiculoDAO veiculoDao = new VeiculoDAO(em);

        Veiculo veiculoSelecionado = veiculoDao.buscarPorId(codigoVeiculo);
    
        System.out.println("Veículo selecionado:");
        System.out.println("Nome: " + veiculoSelecionado.getNome());
        System.out.println("Marca: " + veiculoSelecionado.getMarca());
        System.out.println("Ano de Fabricação: " + veiculoSelecionado.getAnoFabricacao());
        System.out.println("Valor da Diária: " + veiculoSelecionado.getValorDiaria());
        return veiculoSelecionado;
    }
    
    public static void deletarVeiculo(int idVeiculo) throws SQLException {

        EntityManager em = JPAUtil.getEntityManager();
        VeiculoDAO veiculoDao = new VeiculoDAO(em);

        veiculoDao.deletarVeiculo(idVeiculo);

        System.out.println("Veículo removido com sucesso!");
    }

    public static void atualizarVeiculo(Veiculo veiculo, Scanner scanner) throws SQLException {

        System.out.print("Marca: ");
        String marca = scanner.nextLine();
    
        System.out.print("Nome: ");
        String nomeVeiculo = scanner.nextLine();

        int anoFabricacao = Utilitarios.verificaNumeroInput(scanner, "Ano de Fabricação: ");

        double valorDiaria = Utilitarios.verificaDoubleInput(scanner,"Valor da Diária: ");
        Utilitarios.pressionarEnter(scanner);
    
        veiculo.setMarca(marca);
        veiculo.setNome(nomeVeiculo);
        veiculo.setAnoFabricacao(anoFabricacao);
        veiculo.setValorDiaria(valorDiaria);

        EntityManager em = JPAUtil.getEntityManager();
        VeiculoDAO veiculoDao = new VeiculoDAO(em);

        veiculoDao.atualizarVeiculo(veiculo);
    }
}
