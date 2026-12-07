package store;

public class Principal {

	public static void main(String[] args) {
		System.out.println("Bem-vindo ao Sistema de Gestão da Pixel Store!");

		Gerenciador gerenciador = new Gerenciador();
		gerenciador.menu();
	}
}
