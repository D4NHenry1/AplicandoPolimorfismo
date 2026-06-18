package polimorfismoAplicado.ecommerce;

public class Acessorio extends Produto {

    protected String material;
    protected String compatibilidade;
    protected double peso;
    protected String portabilidade;

    public Acessorio(String loja, double preco, String marca,
            String material, String compatibilidade,
            double peso, String portabilidade) {

        super(loja, preco, marca);

        this.material = material;
        this.compatibilidade = compatibilidade;
        this.peso = peso;
        this.portabilidade = portabilidade;
    }

    @Override
    public String getDescricao() {
        return "Acessório da marca " + marca;
    }
}