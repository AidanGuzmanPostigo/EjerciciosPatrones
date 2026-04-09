package actividad2;
import java.util.Scanner;
public class Main {
	public void exercise2Main() {
		Scanner sc = new Scanner(System.in);
		NotificacionFactory nf = new NotificacionFactory();
		Notificacion n;
		System.out.println(String.format("Elige el tipo de notificación:\nEmail\nPush\nSms"));
		n = nf.crearNotificacion(sc.nextLine());
		n.enviar("Mensaje prueba");
		sc.close();
	}
	public static void main(String[] args) {
		new Main().exercise2Main();
	}
}