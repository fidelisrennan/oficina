package trabalhooficina;

import java.util.Scanner;

public class main {

    public static void Main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n Menu Oficina ");
            System.out.println("1 - Cadastrar Peça");
            System.out.println("2 - Cadastrar Serviço");
            System.out.println("3 - Imprimir Serviços (e gerar TXT)");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> TrabalhoOficina.cadastrarPeca();

                case 2 -> TrabalhoOficina.cadastrarServico();

                case 3 -> TrabalhoOficina.gerarTXT();

                case 4 -> System.out.println("Saindo...");

                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 4);

    }
}
