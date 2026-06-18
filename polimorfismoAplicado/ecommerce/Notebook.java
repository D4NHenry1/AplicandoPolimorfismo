package polimorfismoAplicado.ecommerce;

public class Notebook extends Eletronico {

    private String processador;
    private int memoriaRAM;
    private String armazenamento;

    public Notebook(String loja, double preco, String marca,
            int consumoEnergia, String voltagem,
            String garantia, String conectividade,
            String processador, int memoriaRAM,
            String armazenamento) {

        super(loja, preco, marca, consumoEnergia,
                voltagem, garantia, conectividade);

        this.processador = processador;
        this.memoriaRAM = memoriaRAM;
        this.armazenamento = armazenamento;
    }

    @Override
    public String getDescricao() {

        return "Notebook " + marca +
                " | " + processador +
                " | " + memoriaRAM + "GB RAM" +
                " | " + armazenamento;
    }
}