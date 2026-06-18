package polimorfismoAplicado.funcionarios;

public class Desenvolvedor extends Funcionario {
    private String linguagem;

    public Desenvolvedor(String nome, String cpf, double salarioBase, String linguagem) {
        super(nome, cpf, salarioBase);
        this.linguagem = linguagem;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Linguagem principal: " + linguagem);
    }
    @Override 
    public double calcularSalario() {
        return salarioBase + 4500;
    }
}
