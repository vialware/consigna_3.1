package ventanas_new;

import java.awt.BorderLayout;

import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.Timer;
import javax.swing.JLabel;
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
import ventanas_new.Operador;

import javax.swing.JTextPane;

import java.awt.SystemColor;

import logs.CreateLogSucces;

public class Identificacion extends JDialog  {

	private final JPanel contentPanel = new JPanel();
	
	// NUEVAS VARIABLES
	
	private static final long serialVersionUID = 1L;
		
	private SwingWorker<Void, Void> sw;
	private static int PASSWORD_CONT=0;
	private static int USER_CONT=0;
	
	private JTextPane grupo1_telefono;
	private JTextPane grupo2_telefono;
	private JTextPane grupo3_telefono;
	private JPasswordField grupo1_pin;
	private JTextPane text_info;
	
	private ArrayList<String> telefono = new ArrayList<>();
	private ArrayList<String> pin = new ArrayList<>();
	
	private static JLabel key_borrar; 
	private static JLabel lb_CodigoDeApertura;
	private static JLabel lb_CodigoDeApertura_dark;
	
	private JLabel key_validar;
	private JLabel key_validarDark;
	
	private JPanel panel_pin;
	private JPanel panel_telado; 
	private JPanel panel_keyBorrar;
	private JPanel panel_codigoApertura;
	
	
	public static counter ct;
	
	private static int count = Configure.counter_identificacion;
	
	public static boolean doit = false;
	
	/**
	 * Launch the application.
	 */
	
