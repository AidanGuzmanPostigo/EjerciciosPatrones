package actividad2;
public class NotificacionFactory {
	public Notificacion crearNotificacion(String tipo) {
	
		if (tipo.equalsIgnoreCase("Email")) {
			return new EmailNotificacion();
		} else if (tipo.equalsIgnoreCase("Sms")) {
			return new SmsNotificacion();
		} else if (tipo.equalsIgnoreCase("Push")) {
			return new PushNotificacion();
		} else {
			throw new IllegalArgumentException("No has introducido ningún valor válido");
		}
	}
}
