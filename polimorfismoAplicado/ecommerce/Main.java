package polimorfismoAplicado.ecommerce;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Produto> carrinho = new ArrayList<>();

        carrinho.add(new Monitor(
                "Tech Store", 1200, "LG",
                30, "Bivolt", "12 meses",
                "HDMI", 24, "Full HD", 144));

        carrinho.add(new Notebook(
                "Tech Store", 4500, "Dell",
                65, "Bivolt", "24 meses",
                "Wi-Fi", "Intel i7", 16, "512GB SSD"));

        carrinho.add(new Teclado(
                "Tech Store", 250, "Redragon",
                "Plástico", "PC",
                800, "Compacto",
                "ABNT2", true, true));

        carrinho.add(new Mouse(
                "Tech Store", 150, "Logitech",
                "Plástico", "PC",
                120, "Compacto",
                "Óptico", true));

        double total = 0;

        for (Produto p : carrinho) {
            System.out.println(p.getDescricao());
            total += p.getPreco();
        }

        System.out.println("\nTotal da compra: R$ " + total);
    }
}