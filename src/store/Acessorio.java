package store;

public class Acessorio extends ProdutoAbstrato {
	private String tipo;

	public Acessorio(String nome, String categoria, double preco, int codigoProduto, int quantidade, String tipo) {
		super(nome, categoria, preco, codigoProduto, quantidade);
		this.tipo = tipo;
	}

	@Override
	public String getTipoProduto() {
		return "Acessorio";
	}

	@Override
	public String getAtributo() {
		return tipo;
	}
}
