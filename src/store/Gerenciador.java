package store;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

public class Gerenciador {
	private Estoque estoque;
	private Catalogo catalogo;
	private ArrayList<Pedido> historicoVendas;
	private ArrayList<Cliente> clientes;
	private ArrayList<Reposicao> historicoReposicoes;
	private Persistencia persistencia;
	private Scanner scanner;
	private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

	public Gerenciador() {
		this.estoque = new Estoque();
		this.catalogo = new Catalogo();
		this.historicoVendas = new ArrayList<>();
		this.clientes = new ArrayList<>();
		this.historicoReposicoes = new ArrayList<>();
		this.persistencia = new Persistencia();
		this.scanner = new Scanner(System.in);
		carregarDados();
	}

	public void menu() {
		int opcao;
		do {
			System.out.println("\n=== PIXEL STORE - SISTEMA DE GESTÃO ===");
			System.out.println("1 - Cadastrar Produto");
			System.out.println("2 - Listar Estoque");
			System.out.println("3 - Listar Catálogo");
			System.out.println("4 - Atualizar Estoque");
			System.out.println("5 - Listar Estoque Baixo");
			System.out.println("6 - Iniciar Venda");
			System.out.println("7 - Ver Histórico de Vendas");
			System.out.println("8 - Buscar Produto");
			System.out.println("9 - Excluir Produto");
			System.out.println("10 - Gerar Relatórios");
			System.out.println("11 - Registrar Reposição");
			System.out.println("12 - Gerenciar Clientes");
			System.out.println("13 - Salvar Dados");
			System.out.println("14 - Carregar Dados");
			System.out.println("0 - Sair");
			System.out.print("Escolha uma opção: ");
			opcao = scanner.nextInt();
			scanner.nextLine();

			switch (opcao) {
				case 1:
					cadastrarProduto();
					break;
				case 2:
					listarProdutos();
					break;
				case 3:
					listarCatalogo();
					break;
				case 4:
					atualizarEstoque();
					break;
				case 5:
					listarEstoqueBaixo();
					break;
				case 6:
					iniciarVenda();
					break;
				case 7:
					verHistoricoVendas();
					break;
				case 8:
					buscarProduto();
					break;
				case 9:
					excluirProduto();
					break;
				case 10:
					menuRelatorios();
					break;
				case 11:
					registrarReposicao();
					break;
				case 12:
					menuClientes();
					break;
				case 13:
					salvarDados();
					break;
				case 14:
					carregarDados();
					break;
				case 0:
					salvarDados();
					System.out.println("Saindo do sistema...");
					break;
				default:
					System.out.println("Opção inválida!");
			}
		} while (opcao != 0);
	}

	private void cadastrarProduto() {
		System.out.println("\n=== CADASTRAR PRODUTO ===");
		System.out.print("Nome do produto: ");
		String nome = scanner.nextLine().replace(",", "");

		System.out.print("Categoria (Acessório, Jogo, ActionFigure, Console, Camiseta): ");
		String categoria = scanner.nextLine().replace(",", "");

		System.out.print("Preço: ");
		double preco = scanner.nextDouble();

		int codigo = gerarCodigoUnico();
		System.out.println("Código do produto gerado: " + codigo);

		System.out.print("Quantidade inicial: ");
		int quantidade = scanner.nextInt();
		scanner.nextLine();

		try {
			ProdutoAbstrato p = null;
			String categoriaNormalizada = ProdutoAbstrato.normalizarString(categoria);
			switch (categoriaNormalizada) {
				case "jogo":
					System.out.print("Console: ");
					String plataforma = scanner.nextLine().replace(",", "");
					p = new Jogo(nome, categoria, preco, codigo, quantidade, plataforma);
					break;
				case "console":
					System.out.print("Geração: ");
					String geracao = scanner.nextLine().replace(",", "");
					p = new Console(nome, categoria, preco, codigo, quantidade, geracao);
					break;
				case "acessório":
					System.out.print("Tipo: ");
					String tipo = scanner.nextLine().replace(",", "");
					p = new Acessorio(nome, categoria, preco, codigo, quantidade, tipo);
					break;
				case "actionfigure":
					System.out.print("Franquia: ");
					String franquia = scanner.nextLine().replace(",", "");
					p = new ActionFigure(nome, categoria, preco, codigo, quantidade, franquia);
					break;
				case "camiseta":
					System.out.print("Tamanho: ");
					String tamanho = scanner.nextLine().replace(",", "");
					p = new Camiseta(nome, categoria, preco, codigo, quantidade, tamanho);
					break;
				default:
					System.out.println("Categoria inválida");
					return;
			}
			catalogo.adicionarProduto(p);
			estoque.adicionarProduto(p);
			salvarDados();
		} catch (CodigoDuplicadoException e) {
			System.out.println("Erro: " + e.getMessage());
		}
	}

