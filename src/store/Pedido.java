package store;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Pedido {
	private Cliente cliente;
	private ArrayList<ItemPedido> itens;
	private LocalDateTime dataHora;
	private double valorTotal;
	private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

	public Pedido(Cliente cliente) {
		this.cliente = cliente;
		this.itens = new ArrayList<>();
		this.valorTotal = 0;
		this.dataHora = LocalDateTime.now();
	}

	public void adicionarItem(ProdutoAbstrato p, int qtd) {
		ItemPedido item = new ItemPedido(p, qtd);
		itens.add(item);
	}

	public void calcularTotal() {
		valorTotal = 0;
		for (ItemPedido item : itens) {
			valorTotal = valorTotal + item.calcularSubtotal();
		}
	}

	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}

	public LocalDateTime getDataHora() {
		return dataHora;
	}

	public double getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(double valorTotal) {
		this.valorTotal = valorTotal;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public ArrayList<ItemPedido> getItens() {
		return itens;
	}

	public String calcularTempoDesdeVenda() {
		long dias = ChronoUnit.DAYS.between(dataHora, LocalDateTime.now());
		long horas = ChronoUnit.HOURS.between(dataHora, LocalDateTime.now()) % 24;
		long minutos = ChronoUnit.MINUTES.between(dataHora, LocalDateTime.now()) % 60;
		return dias + " dias, " + horas + " horas, " + minutos + " minutos";
	}

	public void mostrarPedido() {
		System.out.println("=== PEDIDO ===");
		System.out.println("Cliente: " + cliente.getNome());
		System.out.println("CPF: " + cliente.getCpf());
		System.out.println("Data/Hora: " + dataHora.format(FORMATO_DATA));
		System.out.println("Itens:");
		for (ItemPedido item : itens) {
			item.mostrarItem();
		}
		System.out.println("Valor Total: R$ " + valorTotal);
		System.out.println("Tempo desde a venda: " + calcularTempoDesdeVenda());
		System.out.println("==============");
	}
}
