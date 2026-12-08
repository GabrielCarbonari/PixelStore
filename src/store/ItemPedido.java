package store;

public class ItemPedido {
	private ProdutoAbstrato produto;
	private int quantidade;

	public ItemPedido(ProdutoAbstrato produto, int quantidade) {
		this.produto = produto;
		this.quantidade = quantidade;
	}

	public ProdutoAbstrato getProduto() {
		return produto;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public double calcularSubtotal() {
		return produto.getPreco() * quantidade;
	}

	public void mostrarItem() {
		System.out.println("Produto: " + produto.getNome());
		System.out.println("Quantidade: " + quantidade);
		System.out.println("Subtotal: R$ " + calcularSubtotal());
	}
}
