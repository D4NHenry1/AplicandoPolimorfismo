package polimorfismoAplicado.veiculos;

class Veiculo {
    protected String marca;
    protected String modelo;
    protected int ano;
    protected int velocidadeAtual;

    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.velocidadeAtual = 0;
    }

    public void acelerar(int velocidade) {
        velocidadeAtual += velocidade;
    }

    public void frear(int velocidade) {
        velocidadeAtual -= velocidade;

        if (velocidadeAtual < 0) {
            velocidadeAtual = 0;
        }
    }

    public String tipoDeVeiculo() {
        return "Veículo";
    }

    public void exibirDados() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Velocidade Atual: " + velocidadeAtual + " km/h");
    }
}