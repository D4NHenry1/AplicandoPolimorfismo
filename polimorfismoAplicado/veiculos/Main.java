package polimorfismoAplicado.veiculos;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Veiculo> veiculos = new ArrayList<>();

        Carro carro = new Carro("Toyota", "Corolla", 2022, 4);
        Moto moto = new Moto("Honda", "CG 160", 2021, true);
        Caminhao caminhao = new Caminhao("Volvo", "FH", 2020, 25.5);

        carro.acelerar(60);
        carro.frear(20);

        moto.acelerar(80);

        caminhao.acelerar(50);
        caminhao.frear(10);

        veiculos.add(carro);
        veiculos.add(moto);
        veiculos.add(caminhao);

        for (Veiculo v : veiculos) {

            System.out.println("Tipo: " + v.tipoDeVeiculo());

            v.exibirDados();

            System.out.println("---------------------");
        }
    }
}