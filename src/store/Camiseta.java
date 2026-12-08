package store;

public class Camiseta extends ProdutoAbstrato {
	private String tamanho;

	public Camiseta(String nome, String categoria, double preco, int codigoProduto, int quantidade, String tamanho) {
		super(nome, categoria, preco, codigoProduto, quantidade);
		this.tamanho = tamanho;
	}

	@Override
	public String getTipoProduto() {
		return "Camiseta";
	}

	@Override
	public String getAtributo() {
		return tamanho;
	}
}
