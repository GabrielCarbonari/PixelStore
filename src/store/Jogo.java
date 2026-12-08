package store;

public class Jogo extends ProdutoAbstrato {
	private String plataforma;

	public Jogo(String nome, String categoria, double preco, int codigoProduto, int quantidade, String plataforma) {
		super(nome, categoria, preco, codigoProduto, quantidade);
		this.plataforma = plataforma;
	}

	@Override
	public String getTipoProduto() {
		return "Jogo";
	}

	@Override
	public String getAtributo() {
		return plataforma;
	}
}
