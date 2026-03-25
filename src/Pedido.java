import java.util.ArrayList;

public class Pedido {
    private ArrayList<Produto> produtos;
    private static int totalPedidos = 0;

    public Pedido() {
        produtos = new ArrayList<>();
        totalPedidos++;
    }

    public void adicionarProduto(Produto p) {
        produtos.add(p);
    }

    public double calcularTotal() {
        double total = 0;
        for (Produto p : produtos) {
            total += p.getPreco();
        }
        return total;
    }

    public void mostrarPedido() {
        for (Produto p : produtos) {
            System.out.println(p.getNome() + " - R$" + p.getPreco());
        }
        System.out.println("Total: R$" + calcularTotal());
    }
}
