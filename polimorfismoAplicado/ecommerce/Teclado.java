package polimorfismoAplicado.ecommerce;

public class Teclado extends Acessorio {

    private String layout;
    private boolean mecanico;
    private boolean rgb;

    public Teclado(String loja, double preco, String marca,
            String material, String compatibilidade,
            double peso, String portabilidade,
            String layout, boolean mecanico,
            boolean rgb) {

        super(loja, preco, marca, material,
                compatibilidade, peso, portabilidade);

        this.layout = layout;
        this.mecanico = mecanico;
        this.rgb = rgb;
    }

    @Override
    public String getDescricao() {

        return "Teclado " + marca +
                " | " + layout +
                " | Mecânico: " + mecanico +
                " | RGB: " + rgb;
    }
}