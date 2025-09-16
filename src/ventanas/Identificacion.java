package ventanas;

import java.awt.BorderLayout;

import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.Timer;
import javax.swing.JLabel;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Color;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.SwingConstants;
import javax.swing.SwingWorker;
import javax.swing.border.LineBorder;

import configure.Configure;
import configure.Idioma;
import excepciones.Ayuda;
import excepciones.MaxIntentos;
import excepciones.PedidoRetirado;
import excepciones.Trabajando;
import objetos.Pedido;
import utilities.CompruebaPedidoExiste;
import utilities.CompruebaVirtualExiste;
import ventanas.Operador;
import ventanas.Retirada;
import javax.swing.JTextPane;

import java.awt.SystemColor;

import logs.CreateLogSucces;

public class Identificacion extends JDialog  {
	
	// NUEVAS VARIABLES
	
	private static final long serialVersionUID = 1L;
		
	private SwingWorker<Void, Void> sw;
	private static int PASSWORD_CONT=0;
	private static int USER_CONT=0;
	
	private JTextPane grupo1_telefono;
	private JTextPane grupo2_telefono;
	private JTextPane grupo3_telefono;
	private JTextPane grupo1_pin;
//	private JPasswordField grupo1_pin;
	private JLabel text_info;
	
	private ArrayList<String> telefono = new ArrayList<>();
	private ArrayList<String> pin = new ArrayList<>();
	
	private static JLabel key_borrar; 
	private static JLabel lb_CodigoDeApertura;
	private static JLabel lb_CodigoDeApertura_dark;
	
	private JLabel key_validar;
	private JLabel key_validarDark;
	
	private JPanel panel_pin;
	private JPanel panel_telado;
	private JPanel panel_telefono;
	private JPanel panel_keyBorrar;
	private JPanel panel_codigoApertura;
	
	
	public static counter ct;
	
	private static int count = Configure.counter_identificacion;
	
	public static boolean doit = false;
	
	
	public static MouseAdapter listener;
	
	
	/**
	 * Launch the application.
	 */
	
	public static void main(String[] args) {
		
		try {
			Identificacion dialog = new Identificacion();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}	
	}
	
	/**
	 * Create the dialog.
	 */
	
