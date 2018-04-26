package utilities;


import configure.Configure;
import objetos.Etiqueta;
import objetos.Preparados;


public class Interpreter {

	private String code;
	private Etiqueta etiqueta;
	private String caracter = "|" ;

	public Interpreter() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Interpreter(String code) {
		super();
		this.code = code;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}
	
	public String interpretingQRcode(String readed){

		String resultado ="";
		
		int finalcount0 = readed.length();
		int finalcount1 = readed.length();
		int finalcount2 = readed.length();
		int finalcount3 = readed.length();
		int finalcount4 = readed.length();
		int finalcount5 = readed.length();
		int finalcount6 = readed.length();
		int finalcount7 = readed.length();
		int finalcount8 = readed.length();
		int finalcount9 = readed.length();
		int finalcount10 = readed.length();
		int finalcount11 = readed.length();
		int finalcount12 = readed.length();
		
		String cod_pais="";
		String cod_postal="";
		String cod_cliente="";
		String tlf="";
		String discapacidad="";
		String cod_pedido="";
		String num_bultos="";
		String num_bulto1="";
		String num_bulto2="";
		String num_bulto3="";
		String num_bulto4="";
		String num_bulto5="";
		String num_bulto6="";
		
		etiqueta = new Etiqueta();
				
		
		// PRIMERO LEEMOS TODAS LAS PARTES DE LA ETIQUETA Y LAS CONVERTIMOS EN ETIQUETA

		for (int i = 0; i < finalcount0 ;i++ ){
		
			String ch = Character.toString(readed.charAt(i));
			
			if (!ch.equals(caracter)){
					
				cod_pais = cod_pais + ch;
				
			}else{

				finalcount0 = i +1;
				etiqueta.setCod_pais(cod_pais);			
				System.out.println("Código de país: " + cod_pais);
				
				
			}
		}
			
		for (int i = finalcount0; i < finalcount1 ;i++ ){
			
			String ch = Character.toString(readed.charAt(i));
			
			if (!ch.equals(caracter)){
					
				cod_postal = cod_postal + ch;
				
			}else{

				finalcount1 = i+1;
				etiqueta.setCod_postal(cod_postal);		
				System.out.println("Código postal: " + cod_postal);
							
			}
		}
		
		for (int i = finalcount1; i < finalcount2 ;i++ ){
			
			String ch = Character.toString(readed.charAt(i));
			
			if (!ch.equals(caracter)){
					
				cod_cliente = cod_cliente + ch;
				
			}else{

				finalcount2 = i+1;
				etiqueta.setCod_cliente(cod_cliente);		
				System.out.println("Código de cliente: " + cod_cliente);
							
			}
		}
		
		for (int i = finalcount2; i < finalcount3 ;i++ ){
			
			String ch = Character.toString(readed.charAt(i));
			
			if (!ch.equals(caracter)){
					
				tlf = tlf + ch;
				
			}else{

				finalcount3 = i+1;
				etiqueta.setTlf_cliente(tlf);			
				System.out.println("Teléfono: " + tlf);
							
			}
		
		}
		
		for (int i = finalcount3; i < finalcount4 ;i++ ){
			
			String ch = Character.toString(readed.charAt(i));
			
			if (!ch.equals(caracter)){
					
				discapacidad = discapacidad + ch;
				
			}else{

				finalcount4 = i+1;
				etiqueta.setDiscapacidad(discapacidad);		
				System.out.println("Discapacidad: " + discapacidad);
							
			}
		
		}
		
		for (int i = finalcount4; i < finalcount5 ;i++ ){
			
			String ch = Character.toString(readed.charAt(i));
			
			if (!ch.equals(caracter)){
					
				cod_pedido = cod_pedido + ch;
				
			}else{

				finalcount5 = i+1;
			//	etiqueta.setCod_pedido(validaPedido(cod_pedido)); // Validamos aquí el pedido para que sea de al menos 9 dígitos completando con ceros		
				etiqueta.setCod_pedido(cod_pedido); // Eliminamos la validación porque los pedidos son de más de 9 dígitos ya
				System.out.println("Pedido: " + cod_pedido);
							
			}
		
		}
		
		for (int i = finalcount5; i < finalcount6 ;i++ ){
			
			String ch = Character.toString(readed.charAt(i));
			
			if (!ch.equals(caracter)){
					
				num_bultos = num_bultos + ch;
				
			}else{

				finalcount6 = i+1;
				etiqueta.setNum_bultos(num_bultos);		
				System.out.println("Número de bultos: " + num_bultos);
							
			}
		}
		
		for (int i = finalcount6; i < finalcount7 ;i++ ){
			
			String ch = Character.toString(readed.charAt(i));
			
			if (!ch.equals(caracter)){
					
				num_bulto1 = num_bulto1 + ch;
				
			}else{

				finalcount7 = i+1;
				etiqueta.setNum_bulto1(num_bulto1);		
				System.out.println("Número de bultos 1: " + num_bulto1);
							
			}
		}
		
		for (int i = finalcount7; i < finalcount8 ;i++ ){
			
			String ch = Character.toString(readed.charAt(i));
			
			if (!ch.equals(caracter)){
					
				num_bulto2 = num_bulto2 + ch;
				
			}else{

				finalcount8 = i+1;
				etiqueta.setNum_bulto2(num_bulto2);		
				System.out.println("Número de bultos 2: " + num_bulto2);
							
			}
		}
		
		for (int i = finalcount8; i < finalcount9 ;i++ ){
			
			String ch = Character.toString(readed.charAt(i));
			
			if (!ch.equals(caracter)){
					
				num_bulto3 = num_bulto3 + ch;
				
			}else{

				finalcount9 = i+1;
				etiqueta.setNum_bulto3(num_bulto3);		
				System.out.println("Número de bultos 3: " + num_bulto3);
							
			}
		}
		
		for (int i = finalcount9; i < finalcount10 ;i++ ){
			
			String ch = Character.toString(readed.charAt(i));
			
			if (!ch.equals(caracter)){
					
				num_bulto4 = num_bulto4 + ch;
				
			}else{

				finalcount10 = i+1;
				etiqueta.setNum_bulto4(num_bulto4);		
				System.out.println("Número de bultos 4: " + num_bulto4);
							
			}
		}
		
		for (int i = finalcount10; i < finalcount11 ;i++ ){
			
			String ch = Character.toString(readed.charAt(i));
			
			if (!ch.equals(caracter)){
					
				num_bulto5 = num_bulto5 + ch;
				
			}else{

				finalcount11 = i+1;
				etiqueta.setNum_bulto5(num_bulto5);		
				System.out.println("Número de bultos 5: " + num_bulto5);
							
			}
		}
		
		for (int i = finalcount11; i < finalcount12 ;i++ ){
			
			String ch = Character.toString(readed.charAt(i));
			
			if (!ch.equals(caracter)){
					
				num_bulto6 = num_bulto6 + ch;
				
			}else{

				finalcount12 = i+1;
				etiqueta.setNum_bulto6(num_bulto6);		
				System.out.println("Número de bultos 6: " + num_bulto6);
							
			}
		}
				
		int b1 = 0; int b2 = 0; int b3 = 0; int b4 = 0; int b5 = 0; int b6 = 0;
						
		b1 = ((Character.getNumericValue(etiqueta.getNum_bulto1().charAt(0)))*10) + (Character.getNumericValue(etiqueta.getNum_bulto1().charAt(1)));
					
			if (b1 > 0){				
					
				String volumen = "pequeño";
				String clase = "seco";
				String pedido = etiqueta.getCod_pedido();
				String bulto = etiqueta.getNum_bulto1();

				try {
					resultado = new SelectArmario(volumen,clase).consultSQLPreparados(pedido,bulto);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
					
		b2 = ((Character.getNumericValue(etiqueta.getNum_bulto2().charAt(0)))*10) + (Character.getNumericValue(etiqueta.getNum_bulto2().charAt(1)));
		
			if (b2 > 0){				
			
				String volumen = "mediano";
				String clase = "seco";
				String pedido = etiqueta.getCod_pedido();
				String bulto = etiqueta.getNum_bulto2();

				try {
					resultado = new SelectArmario(volumen,clase).consultSQLPreparados(pedido,bulto);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
			}
					
		b3 = ((Character.getNumericValue(etiqueta.getNum_bulto3().charAt(0)))*10) + (Character.getNumericValue(etiqueta.getNum_bulto3().charAt(1)));
						
			if (b3 > 0){				
			
				String volumen = "grande";
				String clase = "seco";
				String pedido = etiqueta.getCod_pedido();
				String bulto = etiqueta.getNum_bulto3();

				try {
					resultado = new SelectArmario(volumen,clase).consultSQLPreparados(pedido,bulto);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		
			}
						
		b4 = ((Character.getNumericValue(etiqueta.getNum_bulto4().charAt(0)))*10) + (Character.getNumericValue(etiqueta.getNum_bulto4().charAt(1)));
						
			if (b4 > 0){				
			
				String volumen = "mediano";
				String clase = "frio";
				String pedido = etiqueta.getCod_pedido();
				String bulto = etiqueta.getNum_bulto4();

				try {
					resultado = new SelectArmario(volumen,clase).consultSQLPreparados(pedido,bulto);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		
			}
						
		b5 = ((Character.getNumericValue(etiqueta.getNum_bulto5().charAt(0)))*10) + (Character.getNumericValue(etiqueta.getNum_bulto5().charAt(1)));
						
			if (b5 > 0){				
			
				String volumen = "grande";
				String clase = "congelado";
				String pedido = etiqueta.getCod_pedido();
				String bulto = etiqueta.getNum_bulto5();

				try {
					resultado = new SelectArmario(volumen,clase).consultSQLPreparados(pedido,bulto);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		
			}
			
		b6 = ((Character.getNumericValue(etiqueta.getNum_bulto6().charAt(0)))*10) + (Character.getNumericValue(etiqueta.getNum_bulto6().charAt(1)));
			
			if (b6 > 0){				
			
				String volumen = "mini";
				String clase = "seco";
				String pedido = etiqueta.getCod_pedido();
				String bulto = etiqueta.getNum_bulto6();

				try {
					resultado = new SelectArmario(volumen,clase).consultSQLPreparados(pedido,bulto);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		
			}
			
			return resultado;		
		}	

	
	public Preparados getPreparado (){
		
		Preparados value = new Preparados();
		
		int b1 = 0; int b2 = 0; int b3 = 0; int b4 = 0; int b5 = 0; int b6 = 0;
		
		b1 = ((Character.getNumericValue(etiqueta.getNum_bulto1().charAt(0)))*10) + (Character.getNumericValue(etiqueta.getNum_bulto1().charAt(1)));
		
		if (b1 > 0){				
			
			Preparados preparado = new Preparados();
			preparado.setId_pedido(etiqueta.getCod_pedido());		
			preparado.setId_bulto(etiqueta.getNum_bulto1());	
			preparado.setCod_cliente(etiqueta.getTlf_cliente());
			preparado.setCod_pais(etiqueta.getCod_pais());
			preparado.setCod_ubicacion(etiqueta.getCod_postal());
			preparado.setVolumen("pequeño");
			preparado.setClase("seco");
			preparado.setEstado("preparado");
			preparado.setLibre("pre");
			try {
				preparado.setNumero_armario(new SelectArmario("pequeño","seco").consultSQLPreparados(etiqueta.getCod_pedido(),etiqueta.getNum_bulto1()));
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			value = preparado;
			
		}
				
	b2 = ((Character.getNumericValue(etiqueta.getNum_bulto2().charAt(0)))*10) + (Character.getNumericValue(etiqueta.getNum_bulto2().charAt(1)));
	
		if (b2 > 0){				
		
			Preparados preparado = new Preparados();
			preparado.setId_pedido(etiqueta.getCod_pedido());		
			preparado.setId_bulto(etiqueta.getNum_bulto2());	
			preparado.setCod_cliente(etiqueta.getTlf_cliente());
			preparado.setCod_pais(etiqueta.getCod_pais());
			preparado.setCod_ubicacion(etiqueta.getCod_postal());
			preparado.setVolumen("mediano");
			preparado.setClase("seco");
			preparado.setEstado("preparado");
			preparado.setLibre("pre");
			try {
				preparado.setNumero_armario(new SelectArmario("mediano","seco").consultSQLPreparados(etiqueta.getCod_pedido(),etiqueta.getNum_bulto2()));
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			value = preparado;
		
		}
				
	b3 = ((Character.getNumericValue(etiqueta.getNum_bulto3().charAt(0)))*10) + (Character.getNumericValue(etiqueta.getNum_bulto3().charAt(1)));
					
		if (b3 > 0){			
				
				Preparados preparado = new Preparados();
				preparado.setId_pedido(etiqueta.getCod_pedido());		
				preparado.setId_bulto(etiqueta.getNum_bulto3());	
				preparado.setCod_cliente(etiqueta.getTlf_cliente());
				preparado.setCod_pais(etiqueta.getCod_pais());
				preparado.setCod_ubicacion(etiqueta.getCod_postal());
				preparado.setVolumen("grande");
				preparado.setClase("seco");
				preparado.setEstado("preparado");
				preparado.setLibre("pre");
				try {
					preparado.setNumero_armario(new SelectArmario("grande","seco").consultSQLPreparados(etiqueta.getCod_pedido(),etiqueta.getNum_bulto3()));
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				value = preparado;
	
		}
					
	b4 = ((Character.getNumericValue(etiqueta.getNum_bulto4().charAt(0)))*10) + (Character.getNumericValue(etiqueta.getNum_bulto4().charAt(1)));
					
		if (b4 > 0){			
				
				Preparados preparado = new Preparados();
				preparado.setId_pedido(etiqueta.getCod_pedido());		
				preparado.setId_bulto(etiqueta.getNum_bulto4());	
				preparado.setCod_cliente(etiqueta.getTlf_cliente());
				preparado.setCod_pais(etiqueta.getCod_pais());
				preparado.setCod_ubicacion(etiqueta.getCod_postal());
				preparado.setVolumen("mediano");
				preparado.setClase("frio");
				preparado.setEstado("preparado");
				preparado.setLibre("pre");
				try {
					preparado.setNumero_armario(new SelectArmario("mediano","frio").consultSQLPreparados(etiqueta.getCod_pedido(),etiqueta.getNum_bulto4()));
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				value = preparado;
		}
					
	b5 = ((Character.getNumericValue(etiqueta.getNum_bulto5().charAt(0)))*10) + (Character.getNumericValue(etiqueta.getNum_bulto5().charAt(1)));
					
		if (b5 > 0){				
		
			Preparados preparado = new Preparados();
			preparado.setId_pedido(etiqueta.getCod_pedido());		
			preparado.setId_bulto(etiqueta.getNum_bulto5());	
			preparado.setCod_cliente(etiqueta.getTlf_cliente());
			preparado.setCod_pais(etiqueta.getCod_pais());
			preparado.setCod_ubicacion(etiqueta.getCod_postal());
			preparado.setVolumen("grande");
			preparado.setClase("congelado");
			preparado.setEstado("preparado");
			preparado.setLibre("pre");
			try {
				preparado.setNumero_armario(new SelectArmario("grande","congelado").consultSQLPreparados(etiqueta.getCod_pedido(),etiqueta.getNum_bulto5())); //aqui debe meter el pedido también para no insertar bultos iguales de pedidos diferentes
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			value = preparado;
		}	
		
	b6 = ((Character.getNumericValue(etiqueta.getNum_bulto6().charAt(0)))*10) + (Character.getNumericValue(etiqueta.getNum_bulto6().charAt(1)));
		
		if (b6 > 0){				
		
			Preparados preparado = new Preparados();
			preparado.setId_pedido(etiqueta.getCod_pedido());		
			preparado.setId_bulto(etiqueta.getNum_bulto6());	
			preparado.setCod_cliente(etiqueta.getTlf_cliente());
			preparado.setCod_pais(etiqueta.getCod_pais());
			preparado.setCod_ubicacion(etiqueta.getCod_postal());
			preparado.setVolumen("mini");
			preparado.setClase("seco");
			preparado.setEstado("preparado");
			preparado.setLibre("pre");
			
			try {
				preparado.setNumero_armario(new SelectArmario("mini","seco").consultSQLPreparados(etiqueta.getCod_pedido(),etiqueta.getNum_bulto6())); //aqui debe meter el pedido también para no insertar bultos iguales de pedidos diferentes
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			value = preparado;
		}
	
		return value;		
	}	

/**	No se está usando en la calse Operador que es desde la que se llama

	public String getNUmBultos(){
		
		return etiqueta.getNum_bultos();
		
	}
	
	
**/	
	
	public String validaPedido (String id_pedido){
		
		String pedido = "";
		
		/*
		 * Se valida el número de pedido para que sea de 9 dígitos completando con 0
		 */
		
			int pedido_length = id_pedido.length();

			if (pedido_length < Configure.max_digitos_cod_pedido){
				
				String ceros = "";
								
				for (int i = 0; i < Configure.max_digitos_cod_pedido - pedido_length; i++){
					
					ceros = ceros + "0";
					
				}
				
				pedido = ceros + id_pedido;
								
			}
			
		/*
		 * ----------------------------------------------------------------------------------	
		 */
						
			return pedido;		
		
	}

}
	

