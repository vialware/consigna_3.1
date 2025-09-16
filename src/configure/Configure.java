package configure;


import javax.swing.JFrame;

public class Configure extends JFrame{

	private static final long serialVersionUID = 1L;
	
	/*
	 * PAR�METROS GENERALES
	 */
	
	public static String estacion="";
	public static String consigna_config="";
	public static String consigna_state="";
	public static String serverPost_write_state_CONSIGNA="";
	public static int counter_identificacion = 0;
	public static int counter_tutorial = 0;
	public static int counter_ayuda = 0;
	public static int counter_trabajando = 0;
	public static int counter_maximointentos = 0;
	public static int counter_restart_init = 0;
	public static int counter_restart_final = 0;
	public static int counter_start_retiradacompra = 0; 
	public static int counter_retiradacompra = 0; 
	public static String serverPost_notify_ECOM = ""; 
	public static String serverPost_writestate_SED= ""; 
	public static String serverPost_writestate_SMS_Server = ""; 
	public static String CONNECT_DATABASE = "";
	public static String DATABASE = "";
	public static String USER_DATABASE = "";
	public static String PASS_DATABASE = "";
	public static String CONNECT_DATABASE_LOGS = "";
	public static String DATABASE_LOGS = "";
	public static String USER_DATABASE_LOGS = "";
	public static String PASS_DATABASE_LOGS = "";
	public static String reinicio = "";
	public static String consigna = "";
	public static String serverPost_writestate_SMS_Server_virtual = "";
	public static String texto_devolucion = "";
	
	
	/*
	 * Idioma cargado por defecto/castellano por defecto
	 */
	
	public static String selected_language = "castellano";
	
	
	
	/*
	 * 		ESTO SE A�ADE NUEVO:
	 * 
	 * 			- CAPTURA EL VALOR DE PUERTA QUE TIENE CADA PLACA/PUERTO
	 * 			- SOLO EST� PREPARADO PARA 70 PUERTAS / 5 PLACAS
	 * 	 		- LAS CARACTER�STICAS DE CADA PUERTA EST�N EN LA BASE DE DATOS
	 
	 * ---------------------------------------------------------------------------------------------------------------------------
	 */
	
    public static String 
	
	port_1="",port_2="",port_3="",port_4="",port_5="",port_6="",port_7="",port_8="",port_9="",port_10="",port_11="",port_12="",port_13="",port_14="",
						
	port_15="",port_16="",port_17="",port_18="",port_19="",port_20="",port_21="",port_22="",port_23="",port_24="",port_25="",port_26="",port_27="",port_28="",
	
	port_29="",port_30="",port_31="",port_32="",port_33="",port_34="",port_35="",port_36="",port_37="",port_38="",port_39="",port_40="",port_41="",port_42="",
						
	port_43="",port_44="",port_45="",port_46="",port_47="",port_48="",port_49="",port_50="",port_51="",port_52="",port_53="",port_54="",port_55="",port_56="",
						
	port_57="",port_58="",port_59="",port_60="",port_61="",port_62="",port_63="",port_64="",port_65="",port_66="",port_67="",port_68="",port_69="",port_70="";
    

    /*
	 * ---------------------------------------------------------------------------------------------------------------------------
	 */
	
    
    public static String 
	
	slot_1="",slot_2="",slot_3="",slot_4="",slot_5="",slot_6="",slot_7="",slot_8="",slot_9="",slot_10="",slot_11="",slot_12="",slot_13="",slot_14="",
						
	slot_15="",slot_16="",slot_17="",slot_18="",slot_19="",slot_20="",slot_21="",slot_22="",slot_23="",slot_24="",slot_25="",slot_26="",slot_27="",slot_28="",
	
	slot_29="",slot_30="",slot_31="",slot_32="",slot_33="",slot_34="",slot_35="",slot_36="",slot_37="",slot_38="",slot_39="",slot_40="",slot_41="",slot_42="",
						
	slot_43="",slot_44="",slot_45="",slot_46="",slot_47="",slot_48="",slot_49="",slot_50="",slot_51="",slot_52="",slot_53="",slot_54="",slot_55="",slot_56="",
						
	slot_57="",slot_58="",slot_59="",slot_60="",slot_61="",slot_62="",slot_63="",slot_64="",slot_65="",slot_66="",slot_67="",slot_68="",slot_69="",slot_70="";
	

	
	
	public static String estado_scanner = "no";
	
	
	/*
	 * Par�metros de v�deo
	 */
	
	public static String video_direction  = "";//"file:/C://Program Files//consigna_3.0//resources//video.mpg";
	
	
	public static int weigth_aplicacion = 0;
	
	public static int height_aplicacion = 0;
	
	
	public static int weight_simple_screen = 0;
	
	public static int height_simple_screen = 0;
	
			
	public static int weight_double_screen = 0;
	
	public static int height_double_screen = 0;
	
	
	public static int screen_position_weight = 0;
	
	public static int screen_position_height = 0;
	
	
	/*
	 * Tiempo de duraci�n v�deo
	 */
	
	public static int video_time = 0;
	
	
	/*
	 * Pantalla se doble:
	 */
	
	public static String double_screen = "";
	
	
	/*
	 * Par�metros servicios externos (Pendiente de parametrizar)
	 */
	
	public static int max_digitos_cod_pedido = 9;
	
	public static int desfase_hora = 0;
	
	public static String formato_fecha = "YYYY/MM/dd HH:mm:ss";
	

}
