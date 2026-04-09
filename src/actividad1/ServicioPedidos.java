package actividad1;
public class ServicioPedidos {
	public void execute() {
		Logger instance = Logger.getInstance();
		instance.registrar("[INFO] Pedido creado");
		instance.registrar("[INFO] Pedido enviado");
	}
}