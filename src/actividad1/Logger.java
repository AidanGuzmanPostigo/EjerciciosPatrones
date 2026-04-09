package actividad1;
import java.util.ArrayList;
import java.util.List;
public class Logger {
	private static Logger instance;
	private List<String> logs;
	private Logger() {
		logs = new ArrayList<>();
	}
	public static Logger getInstance() {
		if (instance == null) {
			instance =  new Logger();
		} 
		return instance;
	}
	void registrar (String mensaje) {
		logs.add(mensaje);
	}
	void mostrarLogs() {
		logs.forEach(System.out::println);
	}
}
