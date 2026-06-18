package polimorfismoAplicado.ecommerce;

public class Monitor extends Eletronico {

    private int tamanhoTela;
    private String resolucao;
    private int taxaAtualizacao;

    public Monitor(String loja, double preco, String marca,
            int consumoEnergia, String voltagem,
            String garantia, String conectividade,
            int tamanhoTela, String resolucao,
            int taxaAtualizacao) {

        super(loja, preco, marca, consumoEnergia,
                voltagem, garantia, conectividade);

        this.tamanhoTela = tamanhoTela;
        this.resolucao = resolucao;
        this.taxaAtualizacao = taxaAtualizacao;
    }

    @Override
    public String getDescricao() {

        return "Monitor " + marca +
                " | " + tamanhoTela + "\"" +
                " | " + resolucao +
                " | " + taxaAtualizacao + "Hz";
    }
}