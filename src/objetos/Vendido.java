package objetos;

public class Vendido {

	private String pedido;
	private String cliente;
	private String volumen;
	private String clase;
	private String fecha;
	
	
	public Vendido() {
		// TODO Auto-generated constructor stub
		super();
	
	}


	public Vendido(String pedido, String cliente, String volumen,
			String clase, String fecha) {
		super();
		this.pedido = pedido;
		this.cliente = cliente;
		this.volumen = volumen;
		this.clase = clase;
		this.fecha = fecha;
	}


	public String getPedido() {
		return pedido;
	}


	public void setPedido(String pedido) {
		this.pedido = pedido;
	}


	public String getCliente() {
		return cliente;
	}


	public void setCliente(String cliente) {
		this.cliente = cliente;
	}


	public String getVolumen() {
		return volumen;
	}


	public void setVolumen(String volumen) {
		this.volumen = volumen;
	}


	public String getClase() {
		return clase;
	}


	public void setClase(String clase) {
		this.clase = clase;
	}


	public String getFecha() {
		return fecha;
	}


	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	
	@Override
	public String toString(){
		
		return "PEDIDO: " + pedido + " CLIENTE: " + cliente + " FECHA: " + fecha;
			
	}

}
