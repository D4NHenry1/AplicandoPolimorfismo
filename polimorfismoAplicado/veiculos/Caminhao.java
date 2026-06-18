package polimorfismoAplicado.veiculos;

public class Caminhao extends Veiculo {
    private double capacidadeCarga;

    public Caminhao(String marca, String modelo, int ano, double capacidadeCarga) { super(marca, modelo, ano); this.capacidadeCarga = capacidadeCarga; }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Capacidade de carga: " + capacidadeCarga + " toneladas");
    }
}