	private void listarProdutos() {
		System.out.println();
		estoque.listarEstoque();
	}

	private void listarCatalogo() {
		System.out.println();
		catalogo.listarCatalogo();
	}

	private void atualizarEstoque() {
		System.out.println("\n=== ATUALIZAR ESTOQUE ===");
		System.out.print("Código do produto: ");
		int codigo = scanner.nextInt();

		System.out.print("Quantidade a adicionar (use negativo para remover): ");
		int qtd = scanner.nextInt();
		scanner.nextLine();

		estoque.atualizarQuantidade(codigo, qtd);
	}

	private void excluirProduto() {
		System.out.println("\n=== EXCLUIR PRODUTO ===");
		System.out.print("Código do produto: ");
		int codigo = scanner.nextInt();
		scanner.nextLine();

		estoque.removerProduto(codigo);
		salvarDados();
	}

	private void listarEstoqueBaixo() {
		System.out.println("\n=== ESTOQUE BAIXO ===");
		System.out.print("Defina o limite: ");
		int limite = scanner.nextInt();
		scanner.nextLine(); 

		estoque.listarEstoqueBaixo(limite);
	}

	private void iniciarVenda() {
		System.out.println("\n=== INICIAR VENDA ===");
		System.out.print("CPF do cliente: ");
		String cpf = scanner.nextLine().replace(",", "");

		Cliente cliente = null;
		for (Cliente c : clientes) {
			if (c.getCpf().equals(cpf)) {
				cliente = c;
				break;
			}
		}

		if (cliente == null) {
			System.out.print("Cliente não encontrado. Deseja cadastrar? (1-Sim, 2-Não): ");
			int op = scanner.nextInt();
			scanner.nextLine();
			if (op == 1) {
				System.out.print("Nome: ");
				String nome = scanner.nextLine().replace(",", "");
				System.out.print("Telefone: ");
				String telefone = scanner.nextLine().replace(",", "");
				cliente = new Cliente(nome, cpf, telefone);
				clientes.add(cliente);
			} else {
				System.out.println("Venda cancelada");
				return;
			}
		}

		try {
			Pedido pedido = new Pedido(cliente);
			int opcao = 1;
			do {
				System.out.print("Código do produto (0 para finalizar): ");
				int codigo = scanner.nextInt();

				if (codigo == 0) {
					break;
				}

				System.out.print("Quantidade: ");
				int qtd = scanner.nextInt();
				scanner.nextLine();

				ProdutoAbstrato p = estoque.buscarProduto(codigo);
				if (p == null) {
					throw new ProdutoNaoEncontradoException("Produto não encontrado");
				}

				if (!estoque.verificarEstoque(codigo, qtd)) {
					throw new EstoqueInsuficienteException("Estoque insuficiente");
				}

				pedido.adicionarItem(p, qtd);
				System.out.println("Item adicionado ao pedido!");

				System.out.print("Adicionar mais itens? (1-Sim, 2-Não): ");
				opcao = scanner.nextInt();
				scanner.nextLine();
			} while (opcao == 1);

			if (pedido.getItens().isEmpty()) {
				System.out.println("Pedido cancelado - nenhum item adicionado");
				return;
			}

			pedido.calcularTotal();
			pedido.mostrarPedido();

			System.out.print("Confirmar venda? (1-Sim, 2-Não): ");
			int confirmar = scanner.nextInt();
			scanner.nextLine();

			if (confirmar == 1) {
				for (ItemPedido item : pedido.getItens()) {
					int codigo = item.getProduto().getCodigoProduto();
					int qtd = item.getQuantidade();
					estoque.atualizarQuantidade(codigo, -qtd);
				}

				cliente.adicionarCompra(pedido);
				historicoVendas.add(pedido);
				System.out.println("Venda realizada com sucesso!");
			} else {
				System.out.println("Venda cancelada");
			}
		} catch (ProdutoNaoEncontradoException e) {
			System.out.println("Erro: " + e.getMessage());
		} catch (EstoqueInsuficienteException e) {
			System.out.println("Erro: " + e.getMessage());
		}
	}

	private void verHistoricoVendas() {
		System.out.println("\n=== HISTÓRICO DE VENDAS ===");
		if (historicoVendas.isEmpty()) {
			System.out.println("Nenhuma venda registrada");
			return;
		}

		for (int i = 0; i < historicoVendas.size(); i++) {
			System.out.println("Venda #" + (i + 1) + ":");
			historicoVendas.get(i).mostrarPedido();
			System.out.println();
		}
	}

