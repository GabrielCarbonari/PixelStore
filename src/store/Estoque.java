package store;
import java.util.ArrayList;

public class Estoque {
	private ArrayList<ProdutoAbstrato> listaProdutos;

	public Estoque() {
		this.listaProdutos = new ArrayList<>();
	}

	public void adicionarProduto(ProdutoAbstrato p) throws CodigoDuplicadoException {
		for (int i = 0; i < listaProdutos.size(); i++) {
			if (listaProdutos.get(i).getCodigoProduto() == p.getCodigoProduto()) {
				throw new CodigoDuplicadoException("Código de produto já existe");
			}
		}
		listaProdutos.add(p);
		System.out.println("Produto adicionado ao estoque!");
	}

	public ProdutoAbstrato buscarProduto(int codigo) {
		for (int i = 0; i < listaProdutos.size(); i++) {
			if (listaProdutos.get(i).getCodigoProduto() == codigo) {
				return listaProdutos.get(i);
			}
		}
		return null;
	}

	public void removerProduto(int codigo) {
		for (int i = 0; i < listaProdutos.size(); i++) {
			if (listaProdutos.get(i).getCodigoProduto() == codigo) {
				if (listaProdutos.get(i).getTemVenda()) {
					System.out.println("Erro: não é possível excluir produto que já foi vendido");
					return;
				}
				listaProdutos.remove(i);
				System.out.println("Produto removido do estoque!");
				return;
			}
		}
		System.out.println("Produto não encontrado");
	}

	public void atualizarQuantidade(int codigo, int qtd) {
		for (int i = 0; i < listaProdutos.size(); i++) {
			if (listaProdutos.get(i).getCodigoProduto() == codigo) {
				int novaQtd = listaProdutos.get(i).getQuantidade() + qtd;
				if (novaQtd < 0) {
					System.out.println("Erro: quantidade não pode ficar negativa");
					return;
				}
				listaProdutos.get(i).setQuantidade(novaQtd);
				System.out.println("Estoque atualizado!");
				return;
			}
		}
		System.out.println("Produto não encontrado");
	}

	public void listarEstoque() {
		if (listaProdutos.isEmpty()) {
			System.out.println("Estoque vazio");
			return;
		}
		System.out.println("=== ESTOQUE ===");
		for (int i = 0; i < listaProdutos.size(); i++) {
			System.out.println("Produto " + (i + 1) + ":");
			listaProdutos.get(i).renderizarProduto();
			System.out.println("------------------");
		}
	}

	public boolean verificarEstoque(int codigo, int qtd) {
		for (int i = 0; i < listaProdutos.size(); i++) {
			if (listaProdutos.get(i).getCodigoProduto() == codigo) {
				return listaProdutos.get(i).getQuantidade() >= qtd;
			}
		}
		return false;
	}

	public void listarEstoqueBaixo(int limite) {
		System.out.println("=== PRODUTOS COM ESTOQUE BAIXO (< " + limite + ") ===");
		boolean encontrou = false;
		for (int i = 0; i < listaProdutos.size(); i++) {
			if (listaProdutos.get(i).getQuantidade() < limite) {
				listaProdutos.get(i).renderizarProduto();
				System.out.println("------------------");
				encontrou = true;
			}
		}
		if (!encontrou) {
			System.out.println("Nenhum produto com estoque baixo");
		}
	}

	public void marcarComoVendido(int codigo) {
		for (int i = 0; i < listaProdutos.size(); i++) {
			if (listaProdutos.get(i).getCodigoProduto() == codigo) {
				listaProdutos.get(i).setTemVenda(true);
				return;
			}
		}
	}

	public ArrayList<ProdutoAbstrato> getListaProdutos() {
		return listaProdutos;
	}
}
