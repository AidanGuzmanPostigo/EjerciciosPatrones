package actividad3;
public class Pedido {
	private String cliente;
	private String direccion;
	private int telefono = -1;
	private String email;
	private String observaciones;
	private Pedido(Builder builder) {
		cliente = builder.cliente;
		direccion = builder.direccion;
		telefono = builder.telefono;
		email = builder.email;
		observaciones = builder.observaciones;
	}
	public static class Builder {
		private String cliente;
		private String direccion;
		private int telefono;
		private String email;
		private String observaciones;
		
		public Builder(String cliente, String direccion) {
			this.cliente = cliente;
			this.direccion = direccion;
		}
		public Builder setTelefono(int telefono) {
			this.telefono = telefono;
			return this;
		}
		public Builder setEmail(String email) {
			this.email = email;
			return this;
		}
		public Builder setObservaciones(String observaciones) {
			this.observaciones = observaciones;
			return this;
		}
		public Pedido build() {
			return new Pedido(this);
		}
	}
	@Override
	public String toString() {
		return String.format("cliente: %s, dirección: %s %s %s %s\n",cliente, direccion, telefono==-1?"":String.format("telefono: %s", telefono), email.isEmpty()?"":String.format("email: %s", email), observaciones.isEmpty()?"":String.format("observaciones: %s", observaciones));
	}
}