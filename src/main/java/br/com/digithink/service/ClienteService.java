package br.com.digithink.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;

import br.com.digithink.dao.ClienteDAO;
import br.com.digithink.modelo.Cliente;
import br.com.digithink.util.JPAUtil;

public class ClienteService {
    /***
     * Método que recebe o nome, idade e telefone do cliente
     * e gera um objeto do tipo Cliente
     * @param scanner
     * @param clientesList
     * @param clienteInput
     */
    public static void gerarClienteInput(Scanner scanner) {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
    
        int idade = Utilitarios.verificaNumeroInput(scanner, "Informe a idade do cliente: ");
        
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        Cliente clienteInput = new Cliente();
        clienteInput.setIdade(idade);
        clienteInput.setNome(nome); 
        clienteInput.setTelefone(telefone);

        EntityManager em = JPAUtil.getEntityManager();
        ClienteDAO clienteDAO = new ClienteDAO(em);

        clienteDAO.salvarCliente(clienteInput);
        
    }
    /***
     * Método que recebe uma lista de clientes cadastrados
     * e imprime um ArrayList de Cliente
     * @param scanner
     * @param clientesList
     */
    public static void imprimirClientes() {
        
        EntityManager em = JPAUtil.getEntityManager();
        ClienteDAO clienteDao = new ClienteDAO(em);

        List<Cliente> listaClientes = clienteDao.listarClientes();

        System.out.println("Lista de clientes cadastrados:");
        System.out.println("ID \t \t Nome \t \t  Idade\t\tTelefone");
        System.out.println("-----------------------------------------------------------------");                
        for (Cliente cliente : listaClientes) {
            System.out.println(cliente.getId()+"\t \t " + cliente.getNome() +" \t  " + cliente.getIdade() + "\t\t" + cliente.getTelefone() );  
        };
        System.out.println("-----------------------------------------------------------------");
        
    }
    /***
     * Método que recebe o código do cliente
     * @param scanner
     * @param clientesList
     * @return codigoCliente
     * @throws SQLException 
     */
    public static int gerarCodigoCliente(Scanner scanner) throws SQLException {
        
        imprimirClientes();

        int codigoCliente = Utilitarios.verificaNumeroInput(scanner, "Informe o código do cliente: ");
        return codigoCliente;
    }
    /***
     * Método que recebe o cliente selecionado
     * e gera um objeto do tipo Cliente
     * @param clientesList 
     * @param codigoCliente
     * @return clienteSelecionado
     */
    public static Cliente buscarClientePorID(int codigoCliente){
        
        EntityManager em = JPAUtil.getEntityManager();
        ClienteDAO clienteDao = new ClienteDAO(em);

        Cliente clienteSelecionado = clienteDao.buscarPorId(codigoCliente);
    
        System.out.println("Cliente selecionado");
        System.out.println("Nome: " + clienteSelecionado.getNome());
        System.out.println("Telefone: " + clienteSelecionado.getTelefone());
        System.out.println("Idade: " + clienteSelecionado.getIdade());
        return clienteSelecionado;
    }

    public static void deletarCliente(int idCliente){

        EntityManager em = JPAUtil.getEntityManager();
        ClienteDAO clienteDao = new ClienteDAO(em);

        clienteDao.deletarCliente(idCliente);

        System.out.println("Cliente removido com sucesso!");
        
    }
    public static void atualizarCliente(Cliente cliente, Scanner scanner){
        
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
    
        int idade = Utilitarios.verificaNumeroInput(scanner, "Informe a idade do cliente: ");
        
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        cliente.setNome(nome);
        cliente.setIdade(idade);
        cliente.setTelefone(telefone);

        EntityManager em = JPAUtil.getEntityManager();
        ClienteDAO clienteDao = new ClienteDAO(em);
    
        clienteDao.atualizarCliente(cliente);


    }
    

  

    
}
