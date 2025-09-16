package objetos;

public class Pedidos {

	public int acumulado;
	public String id_pedido;
	public String id_bulto;
	public String cod_pais;
	public String cod_ubicacion;
	public String cod_cliente;
	public String volumen;
	public String clase;
	public String estado;
	public String fecha;
	public String numero_armario;
	
	public Pedidos (String id_pedido, String cod_cliente) {
		
		super();
		
		this.id_pedido = id_pedido;
		this.cod_cliente = cod_cliente;
			
	}
	
	public Pedidos (String fecha, int acumulado) {
		
		super();
		
		this.fecha = fecha;
		this.acumulado = acumulado;
			
	}
	
	public Pedidos (String id_pedido, String id_bulto, String cod_pais, String cod_ubicacion, String cod_cliente, String volumen, String clase, String estado, String fecha, String numero_armario) {
		
		super();
		
		this.id_pedido = id_pedido;
		this.id_bulto = id_bulto;
		this.cod_pais = cod_pais;
		this.cod_ubicacion = cod_ubicacion;
		this.cod_cliente = cod_cliente;
		this.volumen = volumen;
		this.clase = clase;
		this.estado = estado;
		this.fecha = fecha;
		this.numero_armario = numero_armario;
			
	}

	public String getNumPedido() {
		return id_pedido;
	}

	public void setNumPedido(String id_pedido) {
		this.id_pedido = id_pedido;
	}

	public String getCodCliente() {
		return cod_cliente;
	}

	public void setCodCliente(String cod_cliente) {
		this.cod_cliente = cod_cliente;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public int getAcumulado() {
		return acumulado;
	}

	public void setAcumulado(int acumulado) {
		this.acumulado = acumulado;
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

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getNumero_armario() {
		return numero_armario;
	}

	public void setNumero_armario(String numero_armario) {
		this.numero_armario = numero_armario;
	}
	
	

}