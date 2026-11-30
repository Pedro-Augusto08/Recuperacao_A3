import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Produto[] produtos = new Produto[3];

        int totalUnidades = 0;
        int totalReposicao = 0;

        for (int i = 0; i < produtos.length; i++) {
            System.out.println("Produto " + (i + 1));

            System.out.print("Nome: ");
            String nome = scanner.next();

            System.out.print("Quantidade: ");
            int quantidade = scanner.nextInt();

            while (quantidade < 0) {
                System.out.print("Quantidade invalida. Digite novamente: ");
                quantidade = scanner.nextInt();
            }

            produtos[i] = new Produto(nome, quantidade);
        }

        System.out.println("\n--- RELATORIO DE ESTOQUE ---");

        for (int i = 0; i < produtos.length; i++) {
            Produto produto = produtos[i];
            String situacao;

            if (produto.precisaReposicao()) {
                situacao = "Repor";
                totalReposicao++;
            } else {
                situacao = "Estoque OK";
            }

            totalUnidades += produto.getQuantidade();

            System.out.println(
                produto.getNome() + " | " +
                produto.getQuantidade() + " | " +
                situacao
            );
        }

        System.out.println("\nTotal de unidades: " + totalUnidades);
        System.out.println("Produtos para reposicao: " + totalReposicao);

        scanner.close();
    }
}