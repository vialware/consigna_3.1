package objetos;

public class Pedido {
	
	public static String accion = "";
	public static String pedido = "";
	public static String user = "";
	
	private int id;
	private String id_pedido;
	private String id_bulto;
	private String cod_pais;
	private String cod_ubicacion;
	private String cod_cliente;
	private String volumen;
	private String clase;
	private String numero_armario;
	private String estado;
	private String libre;
		
	
	public Pedido() {
		super();
		// TODO Auto-generated constructor stub
	}

	public  Pedido (int id, String id_pedido, String id_bulto, String cod_pais, String cod_ubicacion, String cod_cliente, String volumen, 
			String clase, String numero_armario, String estado, String libre){
		
		super();
		
		this.setId(id);
		this.setId_pedido(id_pedido);
		this.setId_bulto(id_bulto);
		this.setCod_pais(cod_pais);
		this.setCod_ubicacion(cod_ubicacion);
		this.setCod_cliente(cod_cliente);
		this.setVolumen(volumen);
		this.setClase(clase);
		this.setNumero_armario(numero_armario);
		this.setEstado(estado);
		this.setLibre(libre);
		
	}	
	
	public Pedido (String id_pedido, String id_bulto){
		
		this.setId_pedido(id_pedido);
		this.setId_bulto(id_bulto);
		
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getId_pedido() {
		return id_pedido;
	}

	public void setId_pedido(String id_pedido) {
		this.id_pedido = id_pedido;
	}

	public String getId_bulto() {
		return id_bulto;
	}

	public void setId_bulto(String id_bulto) {
		this.id_bulto = id_bulto;
	}

	public String getCod_pais() {
		return cod_pais;
	}

	public void setCod_pais(String cod_pais) {
		this.cod_pais = cod_pais;
	}

	public String getCod_ubicacion() {
		return cod_ubicacion;
	}

	public void setCod_ubicacion(String cod_ubicacion) {
		this.cod_ubicacion = cod_ubicacion;
	}

	public String getCod_cliente() {
		return cod_cliente;
	}

	public void setCod_cliente(String cod_cliente) {
		this.cod_cliente = cod_cliente;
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

	public String getNumero_armario() {
		return numero_armario;
	}

	public void setNumero_armario(String numero_armario) {
		this.numero_armario = numero_armario;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getLibre() {
		return libre;
	}

	public void setLibre(String libre) {
		this.libre = libre;
	}
	

}
