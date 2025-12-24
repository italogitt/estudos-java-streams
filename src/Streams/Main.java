package Streams;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Pedidos> listaPedidos = new ArrayList<>();

        listaPedidos.add(new Pedidos(1, 2500.0, "Eletrônicos", "PENDENTE"));
        listaPedidos.add(new Pedidos(2, 50.0, "Livros", "PENDENTE"));
        listaPedidos.add(new Pedidos(3, 1200.0, "Eletrônicos", "PENDENTE"));
        listaPedidos.add(new Pedidos(4, 3000.0, "Eletrônicos", "ENTREGUE"));
        listaPedidos.add(new Pedidos(5, 800.0, "Eletrônicos", "PENDENTE"));
        listaPedidos.add(new Pedidos(6, 150.0, "Roupas", "PENDENTE"));

        double valor = listaPedidos.stream()
                .filter(p -> p.getStatus().equals("PENDENTE"))
                .filter(p -> p.getCategoria().equals("Eletrônicos"))
                .mapToDouble(Pedidos::getValor)
                .limit(2)
                .sum();

        System.out.println("O resultado é: " + valor);
    }
}
