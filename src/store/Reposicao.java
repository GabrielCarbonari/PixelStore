package store;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Reposicao {
	private String fornecedor;
	private LocalDateTime data;
	private ArrayList<ItemReposicao> itens;
	private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

	public Reposicao(String fornecedor) {
		if (fornecedor == null || fornecedor.trim().isEmpty()) {
			throw new IllegalArgumentException("Fornecedor não pode ser vazio");
		}
		this.fornecedor = fornecedor;
		this.data = LocalDateTime.now();
		this.itens = new ArrayList<>();
	}

	public String getFornecedor() {
		return fornecedor;
	}

	public LocalDateTime getData() {
		return data;
	}

	public ArrayList<ItemReposicao> getItens() {
		return itens;
	}

	public void setData(LocalDateTime data) {
		this.data = data;
	}

	public void adicionarItem(ProdutoAbstrato produto, int quantidade) {
		if (quantidade <= 0) {
			throw new IllegalArgumentException("Quantidade deve ser positiva");
		}
		ItemReposicao item = new ItemReposicao(produto, quantidade);
		itens.add(item);
	}

	public void mostrarReposicao() {
		System.out.println("=== REPOSIÇÃO ===");
		System.out.println("Fornecedor: " + fornecedor);
		System.out.println("Data: " + data.format(FORMATO_DATA));
		System.out.println("Itens:");
		for (ItemReposicao item : itens) {
			item.mostrarItem();
		}
		System.out.println("===============");
	}
}
