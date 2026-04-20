import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual carro deseja ver?");
        System.out.println("1 - Corolla (Carro A)");
        System.out.println("2 - Mustang (Carro B)");

        int opcao = scanner.nextInt();

        CarroFactory factory;

        if (opcao == 1) {
            factory = new CorollaFactory();
        } else if (opcao == 2) {
            factory = new MustangFactory();
        } else {
            System.out.println("Opção inválida. Use 1 ou 2.");
            return;
        }

        Carro carro = factory.criarCarro();

        System.out.println("\n=== DADOS DO CARRO ===");
        System.out.println("Nome: " + carro.getNome());
        System.out.println("Cavalos: " + carro.getCavalos());
        System.out.println("Gasolina: " + carro.getGasolina() + "L");
        System.out.println("Valor: R$ " + carro.getValor());
    }
}