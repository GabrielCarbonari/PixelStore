package store;

public class ActionFigure extends ProdutoAbstrato implements Vendivel {
	private String franquia;

	public ActionFigure(String nome, String categoria, double preco, int codigoProduto, int quantidade, String franquia) {
		super(nome, categoria, preco, codigoProduto, quantidade);
		this.franquia = franquia;
	}

	@Override
	public double calcularImposto() {
		return getPreco() * 0.12;
	}

	@Override
	public String getDetalhes() {
		return "Franquia: " + this.franquia;
	}

	@Override
	public boolean verificarDisponibilidade() {
		return getQuantidade() > 0;
	}

	@Override
	public void aplicarDesconto(double percentual) {
		if (percentual >= 0 && percentual <= 100) {
			double novoPreco = getPreco() * (1 - percentual / 100);
			setPreco(novoPreco);
		}
	}

	public String getFranquia() {
		return franquia;
	}

	public void setFranquia(String franquia) {
		this.franquia = franquia;
	}
}
