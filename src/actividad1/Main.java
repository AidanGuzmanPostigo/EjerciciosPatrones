package actividad1;
public class Main {
	public void exercise1Main() {
		ServicioPedidos sp = new ServicioPedidos();
		ServicioUsuarios su = new ServicioUsuarios();
		Logger logger = Logger.getInstance();
		su.execute();
		sp.execute();
		logger.mostrarLogs();
	}
	public static void main(String[] args) {
		new Main().exercise1Main();
	}
}