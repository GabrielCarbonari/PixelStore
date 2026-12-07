package store;

public interface Vendivel {
	boolean verificarDisponibilidade();
	void aplicarDesconto(double percentual);
}
