package store;
import java.text.Normalizer;

public abstract class ProdutoAbstrato {
	private String nome;
	private String categoria;
	private double preco;
	private int codigoProduto;
	private int quantidade;
	private boolean temVenda;
	private String[] categorias = {"Acessório", "Jogo", "ActionFigure", "Console", "Camiseta"};

	public ProdutoAbstrato(String nome, String categoria, double preco, int codigoProduto, int quantidade) {
		setNome(nome);
		setCategoria(categoria);
		setPreco(preco);
		setCodigoProduto(codigoProduto);
		setQuantidade(quantidade);
		this.temVenda = false;
	}

	public abstract double calcularImposto();

	public abstract String getDetalhes();

	public static String normalizarString(String texto) {
		if (texto == null) {
			return "";
		}
		return Normalizer.normalize(texto, Normalizer.Form.NFD)
			.replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
			.toLowerCase();
	}

	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getCategoria() { 
		return categoria;
	}
	
	public void setCategoria(String categoria) {
		boolean categoriaValida = false;
		String categoriaNormalizada = normalizarString(categoria);
		for (String cat : categorias) {
			if (normalizarString(cat).equals(categoriaNormalizada)) {
				categoriaValida = true;
				break;
			}
		}
		if (categoriaValida) {
			this.categoria = categoria;
		} else {
			System.out.println("Categoria inválida. Usando 'Outros' como padrão.");
			this.categoria = "Outros";
		}
	}
	
	public double getPreco() {
		return preco;
	}
	
	public void setPreco(double preco) {
		if (preco < 0) {
			System.out.println("Erro: preço não pode ser negativo");
			this.preco = 0;
		} else {
			this.preco = preco;
		}
	}
	
	public int getCodigoProduto() {
		return codigoProduto;
	}
	
	public void setCodigoProduto(int codigoProduto) {
		// Validar que o código tenha exatamente 5 dígitos (10000 a 99999)
		if (codigoProduto < 10000 || codigoProduto > 99999) {
			System.out.println("Erro: código de produto deve ter exatamente 5 dígitos");
			this.codigoProduto = 0;
		} else {
			this.codigoProduto = codigoProduto;
		}
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		if (quantidade < 0) {
			System.out.println("Erro: quantidade não pode ser negativa");
			this.quantidade = 0;
		} else {
			this.quantidade = quantidade;
		}
	}

	public boolean getTemVenda() {
		return temVenda;
	}

	public void setTemVenda(boolean temVenda) {
		this.temVenda = temVenda;
	}
	
	public void renderizarProduto() {
		System.out.println("Nome: " + this.nome);
		System.out.println("Categoria: " + this.categoria);
		System.out.println("Preço: " + this.preco);
		System.out.println("Código: " + this.codigoProduto);
		System.out.println("Quantidade: " + this.quantidade);
		String detalhes = getDetalhes();
		if (detalhes != null && !detalhes.isEmpty()) {
			System.out.println(detalhes);
		}
	}
}
