package actividad2;
public class PushNotificacion implements Notificacion {
	@Override
	public void enviar(String mensaje) {
		System.out.printf("Push: %s",mensaje);
	}
}