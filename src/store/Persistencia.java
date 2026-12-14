package store;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Persistencia {
	private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

	private void garantirPastaExiste(String caminhoArquivo) {
		File arquivo = new File(caminhoArquivo);
		File pasta = arquivo.getParentFile();
		if (pasta != null && !pasta.exists()) {
			pasta.mkdirs();
		}
	}

	public void salvarProdutos(ArrayList<ProdutoAbstrato> produtos, String arquivo) {
		garantirPastaExiste(arquivo);
		BufferedWriter writer = null;
		try {
			writer = new BufferedWriter(new FileWriter(arquivo));
			for (ProdutoAbstrato p : produtos) {
				String linha = p.getTipoProduto() + "," +
					p.getNome() + "," +
					p.getCategoria() + "," +
					p.getPreco() + "," +
					p.getCodigoProduto() + "," +
					p.getQuantidade() + "," +
					p.getTemVenda() + "," +
					p.getAtributo();
				writer.write(linha);
				writer.newLine();
			}
			writer.close();
		} catch (IOException e) {
			System.out.println("Erro ao salvar produtos: " + e.getMessage());
		}
	}

	public ArrayList<ProdutoAbstrato> carregarProdutos(String arquivo) {
		ArrayList<ProdutoAbstrato> produtos = new ArrayList<>();
		if (!new File(arquivo).exists()) {
			return produtos;
		}
		BufferedReader reader = null;
		try {
			reader = new BufferedReader(new FileReader(arquivo));
			String linha;
			while ((linha = reader.readLine()) != null) {
				String[] partes = linha.split(",");
				if (partes.length < 7) {
					System.out.println("Linha ignorada (formato inválido): " + linha);
					continue;
				}
				ProdutoAbstrato p = null;
				boolean temVenda = false;
				try {
					String tipo = partes[0];
					String nome = partes[1];
					String categoria = partes[2];
					double preco = Double.parseDouble(partes[3]);
					int codigo = Integer.parseInt(partes[4]);
					int quantidade = Integer.parseInt(partes[5]);
					temVenda = Boolean.parseBoolean(partes[6]);
					String atributo = partes.length > 7 ? partes[7] : "";

					switch (tipo) {
						case "Jogo":
							p = new Jogo(nome, categoria, preco, codigo, quantidade, atributo);
							break;
						case "Console":
							p = new Console(nome, categoria, preco, codigo, quantidade, atributo);
							break;
						case "Acessorio":
							p = new Acessorio(nome, categoria, preco, codigo, quantidade, atributo);
							break;
						case "ActionFigure":
							p = new ActionFigure(nome, categoria, preco, codigo, quantidade, atributo);
							break;
						case "Camiseta":
							p = new Camiseta(nome, categoria, preco, codigo, quantidade, atributo);
							break;
					}
				} catch (NumberFormatException e) {
					System.out.println("Linha ignorada (formato inválido): " + linha);
					continue;
				}
				if (p != null) {
					p.setTemVenda(temVenda);
					produtos.add(p);
				}
			}
			reader.close();
		} catch (IOException e) {
			System.out.println("Erro ao carregar produtos: " + e.getMessage());
		}
		return produtos;
	}

	public void salvarCatalogo(ArrayList<ProdutoAbstrato> produtos, String arquivo) {
		garantirPastaExiste(arquivo);
		BufferedWriter writer = null;
		try {
			writer = new BufferedWriter(new FileWriter(arquivo));
			for (ProdutoAbstrato p : produtos) {
				String linha = p.getTipoProduto() + "," +
					p.getNome() + "," +
					p.getCategoria() + "," +
					p.getPreco() + "," +
					p.getCodigoProduto() + "," +
					p.getQuantidade() + "," +
					p.getTemVenda() + "," +
					p.getAtributo();
				writer.write(linha);
				writer.newLine();
			}
			writer.close();
		} catch (IOException e) {
			System.out.println("Erro ao salvar catálogo: " + e.getMessage());
		}
	}

	public ArrayList<ProdutoAbstrato> carregarCatalogo(String arquivo) {
		ArrayList<ProdutoAbstrato> produtos = new ArrayList<>();
		if (!new File(arquivo).exists()) {
			return produtos;
		}
		BufferedReader reader = null;
		try {
			reader = new BufferedReader(new FileReader(arquivo));
			String linha;
			while ((linha = reader.readLine()) != null) {
				String[] partes = linha.split(",");
				if (partes.length < 7) {
					System.out.println("Linha ignorada (formato inválido): " + linha);
					continue;
				}
				ProdutoAbstrato p = null;
				boolean temVenda = false;
				try {
					String tipo = partes[0];
					String nome = partes[1];
					String categoria = partes[2];
					double preco = Double.parseDouble(partes[3]);
					int codigo = Integer.parseInt(partes[4]);
					int quantidade = Integer.parseInt(partes[5]);
					temVenda = Boolean.parseBoolean(partes[6]);
					String atributo = partes.length > 7 ? partes[7] : "";

					switch (tipo) {
						case "Jogo":
							p = new Jogo(nome, categoria, preco, codigo, quantidade, atributo);
							break;
						case "Console":
							p = new Console(nome, categoria, preco, codigo, quantidade, atributo);
							break;
						case "Acessorio":
							p = new Acessorio(nome, categoria, preco, codigo, quantidade, atributo);
							break;
						case "ActionFigure":
							p = new ActionFigure(nome, categoria, preco, codigo, quantidade, atributo);
							break;
						case "Camiseta":
							p = new Camiseta(nome, categoria, preco, codigo, quantidade, atributo);
							break;
					}
				} catch (NumberFormatException e) {
					System.out.println("Linha ignorada (formato inválido): " + linha);
					continue;
				}
				if (p != null) {
					p.setTemVenda(temVenda);
					produtos.add(p);
				}
			}
			reader.close();
		} catch (IOException e) {
			System.out.println("Erro ao carregar catálogo: " + e.getMessage());
		}
		return produtos;
	}

	public void salvarClientes(ArrayList<Cliente> clientes, String arquivo) {
		garantirPastaExiste(arquivo);
		BufferedWriter writer = null;
		try {
			writer = new BufferedWriter(new FileWriter(arquivo));
			for (Cliente c : clientes) {
				String linha = c.getNome() + "," + c.getCpf() + "," + c.getTelefone();
				writer.write(linha);
				writer.newLine();
			}
			writer.close();
		} catch (IOException e) {
			System.out.println("Erro ao salvar clientes: " + e.getMessage());
		}
	}

	public ArrayList<Cliente> carregarClientes(String arquivo) {
		ArrayList<Cliente> clientes = new ArrayList<>();
		if (!new File(arquivo).exists()) {
			return clientes;
		}
		BufferedReader reader = null;
		try {
			reader = new BufferedReader(new FileReader(arquivo));
			String linha;
			while ((linha = reader.readLine()) != null) {
				String[] partes = linha.split(",");
				if (partes.length < 3) {
					System.out.println("Linha ignorada (formato inválido): " + linha);
					continue;
				}
				Cliente c = new Cliente(partes[0], partes[1], partes[2]);
				clientes.add(c);
			}
			reader.close();
		} catch (IOException e) {
			System.out.println("Erro ao carregar clientes: " + e.getMessage());
		}
		return clientes;
	}

	public void salvarPedidos(ArrayList<Pedido> pedidos, String arquivo) {
		if (pedidos.isEmpty()) {
			return;
		}
		garantirPastaExiste(arquivo);
		BufferedWriter writer = null;
		try {
			writer = new BufferedWriter(new FileWriter(arquivo));
			for (Pedido p : pedidos) {
				for (ItemPedido item : p.getItens()) {
					String linha = p.getCliente().getCpf() + "," +
						p.getDataHora().format(FORMATO_DATA) + "," +
						item.getProduto().getCodigoProduto() + "," +
						item.getQuantidade() + "," +
						p.getValorTotal();
					writer.write(linha);
					writer.newLine();
				}
			}
			writer.close();
		} catch (IOException e) {
			System.out.println("Erro ao salvar pedidos: " + e.getMessage());
		}
	}

	public ArrayList<Pedido> carregarPedidos(String arquivo, ArrayList<ProdutoAbstrato> produtos, ArrayList<Cliente> clientes) {
		ArrayList<Pedido> pedidos = new ArrayList<>();
		if (!new File(arquivo).exists()) {
			return pedidos;
		}
		BufferedReader reader = null;
		try {
			reader = new BufferedReader(new FileReader(arquivo));
			String linha;
			while ((linha = reader.readLine()) != null) {
				String[] partes = linha.split(",");
				if (partes.length < 5) {
					System.out.println("Linha ignorada (formato inválido): " + linha);
					continue;
				}
				try {
					String cpfCliente = partes[0];
					LocalDateTime data = LocalDateTime.parse(partes[1], FORMATO_DATA);
					int codigo = Integer.parseInt(partes[2]);
					int quantidade = Integer.parseInt(partes[3]);
					double valorTotal = Double.parseDouble(partes[4]);

					Cliente cliente = null;
					for (Cliente c : clientes) {
						if (c.getCpf().equals(cpfCliente)) {
							cliente = c;
							break;
						}
					}
					if (cliente == null) {
						continue;
					}

					Pedido pedido = null;
					for (Pedido p : pedidos) {
						if (p.getCliente().getCpf().equals(cpfCliente) && p.getDataHora().equals(data)) {
							pedido = p;
							break;
						}
					}
					if (pedido == null) {
						pedido = new Pedido(cliente);
						pedido.setDataHora(data);
						pedido.setValorTotal(valorTotal);
						pedidos.add(pedido);
						cliente.adicionarCompra(pedido);
					}

					ProdutoAbstrato produto = null;
					for (ProdutoAbstrato prod : produtos) {
						if (prod.getCodigoProduto() == codigo) {
							produto = prod;
							break;
						}
					}
					if (produto != null) {
						pedido.adicionarItem(produto, quantidade);
					}
				} catch (RuntimeException e) {
					System.out.println("Linha ignorada (formato inválido): " + linha);
				}
			}
			reader.close();
		} catch (IOException e) {
			System.out.println("Erro ao carregar pedidos: " + e.getMessage());
		}
		return pedidos;
	}

	public void salvarReposicoes(ArrayList<Reposicao> reposicoes, String arquivo) {
		if (reposicoes.isEmpty()) {
			return;
		}
		garantirPastaExiste(arquivo);
		BufferedWriter writer = null;
		try {
			writer = new BufferedWriter(new FileWriter(arquivo));
			for (Reposicao r : reposicoes) {
				for (ItemReposicao item : r.getItens()) {
					String linha = r.getFornecedor() + "," +
						r.getData().format(FORMATO_DATA) + "," +
						item.getProduto().getCodigoProduto() + "," +
						item.getQuantidade();
					writer.write(linha);
					writer.newLine();
				}
			}
			writer.close();
		} catch (IOException e) {
			System.out.println("Erro ao salvar reposições: " + e.getMessage());
		}
	}

	public ArrayList<Reposicao> carregarReposicoes(String arquivo, ArrayList<ProdutoAbstrato> produtos) {
		ArrayList<Reposicao> reposicoes = new ArrayList<>();
		if (!new File(arquivo).exists()) {
			return reposicoes;
		}
		BufferedReader reader = null;
		try {
			reader = new BufferedReader(new FileReader(arquivo));
			String linha;
			while ((linha = reader.readLine()) != null) {
				String[] partes = linha.split(",");
				if (partes.length < 4) {
					System.out.println("Linha ignorada (formato inválido): " + linha);
					continue;
				}
				try {
					String fornecedor = partes[0];
					LocalDateTime data = LocalDateTime.parse(partes[1], FORMATO_DATA);
					int codigo = Integer.parseInt(partes[2]);
					int quantidade = Integer.parseInt(partes[3]);

					Reposicao reposicao = null;
					for (Reposicao r : reposicoes) {
						if (r.getFornecedor().equals(fornecedor) && r.getData().equals(data)) {
							reposicao = r;
							break;
						}
					}
					if (reposicao == null) {
						reposicao = new Reposicao(fornecedor);
						reposicao.setData(data);
						reposicoes.add(reposicao);
					}

					ProdutoAbstrato produto = null;
					for (ProdutoAbstrato prod : produtos) {
						if (prod.getCodigoProduto() == codigo) {
							produto = prod;
							break;
						}
					}
					if (produto != null) {
						reposicao.adicionarItem(produto, quantidade);
					}
				} catch (RuntimeException e) {
					System.out.println("Linha ignorada (formato inválido): " + linha);
				}
			}
			reader.close();
		} catch (IOException e) {
			System.out.println("Erro ao carregar reposições: " + e.getMessage());
		}
		return reposicoes;
	}
}
