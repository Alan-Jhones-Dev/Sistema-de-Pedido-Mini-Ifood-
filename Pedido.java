import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private int id;
    private Cliente cliente;
    private boolean fechado;
    private List<ItemPedido> itens = new ArrayList<>();

    Pedido(int id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.fechado = false;
    }

    public String toString() {
        return "ID: " + id + "; NOME:" + cliente + ";";
    }

    public void adicionarItem(Produto produto, int quantidade) {
        if (fechado) {
            System.out.println("[Pedidos fechados não podem mais adicionar itens!]");
            return;
        }

        if (quantidade <= 0) {
            System.out.println("Quantidade invalida para reservar");
            return;
        }

        ItemPedido mercadoria = new ItemPedido(produto, quantidade);
        itens.add(mercadoria);
        System.out.println("Item adicionado com sucesso!");
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemPedido c : itens) {
            total += c.calcularSubtotal();
        }
        return total;
    }

    public void fecharPedido() {
        this.fechado = true;
    }

    public boolean isFechado() {
        return fechado;
    }

    public int getId() {
        return id;
    }
}