	public static void main(String[] args) {
		
		try {
			Identificacion dialog = new Identificacion();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setLocationRelativeTo(null);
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
			
		getContentPane().setBackground(Color.WHITE);
		setBounds(0,0,Configure.weight_origin, Configure.height_origin);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(Color.WHITE);
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JLabel lb_fondoIdentificacion = new JLabel("");
		lb_fondoIdentificacion.setIcon(new ImageIcon(Idioma.identificacion));
		
		/**
		 * 
		 * AÑADIDO PARA DIFERENCIAR ENTRE DEVOLVER O RETIRAR
		 * 
		 */
		
		if(Pedido.accion.equals("retirar")){
			
			lb_fondoIdentificacion.setIcon(new ImageIcon((Idioma.identificacion)));
		
		}else{
			
			lb_fondoIdentificacion.setIcon(new ImageIcon((Idioma.identificacion)));
			
		}
		
		/**
		 * 
		 * 
		 * 
		 */
		
		lb_fondoIdentificacion.setBounds(1, 0, 1080, 864);
		contentPanel.add(lb_fondoIdentificacion);
		
		panel_telado = new JPanel();
		panel_telado.setBounds(582, 371, 336, 540);
		contentPanel.add(panel_telado);
		panel_telado.setLayout(null);
		
		JLabel k1 = new JLabel("");
		k1.setBounds(10, 5, 103, 104);
		panel_telado.add(k1);
		k1.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("1");
				
			}	
		});
		
		JLabel k2 = new JLabel("");
		k2.setBounds(118, 5, 104, 104);
		panel_telado.add(k2);
		k2.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("2");
				
			}	
		});
		
		JLabel k3 = new JLabel("");
		k3.setBounds(228, 5, 104, 104);
		panel_telado.add(k3);
		k3.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("3");
				
			}	
		});
		
		JLabel k4 = new JLabel("");
		k4.setBounds(11, 116, 103, 104);
		panel_telado.add(k4);
		k4.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("4");
				
			}	
		});
		
		JLabel k5 = new JLabel("");
		k5.setBounds(118, 116, 103, 104);
		panel_telado.add(k5);
		k5.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("5");
				
			}	
		});
		
		JLabel k6 = new JLabel("");
		k6.setBounds(228, 116, 104, 104);
		panel_telado.add(k6);
		k6.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("6");
				
			}	
		});
		
		JLabel k7 = new JLabel("");
		k7.setBounds(10, 228, 103, 104);
		panel_telado.add(k7);
		k7.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("7");
				
			}	
		});
		
		JLabel k8 = new JLabel("");
		k8.setBounds(118, 228, 103, 104);
		panel_telado.add(k8);
		k8.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("8");
				
			}	
		});
		
		JLabel k9 = new JLabel("");
		k9.setBounds(228, 228, 104, 104);
		panel_telado.add(k9);
		k9.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("9");
				
			}	
		});
		
		JLabel k10 = new JLabel("");
		k10.setBounds(118, 339, 103, 104);
		panel_telado.add(k10);
		k10.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
							
				insertKey("0");
				
			}	
		});
		
		panel_keyBorrar = new JPanel();
		panel_keyBorrar.setBounds(10, 339, 103, 104);
		panel_telado.add(panel_keyBorrar);
		panel_keyBorrar.setLayout(null);
		
		key_borrar = new JLabel("");
		key_borrar.setIcon(new ImageIcon((Idioma.key_borrar)));
		key_borrar.setHorizontalAlignment(SwingConstants.CENTER);
		key_borrar.setBounds(0, 0, 103, 104);
		key_borrar.setVisible(false);
		panel_keyBorrar.add(key_borrar);
		key_borrar.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {

				panel_pin.setBorder(new LineBorder(SystemColor.menu, 1, true));
				text_info.setText("");
				deleteKey();
				
			}	
		});
	
		
		JPanel panel_telefono = new JPanel();
		panel_telefono.setBounds(163, 412, 384, 76);
		contentPanel.add(panel_telefono);
		panel_telefono.setLayout(null);
		
		grupo1_telefono = new JTextPane();
		grupo1_telefono.setBackground(SystemColor.control);
		grupo1_telefono.setEditable(false);
		grupo1_telefono.setFont(new Font("Arial", Font.PLAIN, 36));
		grupo1_telefono.setBounds(70, 17, 63, 41);
		panel_telefono.add(grupo1_telefono);
		
		grupo2_telefono = new JTextPane();
		grupo2_telefono.setBackground(SystemColor.control);
		grupo2_telefono.setEditable(false);
		grupo2_telefono.setFont(new Font("Arial", Font.PLAIN, 36));
		grupo2_telefono.setBounds(159, 17, 63, 41);
		panel_telefono.add(grupo2_telefono);
		
		grupo3_telefono = new JTextPane();
		grupo3_telefono.setBackground(SystemColor.control);
		grupo3_telefono.setEditable(false);
		grupo3_telefono.setFont(new Font("Arial", Font.PLAIN, 36));
		grupo3_telefono.setBounds(248, 17, 63, 41);
		panel_telefono.add(grupo3_telefono);
		
		
		panel_pin = new JPanel();
		panel_pin.setBackground(SystemColor.control);
		panel_pin.setBorder(new LineBorder(new Color(240, 240, 240), 2, true));
		panel_pin.setBounds(163, 580, 292, 76);
		contentPanel.add(panel_pin);
		panel_pin.setLayout(null);

		grupo1_pin = new JPasswordField();
		grupo1_pin.setEnabled(false);
		grupo1_pin.setHorizontalAlignment(SwingConstants.CENTER);
		grupo1_pin.setBackground(SystemColor.control);
		grupo1_pin.setFont(new Font("Arial", Font.PLAIN, 70));
		grupo1_pin.setBounds(0, 0, 292, 76);
		panel_pin.add(grupo1_pin);
		
		panel_codigoApertura = new JPanel();
		panel_codigoApertura.setBackground(Color.WHITE);
		panel_codigoApertura.setBounds(163, 535, 267, 38);
		contentPanel.add(panel_codigoApertura);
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
		
		
	
		JPanel panel_validar = new JPanel();
		panel_validar.setBounds(228, 339, 104, 104);
		panel_telado.add(panel_validar);
		panel_validar.setLayout(null);
		
		
		key_validarDark = new JLabel("");
		key_validarDark.setBounds(0, 0, 104, 104);
		panel_validar.add(key_validarDark);
		key_validarDark.setIcon(new ImageIcon((Idioma.key_validar_dark)));
		key_validarDark.setHorizontalAlignment(SwingConstants.CENTER);
		
		key_validar = new JLabel("");
		key_validar.setBounds(0, 0, 104, 104);
		panel_validar.add(key_validar);
		key_validar.setIcon(new ImageIcon((Idioma.key_validar)));
		key_validar.setHorizontalAlignment(SwingConstants.CENTER);
		
		JPanel panel_info = new JPanel();
		panel_info.setBackground(Color.WHITE);
		panel_info.setBounds(163, 667, 409, 186);
		contentPanel.add(panel_info);
		panel_info.setLayout(null);
		
		text_info = new JTextPane();
		text_info.setEditable(false);
		text_info.setFont(new Font("Arial", Font.PLAIN, 26));
		text_info.setForeground(new Color(204, 51, 51));
		text_info.setBounds(10, 11, 389, 164);
		panel_info.add(text_info);
		key_validar.setVisible(false);
		key_validar.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
			
				validarIBG();
				ct.cancel(true);
				
			}	
		});
		key_validarDark.setVisible(false);
		
		JPanel panel_exit = new JPanel();
		panel_exit.setBounds(977, 780, 103, 84);
		contentPanel.add(panel_exit);
		panel_exit.setLayout(null);
		
		JLabel label_exit = new JLabel("");
		label_exit.setBounds(0, 0, 123, 98);
		panel_exit.add(label_exit);
		
		label_exit.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {

				ct.cancel(true);
				
				closeWindow();
		
			}	
		});
		
		JPanel panel_help = new JPanel();
		panel_help.setBounds(0, 780, 103, 84);
		contentPanel.add(panel_help);
		panel_help.setLayout(null);
		
		JLabel label_help = new JLabel("");
		label_help.setBounds(0, 0, 123, 98);
		label_help.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {

				count = 0;
				Ayuda ay = new Ayuda();	
			//	ay.setLocation(0, Configure.weigth_pixels - Configure.height_origin);
				ay.setLocation(Configure.screen_position_weight, Configure.screen_position_height);
				ay.setModal(true);
				ay.setVisible(true);
				
			}	
		});
		panel_help.add(label_help);
		
	}
	
	public void insertKey(String key){
		
		count = count - 10;
		
		if(telefono.size()==0){
			
			key_borrar.setVisible(true);
			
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
						
						lb_CodigoDeApertura_dark.setVisible(true);
						lb_CodigoDeApertura.setVisible(false);
						
						
					}else{
								
						if (telefono.size() == 9 ){
													
							
							if (pin.size() == 0 || pin.size() == 1 || pin.size() == 2 || pin.size() == 3 ){
								
																
								grupo1_pin.setText(grupo1_pin.getText() + key );
								pin.add(key);
								
								if (pin.size() == 4){
									
									key_validar.setVisible(true);
									key_validarDark.setVisible(false);
								}
							
							}
							
						}
						
					}
					
				}
				
			}
			
		}			
			
	}
	
	public void deleteKey(){
		
		count = 0;
				
		if (pin.size()==4 || pin.size() == 3 || pin.size() == 2 || pin.size() == 1){
				
			
			key_validar.setVisible(false);
			key_validarDark.setVisible(true);
			grupo1_pin.setText("");
			pin.remove(pin.size()-1);
			for(int i = 0; i < pin.size(); i++){
				
				grupo1_pin.setText(grupo1_pin.getText() + pin.get(i));
				
			}
		
		}else{
			
			if (pin.size() == 0){
			
				lb_CodigoDeApertura_dark.setVisible(false);
				lb_CodigoDeApertura.setVisible(true);
				
				if (telefono.size() == 9 || telefono.size() == 8 || telefono.size() == 7){

					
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
								
								key_borrar.setVisible(false);	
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
		
		count = 0;	
		
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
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

			 key_validarDark.setVisible(false);
			 key_validar.setVisible(true);

			 			 
		 }
		};
		sw.execute();
		text_info.setText(Idioma.espere);
		key_validar.setVisible(false);
		key_validarDark.setVisible(true);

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
			
			final Trabajando dialog = new Trabajando(); // No se carga y de un error de lag
	        Timer timer = new Timer(5000, new ActionListener() {
	            public void actionPerformed(ActionEvent e) {              
	            	
	            	dialog.setVisible(false);
	                dialog.dispose();
					sw.cancel(true);
	            }
	        });
	        timer.setRepeats(false);
	        timer.start();
	        dialog.setVisible(true);
	       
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
				    		    
				    
				    // AÑADIDO NUEVO PARA QUE RECOJA BIEN CUALQUIER OPERARIO
				    
				    if (clase.equals("operario")){
				    	
				    	// Se crea el LOG  de acceso correcto
		    			
		    			new CreateLogSucces("LOGINOK",telefono);
				    	
				    	try {
			    			
			    			Operador_2 op = new Operador_2();
					 //   	op.setLocation(0,Configure.weigth_pixels - Configure.height_origin);
			    			op.setLocation(Configure.screen_position_weight,Configure.screen_position_height);
					    	op.setVisible(true);
					    	Identificacion.this.dispose(); 
					    	
	   				    			
				    	} catch (Exception e) {
						

						}		    	
				    }
				    
// // // // // // // // // // // // // // // // // // // // // // // // // // // 
				
				}catch (Exception eee){
					
					if (PASSWORD_CONT<3){

						panel_pin.setBorder(new LineBorder(new Color(204, 51, 51), 2, true));
		    			text_info.setText(Idioma.pin_incorrecto);
		    			
		    			PASSWORD_CONT = PASSWORD_CONT +1;
		    			
		    			// Se crea el LOG  de error de acceso
		    			
		    			new CreateLogSucces("LOGINFAIL",telefono);
		    		
		    		}else{
		    			
		    			final MaxIntentos dialog = new MaxIntentos();
		    			dialog.setLocationRelativeTo(null);
		    //			dialog.setLocation(0,Configure.weigth_pixels - Configure.height_origin);
		    			dialog.setLocation(Configure.screen_position_weight,Configure.screen_position_height);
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
	    			
	    			new CreateLogSucces("LOGINOK",telefono);
		    	
		    		try {
		    			
		    			if(Pedido.accion.equals("retirar")){
		    				
		    				CompruebaPedidoExiste cpe = new CompruebaPedidoExiste();
		    		    	
		    				System.out.println(cpe.consultaCodPedido(pedido));
		    				
		    		    	if (!cpe.consultaCodPedido(pedido).equals("existe")){
		    					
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
		    		     //   	dialog.setLocation(0, Configure.weigth_pixels - Configure.height_origin);
		    		        	dialog.setLocation(Configure.screen_position_weight, Configure.screen_position_height);
		    		        	dialog.setVisible(true);
		    				
		    				}else{
		    				
		    					Retirada_Compra_2_panels p = new Retirada_Compra_2_panels();
			    				p.setModal(true);
			    				p.setVisible(true);
			    				ct.cancel(true);
			    				Identificacion.this.dispose();
		    					  					
		    				}
		    				
		    							    	
		    			}else{
			    	
			    			if(Pedido.accion.equals("devolver")){			    			
				    				
			    				Devolucion d = new Devolucion();
			    				d.setLocationRelativeTo(null);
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
				
				text_info.setText(Idioma.intente_de_nuevo);
		
			}else{
					    		
	    		PASSWORD_CONT=0;
    			USER_CONT=0;
    			    			
    			final MaxIntentos dialog = new MaxIntentos();
    			dialog.setLocationRelativeTo(null);
    	//		dialog.setLocation(0,Configure.weigth_pixels - Configure.height_origin);
    			dialog.setLocation(Configure.screen_position_weight, Configure.screen_position_height);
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
		
		Principal.co = new Principal.counter();
		Principal.co.execute();
		
		Identificacion.this.dispose();
		
	}


}
	
	




