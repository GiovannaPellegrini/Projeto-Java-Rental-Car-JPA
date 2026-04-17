package br.com.digithink;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;

import javax.persistence.EntityManager;

import br.com.digithink.modelo.Aluguel;
import br.com.digithink.modelo.Cliente;
import br.com.digithink.modelo.Veiculo;
import br.com.digithink.service.AluguelService;
import br.com.digithink.service.ClienteService;
import br.com.digithink.service.Utilitarios;
import br.com.digithink.service.VeiculoService;
import br.com.digithink.util.JPAUtil;

public class RentCar
{
    public static void main( String[] args) throws InterruptedException, IOException, SQLException{

        EntityManager em = JPAUtil.getEntityManager();

        Scanner scanner = new Scanner(System.in);   

        while (true) {

            Utilitarios.limpartTela();
            Utilitarios.imprimirCabecalho();
           
            // Captura opção do usuario
            int opcao = scanner.nextInt();
            Utilitarios.pressionarEnter(scanner);

            Utilitarios.limpartTela();

            switch (opcao) {
                case 1: //Cadastrar clientes
                    System.out.println("Cadastro de novo cliente");
                    ClienteService.gerarClienteInput(scanner);
                    System.out.println("Cliente cadastrado com sucesso");
                    Utilitarios.pressionarEnter(scanner);
                break;
                
                case 2: // Lista de clientes
                    ClienteService.imprimirClientes();
                    Utilitarios.pressionarEnter(scanner);
                break;

                case 3: // Atualizar clientes
                    System.out.println("Atualização de Clientes");
                    Integer idClienteAlteraInteger = ClienteService.gerarCodigoCliente(scanner);
                    Cliente cliente = ClienteService.buscarClientePorID(idClienteAlteraInteger);
                    Utilitarios.pressionarEnter(scanner);

                    ClienteService.atualizarCliente(cliente, scanner);

                break;

                case 4: // Deletar clientes
                    
                    Integer idClienteExcluir = ClienteService.gerarCodigoCliente(scanner);
                    
                    //Deletar todos alugueis do cliente
                    AluguelService.deletarPorCodigoCliente(idClienteExcluir);
                    ClienteService.deletarCliente(idClienteExcluir);
                    Utilitarios.pressionarEnter(scanner);

                break;

                case 5: // Cadastrar veículo
                    System.err.println("Cadastro de novo veiculo");
                    VeiculoService.gerarVeiculoInput(scanner);
                    Utilitarios.pressionarEnter(scanner);
                    System.out.println();
                    
                break;
                

                case 6: // Listar veículo
                    VeiculoService.imprimirVeiculos();
                    Utilitarios.pressionarEnter(scanner);
                    Utilitarios.limpartTela();
                break;

                case 7: // Atualizar veículo
                    System.out.println("Atualização de Veículos ");
                    Integer idVeiculoAlteraInteger = VeiculoService.gerarCodigoVeiculo(scanner);
                    Veiculo veiculo = VeiculoService.buscarVeiculoPorID(idVeiculoAlteraInteger);
                    Utilitarios.pressionarEnter(scanner);

                    VeiculoService.atualizarVeiculo(veiculo, scanner);
                break;

                case 8: // Deletar veículo
                    int idVeiculo = VeiculoService.gerarCodigoVeiculo(scanner);
                    AluguelService.deletarPorCodigoVeiculo(idVeiculo);
                    VeiculoService.deletarVeiculo(idVeiculo);
                    Utilitarios.pressionarEnter(scanner);

                break;

                case 9: // Alugar carro
                    System.out.println("Alugar Carro");
                    int codigoCliente = ClienteService.gerarCodigoCliente(scanner);
                    Utilitarios.pressionarEnter(scanner);
                    Utilitarios.limpartTela();

                    Cliente clienteSelecionado = ClienteService.buscarClientePorID(codigoCliente);
                    Utilitarios.pressionarEnter(scanner);
                    Utilitarios.limpartTela();

                    System.out.println("Código \t Nome");
                    int codigoVeiculo = VeiculoService.gerarCodigoVeiculo(scanner);
                    Utilitarios.pressionarEnter(scanner);
                    Utilitarios.limpartTela();

                    Veiculo veiculoSelecionado = VeiculoService.buscarVeiculoPorID(codigoVeiculo);
                    Utilitarios.limpartTela();

                    int quantidadeDias = Utilitarios.verificaNumeroInput(scanner, "Informe a quantidade de dias: ");
                    Utilitarios.limpartTela();

                    AluguelService.salvarAluguel(clienteSelecionado, veiculoSelecionado, quantidadeDias);
                    Utilitarios.pressionarEnter(scanner);
                break;

                case 10: // Listar aluguéis
                    AluguelService.listarAlugueis();
                    Utilitarios.pressionarEnter(scanner);
                    break;

                case 11: // Atualizar alugueis
                    AluguelService.listarAlugueis();
                    int idAluguelAtualizar  = Utilitarios.verificaNumeroInput(scanner, "Digite o código do Aluguel: ");
                    Aluguel aluguelAtualizar = AluguelService.buscarAluguelPorID(idAluguelAtualizar);
                    Utilitarios.pressionarEnter(scanner);

                    Integer idClienteAluguel = ClienteService.gerarCodigoCliente(scanner);
                    Cliente clienteAluguel = ClienteService.buscarClientePorID(idClienteAluguel);
                    Utilitarios.pressionarEnter(scanner);

                    Integer idVeiculoAluguel = VeiculoService.gerarCodigoVeiculo(scanner);
                    Veiculo veiculoAluguel = VeiculoService.buscarVeiculoPorID(idVeiculoAluguel);
                    Utilitarios.pressionarEnter(scanner);

                    int quantidadeDiasAluguel = Utilitarios.verificaNumeroInput(scanner, "Informe a quantidade de dias: ");
                    Utilitarios.pressionarEnter(scanner);

                    aluguelAtualizar.setCliente(clienteAluguel);
                    aluguelAtualizar.setVeiculo(veiculoAluguel);
                    aluguelAtualizar.setQuantidadeDias(quantidadeDiasAluguel);
                    aluguelAtualizar.setValorTotal(quantidadeDiasAluguel*veiculoAluguel.getValorDiaria());

                    AluguelService.atualizarAluguel(aluguelAtualizar);
                break;

                case 12:
                    //Deletar alugueis
                    AluguelService.listarAlugueis();
                    int idAluguel  = Utilitarios.verificaNumeroInput(scanner, "Digite o código do Aluguel: ");
                    AluguelService.deletarAluguel(idAluguel);
                    Utilitarios.pressionarEnter(scanner);
                break;

                default:
                break;
            }

        }
    }
}
