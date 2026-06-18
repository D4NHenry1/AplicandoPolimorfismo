package polimorfismoAplicado.contasBancarias;

class ContaCorrente extends ContaBancaria {
    private double taxaManutencao;

    public ContaCorrente(String titular, String numeroConta,
                         double saldo, double taxaManutencao) {

        super(titular, numeroConta, saldo);
        this.taxaManutencao = taxaManutencao;
    }

    @Override
    public String tipoDeConta() {
        return "Conta Corrente";
    }

    public void descontarTaxa() {
        saldo -= taxaManutencao;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Taxa de manutenção: R$ " + taxaManutencao);
    }
}