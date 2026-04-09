package actividad3;
public class Main {
	public void exercise3Main() {
		Pedido p = new Pedido.Builder("Cliente 1", "Dirección 1").build();
		System.out.println(p);
		Pedido p2 = new Pedido.Builder("Cliente 1", "Dirección 1").setTelefono(11111111).setEmail("a@g.es").setObservaciones("Observación cualquiera").build();
		System.out.println(p2);
	}
	public static void main(String[] args) {
		new Main().exercise3Main();
	}

}
