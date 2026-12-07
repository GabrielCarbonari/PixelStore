package store;
import java.util.ArrayList;

public class Cliente {
	private String nome;
	private String cpf;
	private String telefone;
	private ArrayList<Pedido> historicoCompras;

	public Cliente(String nome, String cpf, String telefone) {
		this.nome = nome;
		this.cpf = cpf;
		this.telefone = telefone;
		this.historicoCompras = new ArrayList<>();
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public ArrayList<Pedido> getHistoricoCompras() {
		return historicoCompras;
	}

	public void adicionarCompra(Pedido pedido) {
		historicoCompras.add(pedido);
	}

	public void mostrarCliente() {
		System.out.println("Nome: " + nome);
		System.out.println("CPF: " + cpf);
		System.out.println("Telefone: " + telefone);
		System.out.println("Total de compras: " + historicoCompras.size());
	}
}
