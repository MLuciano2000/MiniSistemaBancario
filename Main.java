import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ContaBancaria conta1 = new ContaBancaria();

        // Dados iniciais
        System.out.println("Digite seu nome completo: ");
        conta1.titular = scan.nextLine();
        System.out.println("Digite seu saldo inicial: ");
        conta1.saldo = scan.nextDouble();

        int opcao;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Mostrar saldo");
            System.out.println("4 - Mostrar extrato");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scan.nextInt();

            switch(opcao){
                case 1:
                    System.out.print("Digite o valor a depositar: ");
                    double valor = scan.nextDouble();
                    conta1.depositar(valor);
                    break;
                case 2:
                    System.out.print("Digite o valor a sacar: ");
                    double valorSaque = scan.nextDouble();
                    conta1.sacar(valorSaque);
                    break;
                case 3:
                    conta1.mostrarDados();
                    break;
                case 4:
                    conta1.mostrarExtrato();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }

        } while(opcao != 0);
    }
}