package actividad1;
public class ServicioUsuarios {	
	public void execute() {
		Logger instance = Logger.getInstance();
		instance.registrar("[INFO] Usuario creado");
		instance.registrar("[INFO] Usuario eliminado");
	}
}