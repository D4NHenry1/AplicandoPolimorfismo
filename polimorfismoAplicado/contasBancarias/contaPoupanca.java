package polimorfismoAplicado.contasBancarias;

class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, String numeroConta, double saldo, double taxaRendimento) {
        super(titular, numeroConta, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public void aplicarRendimento() {
        saldo += saldo * (taxaRendimento / 100);
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Taxa de rendimento: " + taxaRendimento + "%");
    }

    @Override
    public String tipoDeConta() {
        return "Conta Poupança";
    }
}