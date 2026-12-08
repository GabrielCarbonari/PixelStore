package store;

public class ItemReposicao {
	private ProdutoAbstrato produto;
	private int quantidade;

	public ItemReposicao(ProdutoAbstrato produto, int quantidade) {
		this.produto = produto;
		this.quantidade = quantidade;
	}

	public void mostrarItem() {
		System.out.println("Produto: " + produto.getNome());
		System.out.println("Quantidade: " + quantidade);
	}
}
