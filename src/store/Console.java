package store;

public class Console extends ProdutoAbstrato implements Vendivel {
	private String geracao;

	public Console(String nome, String categoria, double preco, int codigoProduto, int quantidade, String geracao) {
		super(nome, categoria, preco, codigoProduto, quantidade);
		this.geracao = geracao;
	}

	@Override
	public double calcularImposto() {
		return getPreco() * 0.20;
	}

	@Override
	public String getDetalhes() {
		return "Geração: " + this.geracao;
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

	public String getGeracao() {
		return geracao;
	}

	public void setGeracao(String geracao) {
		this.geracao = geracao;
	}
}
