package polimorfismoAplicado.funcionarios;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Gerente("Ed", "222", 5000, 1111));
        funcionarios.add(new Desenvolvedor("Eddy", "111", 4000, "Java"));
        funcionarios.add(new Estagiario("Edd", "000", 1500, 0.0));

        for (Funcionario f : funcionarios) {
            f.exibirDados();
            System.out.println("----------------");
        }
    }
}