	private void buscarProduto() {
		System.out.println("\n=== BUSCAR PRODUTO ===");
		System.out.println("1 - Por código");
		System.out.println("2 - Por nome");
		System.out.print("Escolha: ");
		int op = scanner.nextInt();
		scanner.nextLine();

		try {
			if (op == 1) {
				System.out.print("Código: ");
				int codigo = scanner.nextInt();
				scanner.nextLine();
				ProdutoAbstrato p = catalogo.buscarProduto(codigo);
				if (p == null) {
					throw new ProdutoNaoEncontradoException("Produto não encontrado");
				}
				p.renderizarProduto();
			} else if (op == 2) {
				System.out.print("Nome: ");
				String nome = scanner.nextLine();
				String nomeNormalizado = ProdutoAbstrato.normalizarString(nome);
				System.out.println("Produtos encontrados:");
				for (int i = 0; i < catalogo.getListaProdutos().size(); i++) {
					if (ProdutoAbstrato.normalizarString(catalogo.getListaProdutos().get(i).getNome()).contains(nomeNormalizado)) {
						catalogo.getListaProdutos().get(i).renderizarProduto();
						System.out.println();
					}
				}
			}
		} catch (ProdutoNaoEncontradoException e) {
			System.out.println("Erro: " + e.getMessage());
		}
	}

	private void menuRelatorios() {
		int opcao;
		do {
			System.out.println("\n=== RELATÓRIOS ===");
			System.out.println("1 - Produtos vendidos em período");
			System.out.println("2 - Faturamento em período");
			System.out.println("3 - Produtos mais vendidos");
			System.out.println("4 - Produtos por categoria");
			System.out.println("5 - Vendas por cliente");
			System.out.println("6 - Histórico de produto");
			System.out.println("7 - Histórico de reposições");
			System.out.println("8 - Voltar");
			System.out.print("Escolha: ");
			opcao = scanner.nextInt();
			scanner.nextLine();

			switch (opcao) {
				case 1:
					relatorioProdutosVendidosPeriodo();
					break;
				case 2:
					relatorioFaturamentoPeriodo();
					break;
				case 3:
					relatorioProdutosMaisVendidos();
					break;
				case 4:
					relatorioProdutosPorCategoria();
					break;
				case 5:
					relatorioVendasPorCliente();
					break;
				case 6:
					relatorioHistoricoProduto();
					break;
				case 7:
					relatorioHistoricoReposicoes();
					break;
				case 8:
					break;
				default:
					System.out.println("Opção inválida");
			}
		} while (opcao != 8);
	}

	private void relatorioProdutosVendidosPeriodo() {
		System.out.println("\n=== PRODUTOS VENDIDOS EM PERÍODO ===");
		System.out.print("Data início (YYYY-MM-DD): ");
		String inicioStr = scanner.nextLine();
		System.out.print("Data fim (YYYY-MM-DD): ");
		String fimStr = scanner.nextLine();

		System.out.println("Produtos vendidos:");
		for (Pedido pedido : historicoVendas) {
			String dataPedido = pedido.getDataHora().toString().substring(0, 10);
			if (dataPedido.compareTo(inicioStr) >= 0 && dataPedido.compareTo(fimStr) <= 0) {
				System.out.println("Data: " + pedido.getDataHora().format(FORMATO_DATA));
				for (ItemPedido item : pedido.getItens()) {
					System.out.println("- " + item.getProduto().getNome() + " (Qtd: " + item.getQuantidade() + ")");
				}
			}
		}
	}

	private void relatorioFaturamentoPeriodo() {
		System.out.println("\n=== FATURAMENTO EM PERÍODO ===");
		System.out.print("Data início (YYYY-MM-DD): ");
		String inicioStr = scanner.nextLine();
		System.out.print("Data fim (YYYY-MM-DD): ");
		String fimStr = scanner.nextLine();

		double total = 0;
		for (Pedido pedido : historicoVendas) {
			String dataPedido = pedido.getDataHora().toString().substring(0, 10);
			if (dataPedido.compareTo(inicioStr) >= 0 && dataPedido.compareTo(fimStr) <= 0) {
				System.out.println("Data: " + pedido.getDataHora().format(FORMATO_DATA) + " - Valor: R$ " + pedido.getValorTotal());
				total += pedido.getValorTotal();
			}
		}
		System.out.println("Faturamento total: R$ " + total);
	}

