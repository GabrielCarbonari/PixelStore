package store;
import java.util.ArrayList;

public class Estoque {
	private ArrayList<ProdutoAbstrato> listaProdutos;

	public Estoque() {
		this.listaProdutos = new ArrayList<>();
	}

	public void adicionarProduto(ProdutoAbstrato p, int qtd) throws CodigoDuplicadoException {
		for (int i = 0; i < listaProdutos.size(); i++) {
			if (listaProdutos.get(i).getCodigoProduto() == p.getCodigoProduto()) {
				throw new CodigoDuplicadoException("Código de produto já existe");
			}
		}
		listaProdutos.add(p);
		listaQuantidades.add(qtd);
		System.out.println("Produto adicionado ao estoque!");
	}

	public void removerProduto(int codigo) {
		for (int i = 0; i < listaProdutos.size(); i++) {
			if (listaProdutos.get(i).getCodigoProduto() == codigo) {
				if (listaProdutos.get(i).getTemVenda()) {
					System.out.println("Erro: não é possível excluir produto que já foi vendido");
					return;
				}
				listaProdutos.remove(i);
				listaQuantidades.remove(i);
				System.out.println("Produto removido do estoque!");
				return;
			}
		}
		System.out.println("Produto não encontrado");
	}

	public ProdutoAbstrato buscarProduto(int codigo) {
		for (int i = 0; i < listaProdutos.size(); i++) {
			if (listaProdutos.get(i).getCodigoProduto() == codigo) {
				return listaProdutos.get(i);
			}
		}
		return null;
	}

	public void atualizarQuantidade(int codigo, int qtd) {
		for (int i = 0; i < listaProdutos.size(); i++) {
			if (listaProdutos.get(i).getCodigoProduto() == codigo) {
				int novaQtd = listaQuantidades.get(i) + qtd;
				if (novaQtd < 0) {
					System.out.println("Erro: quantidade não pode ficar negativa");
					return;
				}
				listaQuantidades.set(i, novaQtd);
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
			System.out.println("Quantidade em estoque: " + listaQuantidades.get(i));
			System.out.println("------------------");
		}
	}

	public boolean verificarEstoque(int codigo, int qtd) {
		for (int i = 0; i < listaProdutos.size(); i++) {
			if (listaProdutos.get(i).getCodigoProduto() == codigo) {
				return listaQuantidades.get(i) >= qtd;
			}
		}
		return false;
	}

	public void listarEstoqueBaixo(int limite) {
		System.out.println("=== PRODUTOS COM ESTOQUE BAIXO (< " + limite + ") ===");
		boolean encontrou = false;
		for (int i = 0; i < listaProdutos.size(); i++) {
			if (listaQuantidades.get(i) < limite) {
				listaProdutos.get(i).renderizarProduto();
				System.out.println("Quantidade: " + listaQuantidades.get(i));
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
