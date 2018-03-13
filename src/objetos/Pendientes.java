package objetos;

public class Pendientes {

	private String pedido;
	private String bulto;
	private String volumen;
	private String clase;
	private String armario;
	
	
	public Pendientes() {
		// TODO Auto-generated constructor stub
		super();
	
	}

	public Pendientes(String pedido, String bulto, String volumen,
			String clase, String armario) {
		super();
		this.pedido = pedido;
		this.bulto = bulto;
		this.volumen = volumen;
		this.clase = clase;
		this.armario = armario;
	}


	public String getPedido() {
		return pedido;
	}


	public void setPedido(String pedido) {
		this.pedido = pedido;
	}


	public String getBulto() {
		return bulto;
	}


	public void setBulto(String bulto) {
		this.bulto = bulto;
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


	public String getArmario() {
		return armario;
	}


	public void setArmario(String armario) {
		this.armario = armario;
	}
	
	@Override
	public String toString(){
		
		return "Pedido: " + pedido + "   "+ "Bulto: " + bulto + "   "+ "Volumen: " + volumen + "   "+"Clase: " + clase + "   "+"Armario: " + armario; 
			
	}

}
