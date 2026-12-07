package store;
import java.io.*;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Persistencia {
	private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

	public void salvarProdutos(ArrayList<ProdutoAbstrato> produtos, String arquivo) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(arquivo))) {
			for (ProdutoAbstrato p : produtos) {
				String linha = p.getClass().getSimpleName() + "," + 
					p.getNome() + "," + 
					p.getCategoria() + "," + 
					p.getPreco() + "," + 
					p.getCodigoProduto() + "," + 
					p.getQuantidade() + "," + 
					p.getTemVenda();
				writer.write(linha);
				writer.newLine();
			}
		} catch (IOException e) {
			System.out.println("Erro ao salvar produtos: " + e.getMessage());
		}
	}

	public ArrayList<ProdutoAbstrato> carregarProdutos(String arquivo) {
		ArrayList<ProdutoAbstrato> produtos = new ArrayList<>();
		try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
			String linha;
			while ((linha = reader.readLine()) != null) {
				String[] partes = linha.split(",");
				String tipo = partes[0];
				String nome = partes[1];
				String categoria = partes[2];
				double preco = Double.parseDouble(partes[3]);
				int codigo = Integer.parseInt(partes[4]);
				int quantidade = Integer.parseInt(partes[5]);
				boolean temVenda = Boolean.parseBoolean(partes[6]);

				ProdutoAbstrato p = null;
				switch (tipo) {
					case "Jogo":
						p = new Jogo(nome, categoria, preco, codigo, quantidade, "PS5");
						break;
					case "Console":
						p = new Console(nome, categoria, preco, codigo, quantidade, "Atual");
						break;
					case "Acessorio":
						p = new Acessorio(nome, categoria, preco, codigo, quantidade, "Geral");
						break;
					case "ActionFigure":
						p = new ActionFigure(nome, categoria, preco, codigo, quantidade, "Marvel");
						break;
					case "Camiseta":
						p = new Camiseta(nome, categoria, preco, codigo, quantidade, "M");
						break;
				}
				if (p != null) {
					p.setTemVenda(temVenda);
					produtos.add(p);
				}
			}
		} catch (IOException e) {
			System.out.println("Erro ao carregar produtos: " + e.getMessage());
		}
		return produtos;
	}

	public void salvarClientes(ArrayList<Cliente> clientes, String arquivo) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(arquivo))) {
			for (Cliente c : clientes) {
				String linha = c.getNome() + "," + c.getCpf() + "," + c.getTelefone();
				writer.write(linha);
				writer.newLine();
			}
		} catch (IOException e) {
			System.out.println("Erro ao salvar clientes: " + e.getMessage());
		}
	}

	public ArrayList<Cliente> carregarClientes(String arquivo) {
		ArrayList<Cliente> clientes = new ArrayList<>();
		try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
			String linha;
			while ((linha = reader.readLine()) != null) {
				String[] partes = linha.split(",");
				Cliente c = new Cliente(partes[0], partes[1], partes[2]);
				clientes.add(c);
			}
		} catch (IOException e) {
			System.out.println("Erro ao carregar clientes: " + e.getMessage());
		}
		return clientes;
	}

	public void salvarPedidos(ArrayList<Pedido> pedidos, String arquivo) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(arquivo))) {
			for (Pedido p : pedidos) {
				String linha = p.getCliente().getCpf() + "," + 
					p.getDataHora().format(FORMATO_DATA) + "," + 
					p.getValorTotal();
				writer.write(linha);
				writer.newLine();
			}
		} catch (IOException e) {
			System.out.println("Erro ao salvar pedidos: " + e.getMessage());
		}
	}

	public ArrayList<Pedido> carregarPedidos(String arquivo, ArrayList<ProdutoAbstrato> produtos, ArrayList<Cliente> clientes) {
		ArrayList<Pedido> pedidos = new ArrayList<>();
		try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
			String linha;
			while ((linha = reader.readLine()) != null) {
				String[] partes = linha.split(",");
				String cpfCliente = partes[0];
				LocalDateTime data = LocalDateTime.parse(partes[1], FORMATO_DATA);
				double valorTotal = Double.parseDouble(partes[2]);

				Cliente cliente = null;
				for (Cliente c : clientes) {
					if (c.getCpf().equals(cpfCliente)) {
						cliente = c;
						break;
					}
				}

				if (cliente != null) {
					Pedido pedido = new Pedido(cliente);
					pedido.setDataHora(data);
					pedido.setValorTotal(valorTotal);
					pedidos.add(pedido);
				}
			}
		} catch (IOException e) {
			System.out.println("Erro ao carregar pedidos: " + e.getMessage());
		}
		return pedidos;
	}

	public void salvarReposicoes(ArrayList<Reposicao> reposicoes, String arquivo) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(arquivo))) {
			for (Reposicao r : reposicoes) {
				String linha = r.getFornecedor() + "," + r.getData().format(FORMATO_DATA);
				writer.write(linha);
				writer.newLine();
			}
		} catch (IOException e) {
			System.out.println("Erro ao salvar reposições: " + e.getMessage());
		}
	}

	public ArrayList<Reposicao> carregarReposicoes(String arquivo, ArrayList<ProdutoAbstrato> produtos) {
		ArrayList<Reposicao> reposicoes = new ArrayList<>();
		try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
			String linha;
			while ((linha = reader.readLine()) != null) {
				String[] partes = linha.split(",");
				String fornecedor = partes[0];
				LocalDateTime data = LocalDateTime.parse(partes[1], FORMATO_DATA);

				Reposicao r = new Reposicao(fornecedor);
				r.setData(data);
				reposicoes.add(r);
			}
		} catch (IOException e) {
			System.out.println("Erro ao carregar reposições: " + e.getMessage());
		}
		return reposicoes;
	}
}
