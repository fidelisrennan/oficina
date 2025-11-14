package trabalhooficina;

import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class TrabalhoOficina {

    static int[] codPeca = new int[100];
    static String[] nomePeca = new String[100];
    static double[] precoPeca = new double[100];
    static int totalPecas = 0;

    static String[] codServico = new String[100];
    static String[] descServico = new String[100];
    static double[] valorServico = new double[100];
    static String[] pecaUsada = new String[100];
    static int totalServicos = 0;

    public static void cadastrarPeca() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o código da peça (número): ");
        codPeca[totalPecas] = sc.nextInt();

        System.out.print("Nome da peça: ");
        nomePeca[totalPecas] = sc.nextLine();

        System.out.print("Preço da peça: ");
        precoPeca[totalPecas] = sc.nextDouble();
        sc.nextLine();

        totalPecas++;
        System.out.println("Peça cadastrada");
    }

    public static void cadastrarServico() {
        Scanner sc = new Scanner(System.in);

        if (totalPecas == 0) {
            System.out.println("Cadastre uma peça antes de cadastrar um serviço");
            return;
        }

        System.out.print("Código do serviço: ");
        codServico[totalServicos] = sc.nextLine();

        System.out.print("Descrição do serviço: ");
        descServico[totalServicos] = sc.nextLine();

        System.out.print("Valor do serviço: ");
        valorServico[totalServicos] = sc.nextDouble();
        sc.nextLine();

        System.out.println("\nEscolha a peça utilizada:");
        for (int i = 0; i < totalPecas; i++) {
            System.out.println((i + 1) + " - " + nomePeca[i] + " (Código: " + codPeca[i] + ")");
        }

        System.out.print("Informe o número da peça usada: ");
        int escolha = sc.nextInt();

        if (escolha < 1 || escolha > totalPecas) {
            System.out.println("Opção inválida! Serviço não cadastrado.");
            return;

        }

        pecaUsada[totalServicos] = nomePeca[escolha - 1];
        totalServicos++;

        System.out.println("Serviço cadastrado com sucesso");
    }

    public static void gerarTXT() {

        try (FileWriter writer = new FileWriter("relatorio_oficina.txt")) {

            writer.write(" PEÇAS \n");
            for (int i = 0; i < totalPecas; i++) {
                writer.write("Código: " + codPeca[i] + "\n");
                writer.write("Nome: " + nomePeca[i] + "\n");
                writer.write("Preço: " + precoPeca[i] + "\n");
                writer.write("---------------------------\n");
            }

            writer.write("\n SERVIÇOS \n");
            for (int i = 0; i < totalServicos; i++) {
                writer.write("Código: " + codServico[i] + "\n");
                writer.write("Descrição: " + descServico[i] + "\n");
                writer.write("Valor: " + valorServico[i] + "\n");
                writer.write("Peça usada: " + pecaUsada[i] + "\n");
                writer.write("---------------------------\n");
            }

            System.out.println("Arquivo TXT gerado com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao gerar arquivo: " + e.getMessage());
        }
    }
}
