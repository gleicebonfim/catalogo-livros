package br.com.catalogo;

import br.com.catalogo.service.LivroService;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        LivroService service = new LivroService();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== CATÁLOGO DE LIVROS ===");
            System.out.println("1. Buscar livros por palavra-chave (API)");
            System.out.println("2. Listar todos os livros");
            System.out.println("3. Buscar por autor");
            System.out.println("4. Buscar por título");
            System.out.println("5. Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite a palavra-chave: ");
                    String chave = scanner.nextLine();
                    service.buscarDaAPI(chave);
                }
                case 2 -> service.listarTodos();
                case 3 -> {
                    System.out.print("Autor: ");
                    service.buscarPorAutor(scanner.nextLine());
                }
                case 4 -> {
                    System.out.print("Título: ");
                    service.buscarPorTitulo(scanner.nextLine());
                }
                case 5 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 5);
    }
}
