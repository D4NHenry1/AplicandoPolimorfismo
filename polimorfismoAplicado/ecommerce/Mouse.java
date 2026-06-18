package polimorfismoAplicado.ecommerce;

public class Mouse extends Acessorio {

    private String tipoSensor;
    private boolean semFio;

    public Mouse(String loja, double preco, String marca,
            String material, String compatibilidade,
            double peso, String portabilidade,
            String tipoSensor, boolean semFio) {

        super(loja, preco, marca, material,
                compatibilidade, peso, portabilidade);

        this.tipoSensor = tipoSensor;
        this.semFio = semFio;
    }

    @Override
    public String getDescricao() {

        return "Mouse " + marca +
                " | Sensor: " + tipoSensor +
                " | Sem fio: " + semFio;
    }
}