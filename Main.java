
public static void main(String[] args) {

    Scanner teclado = new Scanner(System.in);

    SistemaPedido BurgerKing = new SistemaPedido();


    int opcao = -1;
    int idProduto = 0;
    int idCliente = 0;

    while (opcao != 6) {
        try {
            System.out.println("MENU:");
            System.out.println("");
            System.out.println("1 - CADASTRAR PRODUTO:");
            System.out.println("2 - CRIAR PEDIDO:");
            System.out.println("3 - ADICIONAR ITENS AO PEDIDO:");
            System.out.println("4 - FECHAR PEDIDO:");
            System.out.println("5 - MOSTRAR TOTAL DO PEDIDO:");
            System.out.println("6 - FECHAR PROGRAMA:");
            opcao = teclado.nextInt();
            teclado.nextLine();

            switch (opcao) {

                case 1:
                    idProduto +=1;
                    System.out.println("Qual o nome do produto?");
                    String nomeProduto = teclado.nextLine();
                    System.out.println("Qual o valor do produto?");
                    int valorProduto = teclado.nextInt();
                    Produto p1 = new Produto(idProduto, nomeProduto, valorProduto);
                    BurgerKing.cadastrarProduto(p1);
                    System.out.println("Produto cadastrado com sucesso!");
                    continue;

                case 2:
                    System.out.println("Nome em que o pedido sera solicitado:");
                    String nomeCliente = teclado.nextLine();
                    idCliente +=1;
                    Cliente c1 = new Cliente(idCliente, nomeCliente);
                    BurgerKing.criarPedido(c1);
                    System.out.println("Pedido criado com sucesso!");
                    continue;

                case 3:
                    BurgerKing.listaPedido();
                    System.out.println("Qual ID do pedido que deseja adicionar itens?:");
                    int idPedido = teclado.nextInt();
                    teclado.nextLine();
                    BurgerKing.listaProdutos();
                    System.out.println("Qual o produto deseja adicionar no seu pedido?");
                    String nomeItem = teclado.nextLine();
                    System.out.println("Quantos itens deseja que seja adicionado?");
                    int quantidade = teclado.nextInt();
                    if (BurgerKing.buscarPorIdPedido(idPedido) == null || BurgerKing.buscarProdutoPorNome(nomeItem) == null){
                        System.out.println("[Error]");
                    }else{
                        BurgerKing.buscarPorIdPedido(idPedido).adicionarItem(BurgerKing.buscarProdutoPorNome(nomeItem), quantidade);
                    }
                    continue;

                case 4:
                    BurgerKing.listaPedido();
                    System.out.println("Qual ID do pedido deseja fechar?");
                    int idPedidoFechado = teclado.nextInt();
                    if (BurgerKing.buscarPorIdPedido(idPedidoFechado) == null){
                        System.out.println("[ERROR]");
                    }else{
                        BurgerKing.buscarPorIdPedido(idPedidoFechado).fecharPedido();
                        System.out.println("Pedido fechado com sucesso!");
                    }
                    continue;
                case 5:
                    System.out.println("Informe o ID do pedido para saber o total!");
                    int idTotalPedido = teclado.nextInt();
                    System.out.println("Total desse pedido!");
                    if (BurgerKing.buscarPorIdPedido(idTotalPedido) == null){
                        System.out.println("[ERROR]");
                    }else{
                        BurgerKing.buscarPorIdPedido(idTotalPedido).calcularTotal();

                    }

                    continue;
                case 6:
                    System.out.println("Programa encerrado");
                    break;
            }

        } catch (InputMismatchException e) {
            System.out.println("Erro: Apenas números são permitidos neste campo!");
            teclado.nextLine();
        }
    }
}