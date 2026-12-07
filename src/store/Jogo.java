package store;

public class Jogo extends ProdutoAbstrato implements Vendivel {
	private String plataforma;

	public Jogo(String nome, String categoria, double preco, int codigoProduto, int quantidade, String plataforma) {
		super(nome, categoria, preco, codigoProduto, quantidade);
		this.plataforma = plataforma;
	}

	@Override
	public double calcularImposto() {
		return getPreco() * 0.15;
	}

	@Override
	public String getDetalhes() {
		return "Console: " + this.plataforma;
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

	public String getPlataforma() {
		return plataforma;
	}

	public void setPlataforma(String plataforma) {
		this.plataforma = plataforma;
	}
}
