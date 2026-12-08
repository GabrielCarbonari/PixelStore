package store;

public class Console extends ProdutoAbstrato {
	private String geracao;

	public Console(String nome, String categoria, double preco, int codigoProduto, int quantidade, String geracao) {
		super(nome, categoria, preco, codigoProduto, quantidade);
		this.geracao = geracao;
	}

	@Override
	public String getTipoProduto() {
		return "Console";
	}

	@Override
	public String getAtributo() {
		return geracao;
	}
}
