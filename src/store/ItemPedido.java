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

	public void setProduto(ProdutoAbstrato produto) {
		this.produto = produto;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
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
