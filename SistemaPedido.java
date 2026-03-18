import java.util.ArrayList;
import java.util.List;

public class SistemaPedido {
    private List<Pedido> listaPedido = new ArrayList<>();
    private List<Produto> listaProduto = new ArrayList<>();

    public void cadastrarProduto(Produto produto) {
        listaProduto.add(produto);
    }

    public Pedido criarPedido(Cliente cliente) {

        int id = listaPedido.size() + 1;
        Pedido novoPedido = new Pedido(id, cliente);
        listaPedido.add(novoPedido);

        return novoPedido;
    }

    public Produto buscarProdutoPorNome(String nome) {
        Produto encontrarProduto = null;
        for (Produto p : listaProduto) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                encontrarProduto = p;
                break;
            }
        }
        if (encontrarProduto == null) {
            System.out.println("Produto não encontrado");
        }

        return encontrarProduto;
    }

    public Pedido buscarPorIdPedido(int id) {
        Pedido encotrarPedido = null;
        for (Pedido p : listaPedido) {
            if (p.getId() == id) {
                encotrarPedido = p;
            }
        }
        if (encotrarPedido == null) {
            System.out.println("Pedido não foi encontrado!");
        }

        return encotrarPedido;
    }

    public void listaProdutos() {
        System.out.println("Lista de produtos:");
        for (Produto p : listaProduto) {
            System.out.println(p);
        }
    }

    public void listaPedido() {
        System.out.println("Lista de pedidos:");
        for (Pedido p : listaPedido) {
            System.out.println(p);
        }
    }
}