	private void relatorioProdutosMaisVendidos() {
		System.out.println("\n=== PRODUTOS MAIS VENDIDOS ===");
		System.out.print("Top quantos? ");
		int top = scanner.nextInt();
		scanner.nextLine();

		ArrayList<String> nomes = new ArrayList<>();
		ArrayList<Integer> quantidades = new ArrayList<>();
		for (Pedido pedido : historicoVendas) {
			for (ItemPedido item : pedido.getItens()) {
				String nome = item.getProduto().getNome();
				int posicao = -1;
				for (int i = 0; i < nomes.size(); i++) {
					if (nomes.get(i).equals(nome)) {
						posicao = i;
						break;
					}
				}
				if (posicao == -1) {
					nomes.add(nome);
					quantidades.add(item.getQuantidade());
				} else {
					quantidades.set(posicao, quantidades.get(posicao) + item.getQuantidade());
				}
			}
		}

		boolean[] impressos = new boolean[nomes.size()];
		for (int t = 0; t < top && t < nomes.size(); t++) {
			int maior = -1;
			for (int i = 0; i < nomes.size(); i++) {
				if (!impressos[i] && (maior == -1 || quantidades.get(i) > quantidades.get(maior))) {
					maior = i;
				}
			}
			if (maior == -1) {
				break;
			}
			impressos[maior] = true;
			System.out.println(nomes.get(maior) + ": " + quantidades.get(maior) + " unidades");
		}
	}

	private void relatorioProdutosPorCategoria() {
		System.out.println("\n=== PRODUTOS POR CATEGORIA ===");
		System.out.print("Categoria: ");
		String categoria = scanner.nextLine();
		String categoriaNormalizada = ProdutoAbstrato.normalizarString(categoria);

		for (int i = 0; i < catalogo.getListaProdutos().size(); i++) {
			if (ProdutoAbstrato.normalizarString(catalogo.getListaProdutos().get(i).getCategoria()).equals(categoriaNormalizada)) {
				catalogo.getListaProdutos().get(i).renderizarProduto();
				System.out.println();
			}
		}
	}

	private void relatorioVendasPorCliente() {
		System.out.println("\n=== VENDAS POR CLIENTE ===");
		System.out.print("CPF do cliente: ");
		String cpf = scanner.nextLine();

		for (Cliente cliente : clientes) {
			if (cliente.getCpf().equals(cpf)) {
				System.out.println("Cliente: " + cliente.getNome());
				System.out.println("Total de compras: " + cliente.getHistoricoCompras().size());
				double totalGasto = 0;
				for (Pedido pedido : cliente.getHistoricoCompras()) {
					totalGasto += pedido.getValorTotal();
				}
				System.out.println("Total gasto: R$ " + totalGasto);
				return;
			}
		}
		System.out.println("Cliente não encontrado");
	}

	private void relatorioHistoricoProduto() {
		System.out.println("\n=== HISTÓRICO DE PRODUTO ===");
		System.out.print("Código do produto: ");
		int codigo = scanner.nextInt();
		scanner.nextLine();

		try {
			ProdutoAbstrato produto = catalogo.buscarProduto(codigo);
			if (produto == null) {
				throw new ProdutoNaoEncontradoException("Produto não encontrado");
			}

			System.out.println("Produto: " + produto.getNome());
			System.out.println("Vendas envolvendo este produto:");
			for (Pedido pedido : historicoVendas) {
				for (ItemPedido item : pedido.getItens()) {
					if (item.getProduto().getCodigoProduto() == codigo) {
						System.out.println("- Data: " + pedido.getDataHora().format(FORMATO_DATA) + ", Qtd: " + item.getQuantidade());
					}
				}
			}
		} catch (ProdutoNaoEncontradoException e) {
			System.out.println("Erro: " + e.getMessage());
		}
	}

	private void relatorioHistoricoReposicoes() {
		System.out.println("\n=== HISTÓRICO DE REPOSIÇÕES ===");
		if (historicoReposicoes.isEmpty()) {
			System.out.println("Nenhuma reposição registrada");
			return;
		}

		for (int i = 0; i < historicoReposicoes.size(); i++) {
			System.out.println("Reposição #" + (i + 1) + ":");
			historicoReposicoes.get(i).mostrarReposicao();
			System.out.println();
		}
	}

