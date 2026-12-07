package store;

public class Acessorio extends ProdutoAbstrato implements Vendivel {
	private String tipo;

	public Acessorio(String nome, String categoria, double preco, int codigoProduto, int quantidade, String tipo) {
		super(nome, categoria, preco, codigoProduto, quantidade);
		this.tipo = tipo;
	}

	@Override
	public double calcularImposto() {
		return getPreco() * 0.10;
	}

	@Override
	public String getDetalhes() {
		return "Tipo: " + this.tipo;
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

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
}
