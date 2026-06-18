package polimorfismoAplicado.contasBancarias;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<ContaBancaria> contas = new ArrayList<>();

        contas.add(
                new ContaCorrente(
                        "João",
                        "12345-6",
                        1000,
                        25));

        contas.add(
                new ContaPoupanca(
                        "Maria",
                        "98765-4",
                        2000,
                        1.5));

        contas.add(
                new ContaSalario(
                        "Carlos",
                        "45678-9",
                        500,
                        "Empresa FGH"));

        for (ContaBancaria conta : contas) {

            conta.depositar(500);

            System.out.println("\n--- " + conta.tipoDeConta() + " ---");

            if (conta instanceof ContaPoupanca) {
                ((ContaPoupanca) conta).aplicarRendimento();
            }

            if (conta instanceof ContaCorrente) {
                ((ContaCorrente) conta).descontarTaxa();
            }

            if (conta instanceof ContaSalario) {
                ((ContaSalario) conta).receberSalario(3000);
            }

            conta.exibirDados();
        }
    }
}