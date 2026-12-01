import java.util.Scanner;

public class CadastroCarros {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Carro[] carros = new Carro[50];

        int quantidadeCarros;
        double somaPrecos = 0;

        System.out.println("=== SISTEMA DE CADASTRO DE CARROS ===");

        do {
            System.out.println("Quantos carros deseja cadastrar (1 a 50)? ");
            quantidadeCarros = scanner.nextInt();

            if (quantidadeCarros < 1 || quantidadeCarros > 50) {
                System.out.println("Quantidade invalida. Digite um numero entre 1 e 50.");
            }
        } while (quantidadeCarros < 1 || quantidadeCarros > 50);

        scanner.nextLine();

        for (int i = 0; i < quantidadeCarros; i++) {

            System.out.println("\n--- Carro " + (i + 1) + " ---");

            System.out.println("Nome do Carro: ");
            String nome = scanner.nextLine();

            System.out.println("PReco do Carro: R$ ");
            double preco = scanner.nextDouble();

            scanner.nextLine();

            carros[i] = new Carro(nome, preco);
        }

        System.out.println("\n=== RESUMO DO CADASTRO ===");

        System.out.println("Carros cadastrado: ");

        for (int i = 0; i < quantidadeCarros; i++) {

            System.out.println((i + 1) + ". " + carros[i].getNome());

            somaPrecos += carros[i].getPreco();
        }

        System.out.println("\nTotal de carros cadastrados: " + quantidadeCarros);

        System.out.printf("Soma dos precos: R$ %.2f%n", somaPrecos);

        scanner.close();
    }
}