	public Identificacion() {
		
		// Se inicia el contador de inactividad	
		
			ct = new counter();
			ct.execute();
				
		// ------------------------------------	
		
		setUndecorated(true);
		setModal(true);
		BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
		Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(
		cursorImg, new Point(0, 0), "blank cursor");	
		setCursor(blankCursor);
			
	//	getContentPane().setBackground(Color.WHITE);
		setBounds(Configure.screen_position_weight,Configure.screen_position_height,Configure.weigth_aplicacion, Configure.height_aplicacion);
	//	setBounds(0,0,1080,1920);
		
		getContentPane().setLayout(null);
		
		JLabel lb_fondoIdentificacion = new JLabel("");
		lb_fondoIdentificacion.setBounds(0, 0, 1080, 1920);
		getContentPane().add(lb_fondoIdentificacion);
		lb_fondoIdentificacion.setHorizontalAlignment(SwingConstants.CENTER);
		
		if (Pedido.accion.equals("retirar")) {
			
			lb_fondoIdentificacion.setIcon(new ImageIcon(Idioma.identificacion));
			
		}else {
			
			lb_fondoIdentificacion.setIcon(new ImageIcon(Idioma.identificacion_dev));
			
		}
		
		
		panel_telado = new JPanel();
		panel_telado.setBounds(334, 841, 415, 550);
		getContentPane().add(panel_telado);
		panel_telado.setLayout(null);
		
		JLabel k1 = new JLabel("");
		k1.setBounds(11, 11, 115, 113);
		panel_telado.add(k1);
		k1.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("1");
				
			}	
		});
		
		JLabel k2 = new JLabel("");
		k2.setBounds(149, 11, 115, 113);
		panel_telado.add(k2);
		k2.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("2");
				
			}	
		});
		
		JLabel k3 = new JLabel("");
		k3.setBounds(288, 11, 117, 113);
		panel_telado.add(k3);
		k3.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("3");
				
			}	
		});
		
		JLabel k4 = new JLabel("");
		k4.setBounds(11, 150, 115, 113);
		panel_telado.add(k4);
		k4.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("4");
				
			}	
		});
		
		JLabel k5 = new JLabel("");
		k5.setBounds(149, 150, 115, 113);
		panel_telado.add(k5);
		k5.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("5");
				
			}	
		});
		
		JLabel k6 = new JLabel("");
		k6.setBounds(288, 150, 117, 113);
		panel_telado.add(k6);
		k6.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("6");
				
			}	
		});
		
		JLabel k7 = new JLabel("");
		k7.setBounds(11, 287, 115, 113);
		panel_telado.add(k7);
		k7.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("7");
				
			}	
		});
		
		JLabel k8 = new JLabel("");
		k8.setBounds(149, 285, 115, 115);
		panel_telado.add(k8);
		k8.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("8");
				
			}	
		});
		
		JLabel k9 = new JLabel("");
		k9.setBounds(288, 287, 117, 113);
		panel_telado.add(k9);
		k9.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("9");
				
			}	
		});
		
		JLabel k10 = new JLabel("");
		k10.setBounds(149, 423, 115, 116);
		panel_telado.add(k10);
		k10.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("0");
				
			}	
		});
		
			
		panel_telefono = new JPanel();
		panel_telefono.setBounds(62, 582, 463, 100);
		getContentPane().add(panel_telefono);
		panel_telefono.setLayout(null);
			
			grupo1_telefono = new JTextPane();
			grupo1_telefono.setBackground(Color.WHITE);
		//	grupo1_telefono.setBackground(SystemColor.control);
			grupo1_telefono.setEditable(false);
			grupo1_telefono.setFont(new Font("Arial", Font.PLAIN, 46));
			grupo1_telefono.setBounds(20, 15, 120, 70);
			panel_telefono.add(grupo1_telefono);
			
			grupo2_telefono = new JTextPane();
			grupo2_telefono.setBackground(Color.WHITE);
		//	grupo2_telefono.setBackground(SystemColor.control);
			grupo2_telefono.setEditable(false);
			grupo2_telefono.setFont(new Font("Arial", Font.PLAIN, 46));
			grupo2_telefono.setBounds(118, 15, 120, 70);
			panel_telefono.add(grupo2_telefono);
			
			grupo3_telefono = new JTextPane();
			grupo3_telefono.setBackground(Color.WHITE);
		//	grupo3_telefono.setBackground(SystemColor.control);
			grupo3_telefono.setEditable(false);
			grupo3_telefono.setFont(new Font("Arial", Font.PLAIN, 46));
			grupo3_telefono.setBounds(215, 15, 120, 70);
			panel_telefono.add(grupo3_telefono);
		
		
		panel_pin = new JPanel();
		panel_pin.setBackground(new Color(255, 255, 255));
		panel_pin.setBounds(551, 580, 463, 100);
		getContentPane().add(panel_pin);
		panel_pin.setLayout(null);
		
		//	grupo1_pin = new JPasswordField();
			grupo1_pin = new JTextPane();
			grupo1_pin.setEditable(false);
		//	grupo1_pin.setHorizontalAlignment(SwingConstants.CENTER);
		//	grupo1_pin.setBackground(SystemColor.control);
			grupo1_pin.setFont(new Font("Arial", Font.PLAIN, 46));
			grupo1_pin.setBounds(20, 15, 120, 70);
			panel_pin.add(grupo1_pin);
		
		/**
				
		panel_codigoApertura = new JPanel();
		panel_codigoApertura.setBounds(0, 0, 267, 38);
		getContentPane().add(panel_codigoApertura);
		panel_codigoApertura.setBackground(Color.WHITE);
		panel_codigoApertura.setLayout(null);
		
			
			lb_CodigoDeApertura = new JLabel();
			lb_CodigoDeApertura.setIcon(new ImageIcon((Idioma.label_CodigoApertura)));
			lb_CodigoDeApertura.setHorizontalAlignment(SwingConstants.LEFT);
			lb_CodigoDeApertura.setBackground(Color.WHITE);
			lb_CodigoDeApertura.setBounds(0, 0, 267, 38);
			lb_CodigoDeApertura.setVisible(true);
			panel_codigoApertura.add(lb_CodigoDeApertura);
			
			
			lb_CodigoDeApertura_dark = new JLabel();
			lb_CodigoDeApertura_dark.setIcon(new ImageIcon((Idioma.label_CodigoApertura_dark)));
			lb_CodigoDeApertura_dark.setHorizontalAlignment(SwingConstants.LEFT);
			lb_CodigoDeApertura_dark.setBackground(Color.WHITE);
			lb_CodigoDeApertura_dark.setBounds(0, 0, 267, 38);
			lb_CodigoDeApertura_dark.setVisible(false);
			panel_codigoApertura.add(lb_CodigoDeApertura_dark);
		
		**/		
		
		JPanel panel_exit = new JPanel();
		panel_exit.setBounds(345, 1623, 397, 84);
		getContentPane().add(panel_exit);
		panel_exit.setLayout(null);
		
		JLabel label_exit = new JLabel("");
		label_exit.setBounds(0, 0, 397, 84);
		panel_exit.add(label_exit);
		
		label_exit.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {

				ct.cancel(true);	
				closeWindow();
		
			}	
		});
		
		panel_keyBorrar = new JPanel();
		panel_keyBorrar.setBounds(266, 1421, 224, 69);
		getContentPane().add(panel_keyBorrar);
		panel_keyBorrar.setLayout(null);
		
		key_borrar = new JLabel("");
	//	key_borrar.setIcon(new ImageIcon((Idioma.key_borrar)));
		key_borrar.setHorizontalAlignment(SwingConstants.CENTER);
		key_borrar.setBounds(0, 0, 224, 69);
	//	key_borrar.setVisible(false);
		panel_keyBorrar.add(key_borrar);
		
		
	
		JPanel panel_validar = new JPanel();
		panel_validar.setBounds(510, 1421, 316, 69);
		getContentPane().add(panel_validar);
		panel_validar.setLayout(null);
		
		
		key_validarDark = new JLabel("");
		key_validarDark.setBounds(0, 0, 316, 69);
		panel_validar.add(key_validarDark);
	//	key_validarDark.setIcon(new ImageIcon((Idioma.key_validar_dark)));
		key_validarDark.setHorizontalAlignment(SwingConstants.CENTER);
		
		key_validar = new JLabel("");
		key_validar.setBounds(0, 0, 316, 69);
		panel_validar.add(key_validar);
	//	key_validar.setIcon(new ImageIcon((Idioma.key_validar)));
		key_validar.setHorizontalAlignment(SwingConstants.CENTER);
		
		JPanel panel_info = new JPanel();
		panel_info.setBounds(177, 678, 726, 115);
		getContentPane().add(panel_info);
		panel_info.setBackground(Color.WHITE);
		panel_info.setLayout(null);
		
		text_info = new JLabel();
		text_info.setFont(new Font("Arial", Font.PLAIN, 26));
		text_info.setForeground(new Color(105,105,105));
		text_info.setBounds(10, 5, 706, 113);
		text_info.setHorizontalAlignment(SwingConstants.CENTER);
		text_info.setVerticalAlignment(SwingConstants.CENTER);
		panel_info.add(text_info);
		
		JPanel panel_help = new JPanel();
		panel_help.setBounds(455, 1736, 171, 184);
		getContentPane().add(panel_help);
		panel_help.setLayout(null);
		
		JLabel label_help = new JLabel("");
		label_help.setBounds(0, 0, 171, 184);
		label_help.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {

				count = 0;
				Ayuda ay = new Ayuda();	
				ay.setModal(true);
				ay.setVisible(true);
				
			}	
		});
		panel_help.add(label_help);
	
	//	key_validar.setVisible(false);
		
		listener = new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
			
				System.out.println("Validando");
				validarIBG();
				ct.cancel(true);
				
			}	
		};
		
		key_validar.addMouseListener(listener);
		
	//	key_validarDark.setVisible(false);
		
		key_borrar.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {

				text_info.setText("");
				text_info.setIcon(null);
				
				deleteKey();
				
			}	
		});
		
	}
	
	@SuppressWarnings("deprecation")
	public void insertKey(String key){
		
		count = count - 10;
		
		if(telefono.size()==0){
			
		//	key_borrar.setVisible(true);
			
		}
		
		if (telefono.size() == 0 || telefono.size() == 1 || telefono.size() == 2 ){
			
			grupo1_telefono.setText(grupo1_telefono.getText() + key );
			telefono.add(key);
			
		}else{
			
			if (telefono.size() == 3 || telefono.size() == 4 || telefono.size() == 5){
				
				grupo2_telefono.setText(grupo2_telefono.getText() + key );
				telefono.add(key);
				
			}else{
				
				if (telefono.size() == 6 || telefono.size() == 7){
					
					grupo3_telefono.setText(grupo3_telefono.getText() + key );
					telefono.add(key);
					
										
				}else{
					
					if (telefono.size() == 8){

						grupo3_telefono.setText(grupo3_telefono.getText() + key );
						telefono.add(key);
						
					//	lb_CodigoDeApertura_dark.setVisible(true);
					//	lb_CodigoDeApertura.setVisible(false);
						
						panel_pin.setBorder(new LineBorder(new Color(60, 179, 113), 3, true));	
						
						
					}else{
								
						if (telefono.size() == 9 ){
																		
							
							if (pin.size() == 0 || pin.size() == 1 || pin.size() == 2 || pin.size() == 3 ){
								
								grupo1_pin.setText(grupo1_pin.getText() + key );
								pin.add(key);
								
								if (pin.size() == 4){
									
								//	key_validar.setVisible(true);
								//	key_validarDark.setVisible(false);
								
								}
							
							}
							
						}
						
					}
					
				}
				
			}
			
		}			
			
	}
	
	@SuppressWarnings("deprecation")
	public void deleteKey(){
		
		text_info = new JLabel();
		text_info.setIcon(null);
		
		count = 0;
				
		if (pin.size()==4 || pin.size() == 3 || pin.size() == 2 || pin.size() == 1){
						
		//	key_validar.setVisible(false);
		//	key_validarDark.setVisible(true);
			grupo1_pin.setText("");
			pin.remove(pin.size()-1);
			
			for(int i = 0; i < pin.size(); i++){
				
				grupo1_pin.setText(grupo1_pin.getText() + pin.get(i));
				
			}
		
		}else{
			
			if (pin.size() == 0){
							
			//	lb_CodigoDeApertura_dark.setVisible(false);
			//	lb_CodigoDeApertura.setVisible(true);
				
				if (telefono.size() == 9 || telefono.size() == 8 || telefono.size() == 7){

					panel_pin.setBorder(new LineBorder(SystemColor.gray, 1, true));
					
					grupo3_telefono.setText("");
					telefono.remove(telefono.size()-1);
					
					for(int i = 6; i < telefono.size(); i++){
						
						grupo3_telefono.setText(grupo3_telefono.getText() + telefono.get(i));
						
					}
					
				}else{
					
					if (telefono.size() == 6 || telefono.size() == 5 || telefono.size() == 4){
						
						grupo2_telefono.setText("");
						telefono.remove(telefono.size()-1);
						
						for(int i = 3; i < telefono.size(); i++){
							
							grupo2_telefono.setText(grupo2_telefono.getText() + telefono.get(i));
							
						}
					}else{
						
						if (telefono.size() == 3 || telefono.size() == 2){
							
							grupo1_telefono.setText("");
							telefono.remove(telefono.size()-1);
							
							for(int i = 0; i < telefono.size(); i++){
								
								grupo1_telefono.setText(grupo1_telefono.getText() + telefono.get(i));
								
							}
						}else{
							
							if(telefono.size() == 1){
								
							//	key_borrar.setVisible(false);	
								grupo1_telefono.setText("");
								telefono.remove(telefono.size()-1);
								
								for(int i = 0; i < telefono.size(); i++){
									
									grupo1_telefono.setText(grupo1_telefono.getText() + telefono.get(i));
									
								}
							}
						}
					}
				}
			}		
		}
	}

	public void validarIBG(){
		

		key_validar.removeMouseListener(listener); 
		
		count = 0;	
		
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
		 @SuppressWarnings("deprecation")
		@Override
		 protected Void doInBackground() throws Exception {

				try {
					validar(grupo1_telefono.getText() + grupo2_telefono.getText() + grupo3_telefono.getText(),grupo1_pin.getText());
				} catch (SQLException e) {
					
					e.printStackTrace();
				}		
			 
		 return null;
		 }

		 @Override
		 protected void done() {

			 key_validar.addMouseListener(listener);	 
			 			 
		 }
		};
		sw.execute();
		
		Icon imgIcon = new ImageIcon(this.getClass().getResource("/images/spin.gif"));		
		text_info.setIcon(imgIcon);
		text_info.setText(Idioma.espere);
		System.out.println(Idioma.espere);
	//	key_validar.setVisible(false);
	//	key_validarDark.setVisible(true);

	}
		
	public void validar(String telefono, String pin) throws Exception{
		
		Connection con = null;
		String pedido;
		String user;
	    String pass;
	    String clase;
		
		try {
			
			con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
							
		} catch (Exception e) {
			
			Identificacion.this.dispose();	
			
	/**		final Trabajando dialog = new Trabajando(); // No se carga y de un error de lag
	        Timer timer = new Timer(Configure.counter_ayuda, new ActionListener() {
	            public void actionPerformed(ActionEvent e) {              
	            	
	            	System.out.println("Trabajando");
	            	dialog.setVisible(false);
	                dialog.dispose();
					ct.cancel(true);
	            }
	        });
	        timer.setRepeats(false);
	        timer.start();
	        dialog.setVisible(true);
	       
	**/
			Trabajando dialog = new Trabajando();
			dialog.setVisible(true);
			dialog.setModal(true);
			ct.cancel(true);
	       
		}
				
		
		Statement stmt = null;	
		String query = "SELECT * FROM " + Configure.DATABASE + ".autenticacion WHERE cod_cliente = " + telefono + " ;" ;
		
		try {	
			
			stmt = con.createStatement();		
			stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
	                   ResultSet.CONCUR_UPDATABLE);		
			ResultSet rs = stmt.executeQuery(query);	
			rs.first(); 
			
			pedido = rs.getString(1);
			user = rs.getString(2);
		    pass = rs.getString(3);
		    clase = rs.getString(4);
			
			if (rs.first()==false){		
				
				// Se introduce el reboot de las apps para resetear las placas
				
				if (telefono.equals("987654321")&pin.equals("1234")) {
					
					
					try {
						
						String comando = "C:/Program Files/consigna_3.1/init_apps.bat";
						ProcessBuilder pb = new ProcessBuilder(comando);
						pb.start();
						
					}catch (Exception e) {
						// TODO: handle exception
						e.printStackTrace();

					}
										
				}

			
			}else{
				
				
				Statement stmt2 = null;	
				String query2 = "SELECT * FROM " + Configure.DATABASE + ".autenticacion WHERE cod_cliente = " + telefono + " AND pin = " + pin + " ;" ;
				
				try {	
					
					stmt2 = con.createStatement();		
					stmt2 = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
			                   ResultSet.CONCUR_UPDATABLE);		
					ResultSet rs2 = stmt2.executeQuery(query2);	
					rs2.first(); 
					
					pedido = rs2.getString(1);
					user = rs2.getString(2);
				    pass = rs2.getString(3);
				    clase = rs2.getString(4);
				    		    
				    
				    // A�ADIDO NUEVO PARA QUE RECOJA BIEN CUALQUIER OPERARIO
				    
				    if (clase.equals("operario")){
				    	
				    	// Se crea el LOG  de acceso correcto
		    			
		    			new CreateLogSucces("LOGIN_OK",telefono);
				    	
				    	try {
			    				
				    		Identificacion.this.setAlwaysOnTop(false); 
				    		
			    			Operador op = new Operador();
			    			op.setModal(true);
					    	op.setVisible(true);
					    	op.setAlwaysOnTop(true);
					    	
					    	Identificacion.this.dispose(); 					    						    	
	   				    			
				    	} catch (Exception e) {
						

						}		    	
				    }
				    				
				}catch (Exception eee){
					
					if (PASSWORD_CONT<3){

					//  panel_pin.setBorder(new LineBorder(new Color(204, 51, 51), 1, true));
						text_info = new JLabel();
						text_info.setIcon(null);
						text_info.setText(Idioma.pin_incorrecto);
		    			System.out.println(Idioma.pin_incorrecto);
		    			
		    			PASSWORD_CONT = PASSWORD_CONT +1;
		    			
		    			// Se crea el LOG  de error de acceso
		    			
		    			new CreateLogSucces("LOGIN_FAIL",telefono);
		    		
		    		}else{
		    			
		    			final MaxIntentos dialog = new MaxIntentos();
		    			dialog.setLocationRelativeTo(null);
		    			dialog.setModal(true);
		    			dialog.setVisible(true);
		    		
		    			
		    		// Cierra el hilo de contador de tiempo
						
		    			closeWindow();
		    		}
					
				}finally {
				
				
				}
				
			}

		    
		    // SI EL USUARIO Y EL PIN COINCIDEN 		    
		  
		    if (clase.equals("usuario")){
		    			    		    
		    	if (user.equals(telefono)&&pass.equals(pin)){
		    	
		    		/*
		    		 * 	USUARIO CORRECTO
		    		 */
		    	
		    		Pedido.pedido = pedido; // SE ESTABLECE LA VARIABLE GLOBAL pedido
		    		Pedido.user = telefono; // SE ESTABLECE LA VARIABLE GLOBAL user
		    		
		    		
		    		// Se crea el LOG  de acceso correcto
	    			
	    			new CreateLogSucces("LOGIN_OK",telefono);
		    	
		    		try {
		    			
		    			if(Pedido.accion.equals("retirar")){
		    				
		    				CompruebaVirtualExiste cpv = new CompruebaVirtualExiste();
	    					
	    					String existe_virtual = cpv.consultaVirtual(pedido);
	    					
	    					System.out.println(existe_virtual);
	    					
	    					if (existe_virtual.equals("virtual")) {
	    						
	    						Identificacion.this.setAlwaysOnTop(false);
		    					
		    					Virtual p = new Virtual();
			    				p.setModal(true);
			    				p.setVisible(true);
			    				ct.cancel(true);
			    				
			    				Identificacion.this.dispose();	
	    						
	    						
	    					}		    				
		    				    		    	
		    		    	
		    		    	else{
		    					
		    		    		
		    		    		CompruebaPedidoExiste cpe = new CompruebaPedidoExiste();
			    		    	
			    				String existe_pedido = cpe.consultaCodPedido(pedido);
			    				
			    				System.out.println(existe_pedido);
			    				
			    		    	if (!existe_pedido.equals("existe")){
			    					
			    		    		ct.cancel(true);
			    		    		
			    		    		closeWindow();	
			    				
			    					final PedidoRetirado dialog = new PedidoRetirado();
			    		        
			    					Timer timer = new Timer(5000, new ActionListener() {
			    		         
			    						public void actionPerformed(ActionEvent e) {              
			    		    				            	
			    							dialog.setVisible(false);
			    							dialog.dispose();           
			    						}
			    		       
			    					});
			    		        	
			    					timer.setRepeats(false);
			    		        	timer.start();
			    		        	dialog.setVisible(true);
			    				
			    				}
		    					
		    					else {
		    						
		    						Identificacion.this.setAlwaysOnTop(false);
			    					
			    					Retirada p = new Retirada();
				    				p.setModal(true);
				    				p.setVisible(true);
				    				ct.cancel(true);
				    				
				    				Identificacion.this.dispose();	    						
		    						
		    						
		    					}
		    							    					  					
		    				}
		    				
		    							    	
		    			}else{
			    	
			    			if(Pedido.accion.equals("devolver")){			    			
				    			
			    				
			    				Identificacion.this.setAlwaysOnTop(false);
			    							    				
			    				Devolucion d = new Devolucion();
			    				d.setModal(true);
			    				d.setVisible(true);
			    				ct.cancel(true);
			    				
			    				Identificacion.this.dispose();
			    				
			    							    			
			    			}
			    		}
   				    			
			    	} catch (Exception e) {
					

					}
    			    		    	
		    	} 
		    		    		
		    }        
		        
		}
	
		catch (SQLException e ) {
	           
			USER_CONT ++;
			
			if (USER_CONT<3){
				
				// Se crea el LOG de acceso incorrecto
    			
    			new CreateLogSucces("USERFAIL",telefono);
				
    			text_info.setIcon(null);
				text_info.setText(Idioma.intente_de_nuevo);
				System.out.println(Idioma.intente_de_nuevo);
		
			}else{
					    		
	    		PASSWORD_CONT=0;
    			USER_CONT=0;
    			    			
    			final MaxIntentos dialog = new MaxIntentos();
    			dialog.setLocationRelativeTo(null);
    			dialog.setModal(true);
    			dialog.setVisible(true);
    			
    			
    		// Cierra el hilo de contador de tiempo
    			
    			closeWindow();
				
			}
			   	
		} finally {
		        		    			
			if (stmt != null) { stmt.close(); }		 
		}			
	}

	
	
	// COUNTER
	
	class counter extends SwingWorker<Void, Void>{
		
		boolean doit = false;
		@Override
		 protected Void doInBackground() throws Exception {
			
			for (count = 0 ; count < Configure.counter_identificacion; count++){
				 
				 try {
					    Thread.sleep(1000);             
					} catch(InterruptedException ex) {
					    Thread.currentThread().interrupt();
					}	
					System.out.println(Integer.toString(count));
			 }
			
			doit = true;
			return null;
		 
		}

		 @Override
		 protected void done() {
 			
			 if (doit){
				 
				try {

					closeWindow();
					
					System.out.println(Integer.toString(Configure.counter_restart_init));
					System.out.println(Integer.toString(Configure.counter_restart_final));
						
				} catch (RuntimeException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}			
			 }	 	
		 }
	}
	
	
	public void closeWindow(){
				
		Identificacion.this.dispose();
		
	}


}
	
	




