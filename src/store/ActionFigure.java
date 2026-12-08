package store;

public class ActionFigure extends ProdutoAbstrato {
	private String franquia;

	public ActionFigure(String nome, String categoria, double preco, int codigoProduto, int quantidade, String franquia) {
		super(nome, categoria, preco, codigoProduto, quantidade);
		this.franquia = franquia;
	}

	@Override
	public String getTipoProduto() {
		return "ActionFigure";
	}

	@Override
	public String getAtributo() {
		return franquia;
	}
}
