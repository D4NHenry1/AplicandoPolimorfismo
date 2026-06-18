package polimorfismoAplicado.ecommerce;

public class Eletronico extends Produto {

    protected int consumoEnergia;
    protected String voltagem;
    protected String garantia;
    protected String conectividade;

    public Eletronico(String loja, double preco, String marca,
            int consumoEnergia, String voltagem,
            String garantia, String conectividade) {

        super(loja, preco, marca);

        this.consumoEnergia = consumoEnergia;
        this.voltagem = voltagem;
        this.garantia = garantia;
        this.conectividade = conectividade;
    }

    @Override
    public String getDescricao() {
        return "Eletrônico da marca " + marca;
    }
}