	private void registrarReposicao() {
		System.out.println("\n=== REGISTRAR REPOSIÇÃO ===");
		System.out.print("Fornecedor: ");
		String fornecedor = scanner.nextLine().replace(",", "");

		try {
			Reposicao reposicao = new Reposicao(fornecedor);
			int opcao = 1;
			do {
				System.out.print("Código do produto (0 para finalizar): ");
				int codigo = scanner.nextInt();

				if (codigo == 0) {
					break;
				}

				System.out.print("Quantidade: ");
				int qtd = scanner.nextInt();
				scanner.nextLine();

				ProdutoAbstrato p = estoque.buscarProduto(codigo);
				if (p == null) {
					System.out.println("Produto não encontrado");
					continue;
				}

				reposicao.adicionarItem(p, qtd);
				estoque.atualizarQuantidade(codigo, qtd);
				System.out.println("Item adicionado!");

				System.out.print("Adicionar mais itens? (1-Sim, 2-Não): ");
				opcao = scanner.nextInt();
				scanner.nextLine();
			} while (opcao == 1);

			historicoReposicoes.add(reposicao);
			reposicao.mostrarReposicao();
			System.out.println("Reposição registrada!");
		} catch (IllegalArgumentException e) {
			System.out.println("Erro: " + e.getMessage());
		}
	}

	private void menuClientes() {
		int opcao;
		do {
			System.out.println("\n=== GERENCIAR CLIENTES ===");
			System.out.println("1 - Cadastrar cliente");
			System.out.println("2 - Listar clientes");
			System.out.println("3 - Voltar");
			System.out.print("Escolha: ");
			opcao = scanner.nextInt();
			scanner.nextLine();

			switch (opcao) {
				case 1:
					cadastrarCliente();
					break;
				case 2:
					listarClientes();
					break;
				case 3:
					break;
				default:
					System.out.println("Opção inválida");
			}
		} while (opcao != 3);
	}

	private void cadastrarCliente() {
		System.out.println("\n=== CADASTRAR CLIENTE ===");
		System.out.print("Nome: ");
		String nome = scanner.nextLine().replace(",", "");
		System.out.print("CPF: ");
		String cpf = scanner.nextLine().replace(",", "");
		System.out.print("Telefone: ");
		String telefone = scanner.nextLine().replace(",", "");

		Cliente cliente = new Cliente(nome, cpf, telefone);
		clientes.add(cliente);
		System.out.println("Cliente cadastrado!");
	}

	private void listarClientes() {
		System.out.println("\n=== LISTA DE CLIENTES ===");
		if (clientes.isEmpty()) {
			System.out.println("Nenhum cliente cadastrado");
			return;
		}
		for (Cliente cliente : clientes) {
			cliente.mostrarCliente();
			System.out.println();
		}
	}

	private void salvarDados() {
		System.out.println("\n=== SALVAR DADOS ===");
		persistencia.salvarCatalogo(catalogo.getListaProdutos(), "dados/catalogo.csv");
		persistencia.salvarProdutos(estoque.getListaProdutos(), "dados/produtos.csv");
		persistencia.salvarClientes(clientes, "dados/clientes.csv");
		persistencia.salvarPedidos(historicoVendas, "dados/pedidos.csv");
		persistencia.salvarReposicoes(historicoReposicoes, "dados/reposicoes.csv");
		System.out.println("Dados salvos com sucesso!");
	}

	private void carregarDados() {
		System.out.println("\n=== CARREGAR DADOS ===");
		ArrayList<ProdutoAbstrato> catalogoProdutos = persistencia.carregarCatalogo("dados/catalogo.csv");
		ArrayList<ProdutoAbstrato> estoqueProdutos = persistencia.carregarProdutos("dados/produtos.csv");
		ArrayList<Cliente> clientesCarregados = persistencia.carregarClientes("dados/clientes.csv");
		ArrayList<Pedido> pedidos = persistencia.carregarPedidos("dados/pedidos.csv", catalogoProdutos, clientesCarregados);
		ArrayList<Reposicao> reposicoes = persistencia.carregarReposicoes("dados/reposicoes.csv", catalogoProdutos);

		for (ProdutoAbstrato p : catalogoProdutos) {
			try {
				catalogo.adicionarProduto(p);
			} catch (CodigoDuplicadoException e) {
				System.out.println("Erro ao carregar catálogo: " + e.getMessage());
			}
		}

		for (ProdutoAbstrato p : estoqueProdutos) {
			try {
				estoque.adicionarProduto(p);
			} catch (CodigoDuplicadoException e) {
				System.out.println("Erro ao carregar estoque: " + e.getMessage());
			}
		}
		this.clientes = clientesCarregados;
		this.historicoVendas = pedidos;
		this.historicoReposicoes = reposicoes;

		System.out.println("Dados carregados com sucesso!");
	}

	private int gerarCodigoUnico() {
		int codigo;
		do {
			codigo = (int) (Math.random() * (99999 - 10000 + 1)) + 10000;
		} while (estoque.buscarProduto(codigo) != null);
		return codigo;
	}
}
