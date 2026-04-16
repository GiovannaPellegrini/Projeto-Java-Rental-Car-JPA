package br.com.digithink.service;

import java.io.IOException;
import java.util.Scanner;

public class Utilitarios {
    /***
     * Método que recebe um processo de limpar a tela
     * @throws InterruptedException
     * @throws IOException
     */
    public static void limpartTela() throws InterruptedException, IOException{
        new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
    }

    /***
     * Método que imprime o cabeçalho do menu principal
     */
    public static void imprimirCabecalho(){
        System.out.println("######### Menu Principal ###########");
        System.out.println("1 - Cadastrar novo cliente");
        System.out.println("2 - Listar clientes");
        System.out.println("3 - Atualizar clientes");
        System.out.println("4 - Deletar clientes");
        System.out.println("5 - Cadastrar novo veículo");
        System.out.println("6 - Listar veículos");
        System.out.println("7 - Atualizar veículos");
        System.out.println("8 - Deletar veículos");
        System.out.println("9 - Alugar carro");
        System.out.println("10 - Listar aluguéis");
        System.out.println("11 - Atualizar aluguéis");
        System.out.println("12 - Deletar aluguéis");
        System.out.print("Selecione uma opção:");
    }
    /***
     * Método que imprime "Pressione Enter para continuar"
     * e gera o nextLine para limpar o bufer 
     * @param scanner
     */
    
    public static void pressionarEnter(Scanner scanner){
        System.out.println("Pressione Enter para continuar...");
        scanner.nextLine();
    }


    public static int verificaNumeroInput(Scanner scanner, String mensagemInput) {
        /***
         * Método que verifica se o número digitado está correto
         * (e se não estiver imprime uma mensagem de valor digitado inválido) 
         */
        int numero = 0;
        boolean valorValido = false;

        //Enquanto o valor digitado for inválido, repete o processo de captura 
        while (!valorValido) {
            try {
                System.out.print(mensagemInput);
                numero = scanner.nextInt();
                scanner.nextLine();
                return numero;
            } catch (Exception erro) {
                System.out.println("Valor digitado inválido: ");
                scanner.nextLine();    
            }
        }
        return numero;
    }

    public static double verificaDoubleInput(Scanner scanner, String mensagemInput) {
         /***
         * Método que verifica se o número de identação "Double" está digitado corretamente
         * (e se não estiver imprime uma mensagem de valor digitado inválido) 
         */
        double numero = 0;
        boolean valorValido = false;
        while (!valorValido) {
            try {
                System.out.print(mensagemInput);
                numero = scanner.nextInt();
                scanner.nextLine();
                return numero;
            } catch (Exception erro) {
                System.out.println("Valor digitado inválido: ");
                scanner.nextLine();    
            }
        }
        return numero;
    }
    


}
