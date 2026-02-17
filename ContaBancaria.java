import java.util.ArrayList;

public class ContaBancaria {

    String titular;
    double saldo;
    ArrayList<String> extrato = new ArrayList<>(); // Guarda histórico de operações

    // Depósito
    void depositar(double valor){
        if(valor <= 0){
            System.out.println("Valor inválido para depósito!");
            return;
        }
        saldo += valor;
        extrato.add("Depósito: +" + String.format("%.2f", valor));
        System.out.printf("Depósito realizado: %.2f | Novo saldo: %.2f%n", valor, saldo);
    }

    // Saque
    void sacar(double valor){
        if(valor <= 0){
            System.out.println("Valor inválido para saque!");
            return;
        }
        if(valor <= saldo){
            saldo -= valor;
            extrato.add("Saque: -" + String.format("%.2f", valor));
            System.out.printf("Saque realizado: %.2f | Saldo restante: %.2f%n", valor, saldo);
        } else {
            System.out.println("Saldo insuficiente para saque.");
        }
    }

    // Mostrar dados
    void mostrarDados(){
        System.out.println("\nTitular: " + titular);
        System.out.printf("Saldo atual: %.2f%n", saldo);
    }

    // Mostrar extrato
    void mostrarExtrato(){
        System.out.println("\nExtrato da conta:");
        if(extrato.isEmpty()){
            System.out.println("Nenhuma operação realizada ainda.");
        } else {
            for(String operacao : extrato){
                System.out.println(operacao);
            }
        }
    }
}