package store;
import java.util.ArrayList;

public class Catalogo {
	private ArrayList<ProdutoAbstrato> listaProdutos;

	public Catalogo() {
		this.listaProdutos = new ArrayList<>();
	}

	public void adicionarProduto(ProdutoAbstrato p) throws CodigoDuplicadoException {
		for (ProdutoAbstrato prod : listaProdutos) {
			if (prod.getCodigoProduto() == p.getCodigoProduto()) {
				throw new CodigoDuplicadoException("Código já existe no catálogo");
			}
		}
		listaProdutos.add(p);
	}

	public ProdutoAbstrato buscarProduto(int codigo) {
		for (ProdutoAbstrato p : listaProdutos) {
			if (p.getCodigoProduto() == codigo) {
				return p;
			}
		}
		return null;
	}

	public void listarCatalogo() {
		if (listaProdutos.isEmpty()) {
			System.out.println("Catálogo vazio");
			return;
		}
		System.out.println("=== CATÁLOGO ===");
		for (int i = 0; i < listaProdutos.size(); i++) {
			System.out.println("Produto " + (i + 1) + ":");
			listaProdutos.get(i).renderizarProduto();
			System.out.println("------------------");
		}
	}

	public ArrayList<ProdutoAbstrato> getListaProdutos() {
		return listaProdutos;
	}
}
