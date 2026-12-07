package store;

public class Camiseta extends ProdutoAbstrato implements Vendivel {
	private String tamanho;

	public Camiseta(String nome, String categoria, double preco, int codigoProduto, int quantidade, String tamanho) {
		super(nome, categoria, preco, codigoProduto, quantidade);
		this.tamanho = tamanho;
	}

	@Override
	public double calcularImposto() {
		return getPreco() * 0.08;
	}

	@Override
	public String getDetalhes() {
		return "Tamanho: " + this.tamanho;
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

	public String getTamanho() {
		return tamanho;
	}

	public void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}
}
