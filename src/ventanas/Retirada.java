package ventanas;

import gnu.io.NoSuchPortException;
import gnu.io.PortInUseException;
import java.awt.Cursor;
import java.awt.Point;
import java.awt.Toolkit;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.ListCellRenderer;
import javax.swing.SwingWorker;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import javax.swing.border.Border;
import javax.swing.JLabel;
import javax.swing.JList;
import java.awt.Font;
import java.io.IOException;
import java.net.URISyntaxException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import javax.swing.ImageIcon;
import objetos.Pedido;
import utilities.Http;
import utilities.HttpUtility;
import utilities.compruebArmario;
import commRxTx.comm.CommPortSender;
import commRxTx.comm.ProtocolImpl;
import commRxTx.comm.RS232;
import commRxTx.comm2.CommPortSender2;
import commRxTx.comm2.ProtocolImpl2;
import commRxTx.comm2.RS2322;
import commRxTx.comm3.CommPortSender3;
import commRxTx.comm3.ProtocolImpl3;
import commRxTx.comm3.RS2323;
import commRxTx.comm4.CommPortSender4;
import commRxTx.comm4.ProtocolImpl4;
import commRxTx.comm4.RS2324;
import commRxTx.comm5.CommPortSender5;
import commRxTx.comm5.ProtocolImpl5;
import commRxTx.comm5.RS2325;
import commRxTx.comm6.CommPortSender6;
import commRxTx.comm6.ProtocolImpl6;
import commRxTx.comm6.RS2326;
import configure.COMports;
import configure.Configure;
import configure.Hardware;
import configure.Idioma;
import excepciones.Completado;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.SwingConstants;
import javax.swing.JScrollPane;
import java.awt.SystemColor;
import javax.swing.ListSelectionModel;
import logs.CreateLogComercio_pedido;
import excepciones.Regenerar;

public class Retirada extends JDialog {

	private static String PORT_1= COMports.PORT1;
	private static String PORT_2= COMports.PORT2;
	private static String PORT_3= COMports.PORT3;;
	private static String PORT_4= COMports.PORT4;
	private static String PORT_5= COMports.PORT5;
	private static String PORT_6= COMports.PORT6;
		
	private final JPanel contentPanel = new JPanel();
	
	private static final long serialVersionUID = 1L;
	private static int cont=0;
	
	private static String[] puertas;
	private static String[] bultos;
	
	private static ArrayList<JPanel> list_paneles;
	public static ArrayList<JLabel> list_taquillas;
	public static ArrayList<JLabel> list_pendientes_dark;
	public static ArrayList<JLabel> list_pendientes_light;
	public static ArrayList<JLabel> list_encurso;
	public static ArrayList<JLabel> list_entregado;
		
	public static JPanel panel, panel_1, panel_2, panel_3, panel_4, panel_5, panel_6, panel_7, panel_8, panel_9;
	
	private static JLabel lb_Tu_Pedido_se_encuentra;
	
	private static brainIfOpen br;
	
	private static JLabel lb_paso1_dark;
	private static JLabel lb_paso2_dark;
	private static JLabel lb_paso3_dark;
	
	@SuppressWarnings("rawtypes")
	private static JList panel_taquillas;
	@SuppressWarnings("rawtypes")
	private static JList panel_taquillas2;
	private static JScrollPane scrollPane;
	private static JScrollPane scrollPane2;
	private static JPanel panel_list1;
	private static JPanel panel_list2;
	
	private static counter ct;
	
	private static String nev_aut = "no";
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Retirada dialog = new Retirada();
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
	
	@SuppressWarnings({ "serial", "rawtypes", "unchecked" })
	public Retirada() {
		
		// Se inicia el contador de inactividad	
		
		 ct = new counter();
		 ct.execute();
		
		// ------------------------------------	
		
		setModal(true);		
		setUndecorated(true);
	//	setBounds(Configure.screen_position_weight,Configure.screen_position_weight,Configure.weigth_aplicacion,Configure.height_aplicacion);
		setBounds(0,0,1080,1920);
		BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
		Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(
		cursorImg, new Point(0, 0), "blank cursor");	
		setCursor(blankCursor);
	
		getContentPane().setBackground(Color.WHITE);
		getContentPane().setLayout(new BorderLayout());
	//	contentPanel.setBackground(Color.WHITE);
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JPanel panel_central = new JPanel();
		panel_central.setBackground(Color.WHITE);
		panel_central.setBounds(60, 367, 960, 1205);
		panel_central.setVisible(true);
		contentPanel.add(panel_central);
		panel_central.setLayout(null);
		
		JPanel panel_paso1 = new JPanel();
		panel_paso1.setBackground(Color.WHITE);
		panel_paso1.setBounds(60, 9, 840, 91);
		panel_central.add(panel_paso1);
		panel_paso1.setLayout(null);
		
		lb_paso1_dark = new JLabel("");
		lb_paso1_dark.setBackground(Color.WHITE);
		lb_paso1_dark.setIcon(new ImageIcon(Idioma.paso1));
		lb_paso1_dark.setHorizontalAlignment(SwingConstants.CENTER);
		lb_paso1_dark.setBounds(0, 0, 840, 91);
		lb_paso1_dark.setVisible(true);
		panel_paso1.add(lb_paso1_dark);
		
		
		lb_paso2_dark = new JLabel("");
		lb_paso2_dark.setBackground(Color.WHITE);
		lb_paso2_dark.setHorizontalAlignment(SwingConstants.CENTER);
		lb_paso2_dark.setIcon(new ImageIcon(Idioma.paso2));
		lb_paso2_dark.setBounds(0, 0, 840, 91);
		panel_paso1.add(lb_paso2_dark);
		
				
		lb_paso3_dark = new JLabel("");
		lb_paso3_dark.setBackground(Color.WHITE);
		lb_paso3_dark.setHorizontalAlignment(SwingConstants.CENTER);
		lb_paso3_dark.setIcon(new ImageIcon(Idioma.paso3));
		lb_paso3_dark.setBounds(0, 0, 840, 91);
		panel_paso1.add(lb_paso3_dark);
		
		JPanel panel_informacion = new JPanel();
		panel_informacion.setBackground(Color.WHITE);
		panel_informacion.setBounds(10, 111, 940, 435);
		panel_central.add(panel_informacion);
		panel_informacion.setLayout(null);
		
		final JLabel lb_comenzar = new JLabel("");
		lb_comenzar.setHorizontalAlignment(SwingConstants.CENTER);
		lb_comenzar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				
				lb_paso1_dark.setVisible(true);
							
				comenzar();
								
					ct.cancel(true);
					
					br = new brainIfOpen();
					br.execute();
			}
		});
		lb_comenzar.setIcon(new ImageIcon((Idioma.key_comenzar)));
		lb_comenzar.setBounds(270, 100, 400, 150);
		panel_informacion.add(lb_comenzar);
		
		JPanel panel_cabecera_eventos = new JPanel();
		panel_cabecera_eventos.setBackground(Color.WHITE);
		panel_cabecera_eventos.setBounds(10, 557, 940, 43);
		panel_central.add(panel_cabecera_eventos);
		panel_cabecera_eventos.setLayout(null);
		
		lb_Tu_Pedido_se_encuentra = new JLabel(Idioma.tu_pedido);
		lb_Tu_Pedido_se_encuentra.setForeground(Color.LIGHT_GRAY);
		lb_Tu_Pedido_se_encuentra.setBounds(241, 4, 458, 35);
		panel_cabecera_eventos.add(lb_Tu_Pedido_se_encuentra);
		lb_Tu_Pedido_se_encuentra.setBackground(Color.WHITE);
		lb_Tu_Pedido_se_encuentra.setHorizontalAlignment(SwingConstants.CENTER);
		lb_Tu_Pedido_se_encuentra.setFont(new Font("Arial", Font.BOLD, 24));
		
		JLabel lb_Recoger_Compra = new JLabel("Recoger Compra");
		lb_Recoger_Compra.setHorizontalAlignment(SwingConstants.CENTER);
		lb_Recoger_Compra.setFont(new Font("Arial", Font.BOLD, 36));
		lb_Recoger_Compra.setForeground(Color.WHITE);
		lb_Recoger_Compra.setBounds(380, 155, 319, 53);
		contentPanel.add(lb_Recoger_Compra);
	
		
		JLabel lb_fondoIdentificacion = new JLabel("");
		lb_fondoIdentificacion.setIcon(new ImageIcon(Retirada.class.getResource("/images/fondo_general.png")));
		lb_fondoIdentificacion.setHorizontalAlignment(SwingConstants.CENTER);
		lb_fondoIdentificacion.setBounds(0, 0, Configure.weigth_aplicacion, Configure.height_aplicacion);
		contentPanel.add(lb_fondoIdentificacion);
	
		
	// PANEL #1 	
		
		panel_list1 = new JPanel();
		panel_list1.setBounds(10, 626, 940, 570);
		panel_central.add(panel_list1);
		panel_list1.setLayout(null);
	
		
		
		scrollPane = new JScrollPane(){
		    
			@Override  
		    public void setBorder(Border border) {
		        // No!
		    }
		    
		};
		scrollPane.setBounds(0, 0, 940, 570);
		panel_list1.add(scrollPane);
		scrollPane.getViewport().setViewPosition(new Point(0,0));
		
	
		panel_taquillas = new JList(){
		    
			@Override  
		    public void setBorder(Border border) {
		        // No!
		    }
		    
		};
		panel_taquillas.setCellRenderer(new ImageListCellRenderer());
		panel_taquillas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		scrollPane.setViewportView(panel_taquillas);
		panel_taquillas.setBackground(Color.WHITE);
		
		
							
	
// ------------------------------------------------------------------------------------------------------------------------------------		

// ------------------------------------------------------------------------------------------------------------------------------------		
		
// PANEL #2 	
			
		panel_list2 = new JPanel();
		panel_list2.setBounds(10, 626, 940, 570);
		panel_central.add(panel_list2);
		panel_list2.setLayout(null);
		panel_list2.setVisible(false);
					
		scrollPane2 = new JScrollPane(){
					    
			@Override  
		    public void setBorder(Border border) {
				        // No!
			    }
					    
			};
			scrollPane2.setBounds(0, 0, 940, 570);
			panel_list2.add(scrollPane2);
			scrollPane2.getViewport().setViewPosition(new Point(0,0));
					
				
			panel_taquillas2 = new JList(){
					    
			@Override  
		    public void setBorder(Border border) {
					        // No!
		    }
					    
			};
			panel_taquillas2.setCellRenderer(new ImageListCellRenderer());
			panel_taquillas2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			scrollPane2.setViewportView(panel_taquillas2);
			panel_taquillas2.setBackground(Color.WHITE);
					
					
			// ------------------------------------------------------------------------------------------------------------------------------------
			
		
		
		
		JPanel panel_exit = new JPanel();
		panel_exit.setBounds(341, 1626, 406, 84);
		contentPanel.add(panel_exit);
		panel_exit.setLayout(null);
		
		JLabel label_exit = new JLabel("");
		label_exit.setBounds(0, 0, 406, 84);
		panel_exit.add(label_exit);
		label_exit.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {

				try {
					closeWindow();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}	
		});
		
		try {
			
			consultSQL();	
					
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}	
	}
	
	private static void createPaneles(){

		// MODIFICADO EL C�DIGO PARA QUE HAGA EL SCROLL	
		
		int x = 0;
		int y = 0;
		
		list_paneles = new ArrayList<>();
								
			for (int i = 0 ; i < 5;i++){
			
				JPanel newpanel = new JPanel();
				newpanel.setBounds(0, x , 920, 85);
				newpanel.setBackground(Color.WHITE);
				newpanel.setLayout(null);	
				panel_taquillas.add(newpanel);
				list_paneles.add(newpanel);
				x = x + 110;	
			}
			
				
			for (int i = 5 ; i < list_taquillas.size();i++){
					
				JPanel newpanel = new JPanel();
				newpanel.setBounds(0, y , 920, 85);
				newpanel.setBackground(Color.WHITE);
				newpanel.setLayout(null);	
				panel_taquillas2.add(newpanel);
				list_paneles.add(newpanel);
				y = y + 110;	
			}
			
		fillSpaces();	
	
	}
	
	public static void consultSQL() throws Exception{
		
		cont = 0; 
		
		// Se a�ade nuevo la generaci�n de un objeto pedido para la creaci�n del log completo.
		 	
		CreateLogComercio_pedido.pedidos = new ArrayList<Pedido>();
		Pedido pedido = new Pedido();
		
		ArrayList<String> list_puertas = new ArrayList<String>();
		ArrayList<String> list_bultos = new ArrayList<String>();
		
		list_taquillas = new ArrayList<>();
		list_pendientes_dark = new ArrayList<>();
		list_pendientes_light = new ArrayList<>();
		list_encurso = new ArrayList<>();
		list_entregado = new ArrayList<>();
		
		Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);	    
		Statement stmt = null;					
		String query = "SELECT * FROM "+Configure.DATABASE+".pedidos WHERE id_pedido = '" + Pedido.pedido + "' " +
				"AND estado = 'pendiente' AND cod_cliente = '"+ Pedido.user +"' ORDER BY clase ASC;" ;		  	    
		try {
			        
			stmt = con.createStatement();			
			stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
			
			ResultSet rs = stmt.executeQuery(query);
			
			while (rs.next()) {
				
				pedido.setId_pedido(rs.getString(2));
				pedido.setId_bulto(rs.getString(3));
				pedido.setCod_pais(rs.getString(4));
				pedido.setCod_ubicacion(rs.getString(5));
				pedido.setCod_cliente(rs.getString(6));
				pedido.setVolumen(rs.getString(7));
				pedido.setClase(rs.getString(8));
				pedido.setNumero_armario(rs.getString(9));
				
				CreateLogComercio_pedido.pedidos.add(pedido);
				
			    list_taquillas.add(new JLabel("Taquilla " + rs.getString(9)));
			    list_pendientes_dark.add(new JLabel(""));
			    list_pendientes_light.add(new JLabel(""));
			    list_encurso.add(new JLabel(""));
			    list_entregado.add(new JLabel(""));
			  
			    list_bultos.add(rs.getString(3));
			    list_puertas.add(rs.getString(9));			    
			    
			}
						        		         		   
		} catch (SQLException e ) {
		           
			System.out.println("SQLException: " + e.getMessage());	           
			System.out.println("SQLState: " + e.getSQLState());	          
			System.out.println("VendorError: " + e.getErrorCode());
			   		   
		} finally {
			        		    	
			if (stmt != null) { stmt.close(); }
			    		    		 
		}
		
		puertas = new String[list_puertas.size()];
		puertas = list_puertas.toArray(puertas);
		
		bultos = new String[list_bultos.size()];
		bultos = list_bultos.toArray(bultos);	
		
		
		try {
			
			if (!list_taquillas.equals(null)){
								
				// CREAMOS LOS PANELES
				
				createPaneles();
				lb_Tu_Pedido_se_encuentra.setText("Tu pedido se encuentra en " + Integer.toString(list_taquillas.size()) + " taquillas");
				
			}else {
				
				/**
				 * 
				 * PENDIENTE DE DETERMINAR ESTE ERROR
				 * 				
				 */
			}
			
		} catch (Exception e) {
			
			/**
			 * 
			 * PENDIENTE DE DETERMINAR ESTE ERROR
			 * 				
			 */
		}			
			
	}
	
	private static void fillSpaces(){
			
		for(int i = 0 ; i < list_taquillas.size(); i++){
			
			list_taquillas.get(i).setHorizontalAlignment(SwingConstants.CENTER);
			list_taquillas.get(i).setForeground(Color.LIGHT_GRAY);
			list_taquillas.get(i).setFont(new Font("Arial", Font.BOLD, 24));
			list_taquillas.get(i).setBounds(0, 5, 260, 82);
			list_paneles.get(i).add(list_taquillas.get(i));
			
		}	
	
		for(int i = 0; i < list_pendientes_dark.size(); i++){

			list_pendientes_dark.get(i).setIcon(new ImageIcon((Idioma.pendiente_dark)));
			list_pendientes_dark.get(i).setBounds(625, 0, 260, 82);
			list_paneles.get(i).add(list_pendientes_dark.get(i));
			
		}	
		
	}
	
	private static void comenzar(){
		
		lb_paso1_dark.setVisible(false);
		lb_paso2_dark.setVisible(true);
		lb_paso3_dark.setVisible(false);
		
		list_pendientes_light.get(0).setVisible(false);
		lb_Tu_Pedido_se_encuentra.setForeground(Color.BLACK);
		
		for(int i = 0 ; i < list_taquillas.size(); i++){
			
			list_taquillas.get(i).setHorizontalAlignment(SwingConstants.CENTER);
			list_taquillas.get(i).setForeground(Color.DARK_GRAY);
			list_taquillas.get(i).setFont(new Font("Arial", Font.BOLD, 24));
			list_taquillas.get(i).setBounds(0, 5, 260, 82);
			list_paneles.get(i).add(list_taquillas.get(i));
			
		}
		
		for(int i = 0; i < list_taquillas.size(); i++){

			list_pendientes_dark.get(i).setVisible(false);
			
		}
		
		
		for(int i = 0; i < list_pendientes_light.size(); i++){

			list_pendientes_light.get(i).setIcon(new ImageIcon((Idioma.pendiente_light)));
			list_pendientes_light.get(i).setBounds(625, 0, 260, 82);
			list_paneles.get(i).add(list_pendientes_light.get(i));
			
		}
		
		for(int i = 0; i < list_encurso.size(); i++){

			list_encurso.get(i).setIcon(new ImageIcon((Idioma.encurso)));
			list_encurso.get(i).setBounds(625, 0, 260, 82);
			list_paneles.get(i).add(list_encurso.get(i));
			
		}
		
		for(int i = 0; i < list_entregado.size(); i++){

			list_entregado.get(i).setIcon(new ImageIcon((Idioma.entregado)));
			list_entregado.get(i).setBounds(625, 0, 260, 82);
			list_paneles.get(i).add(list_entregado.get(i));
			
		}

	}

	
	// ABRE PUERTAS AUTOMATICAMENTE
	
	class brainIfOpen extends SwingWorker<Void, Void>{
		
			int end = Configure.counter_retiradacompra;		
			boolean doit = false;
			
			@Override
			 protected Void doInBackground() throws Exception {
				
				consultaEstado();	
								
				for (int i=0; i<end; i++){
						
					consultaEstado();
											
					try {
							
						Thread.sleep(500);    
						
					} catch(InterruptedException ex) {
							
						Thread.currentThread().interrupt();					
					}
		
					if(ProtocolImpl.estado_puerta.equals("CERRADA")&&ProtocolImpl2.estado_puerta.equals("CERRADA")&&ProtocolImpl3.estado_puerta.equals("CERRADA")&&ProtocolImpl4.estado_puerta.equals("CERRADA")){
						
						if (cont > 4){
							
							panel_list1.setVisible(false);
							panel_list2.setVisible(true);
						}
											
						if (cont==0){
										
							
						}else{
															
							list_encurso.get(cont-1).setVisible(false);	
									
							if (cont == puertas.length){
		 
							/**	
								try {

									setVendidoSQLIBG();
																			
								} catch (Exception e) {
											
									
								}finally{
									
									panel_list2.setVisible(false);							
									doit = true;
									done();
									
								}
								
							**/		
								
//Ponemos esto nuevo --------------------------------------------------------------------------------
								
								panel_list2.setVisible(false);							
								doit = true;
								break;
								
//----------------------------------------------------------------------------------------------------								
								
										
							}
																
						}
						
 /** ---------------------------------------------------------------------------------------------						
	
 // CÓDIGO ORIGINAL
						
						try {
							setVendidoSQLIBG();																 						 																					 							
						 } catch (Exception e) {
							// TODO: handle 
							 e.printStackTrace();
						}
						try {
						 	abrir();			
						}catch (NoSuchPortException e) {
							 e.printStackTrace();
						 } catch (PortInUseException e) {					
							 e.printStackTrace();
							 reboot();
						 }
	
						try {
							new CreateLogComercio_pedido().getPedido(puertas[cont]);
						}catch (Exception e) {
							// TODO: handle exception
						}
						
						
						try {
							
							if (nev_aut.equals("si")) {
								
								try {
							
									setNevera(puertas[cont]);
							
								}catch (Exception e) {
								
									// TODO: handle exception
								}
							}
									
						}catch (Exception e) {
							// TODO: handle exception
						}
											
 //------------------------------------------------------------------------------------------------------

 **/
						
 // CÓDIGO TESTEO REGISTRANDO LA VENTA DESPUÉS DE ABRIR LA PUERTA
 // SE COLOCA EN EL MÉTODO ABRIR PARA COLOCARLO ANTES DEL CONT ++
						
						
						try {
						 	abrir();			
						}catch (NoSuchPortException e) {
							 e.printStackTrace();
						 } catch (PortInUseException e) {					
							 e.printStackTrace();
							 reboot();
						 }
						try {
							new CreateLogComercio_pedido().getPedido(puertas[cont]);
						}catch (Exception e) {
							// TODO: handle exception
						}
								
				//  Chequear las neveras
						 				
						try {
							
							if (nev_aut.equals("si")) {
								
								try {
							
									setNevera(puertas[cont]);
							
								}catch (Exception e) {
								
									// TODO: handle exception
								}
							}
									
						}catch (Exception e) {
							// TODO: handle exception
						}						
						
//-----------------------------------------------------------------------------------------------------------
			
						
					}else {
						
					}
				}
			
				doit = true;
				return null;
			}

			 @Override
			 protected void done() {

				 if (doit){
					 
					 try {
							ticket();
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} 
					 
				 }
			 }
			 		
	}
					
	public void abrir() throws Exception {	
		
		String port = new COMports().selectPuerta(puertas[cont]).getCOM();
		String numero = new COMports().selectPuerta(puertas[cont]).getNUMBER();
		
		try {
		    Thread.sleep(500);                 
		} catch(InterruptedException ex) {
		    Thread.currentThread().interrupt();
		}
		
		port = new COMports().selectPuerta(puertas[cont]).getCOM();
		numero = new COMports().selectPuerta(puertas[cont]).getNUMBER();
			
						
		if (port.equals(PORT_1)){

			if (ProtocolImpl.estado_puerta.equals("CERRADA")&&ProtocolImpl2.estado_puerta.equals("CERRADA")&&ProtocolImpl3.estado_puerta.equals("CERRADA")&&ProtocolImpl4.estado_puerta.equals("CERRADA")){		
			
				new RS232().connect(PORT_1);		
				CommPortSender.send(new ProtocolImpl().getMessage("power" + "\r"));	
				
				try {
				    Thread.sleep(300);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}				

				//NUEVO (SE PUEDE BORRAR DIRECTAMENTE)
			
				if (ProtocolImpl.estado_puerta.equals("OFF")){
					new RS232().connect(PORT_1);		
					CommPortSender.send(new ProtocolImpl().getMessage("power" + "\r"));		
				}				
				try {
				    Thread.sleep(300);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
		
				//--------------------------------------------
				
				
				new RS232().connect(PORT_1);
				
				CommPortSender.send(new ProtocolImpl().getMessage("open" + numero + "\r"));
				
				try {
				    Thread.sleep(500);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS232().connect(PORT_1);
				
				CommPortSender.send(new ProtocolImpl().getMessage("close" + numero + "\r"));
				
				try {
				    Thread.sleep(500);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS232().connect(PORT_1);
				
				CommPortSender.send(new ProtocolImpl().getMessage("power" + "\r"));
				
				if (cont == puertas.length){				

			
				}else{
					
					list_pendientes_light.get(cont).setVisible(false);
					
					if (cont == puertas.length -1 ){
						
						lb_paso1_dark.setVisible(false);
						lb_paso2_dark.setVisible(false);
						lb_paso3_dark.setVisible(true);
																
					}
					
//-----TEST-----------------------------------------------------------------------					
					try {
						setVendidoSQL();																 						 																					 							
					 } catch (Exception e) {
						// TODO: handle 
						 e.printStackTrace();
					}
//---------------------------------------------------------------------------------					
					
					cont++;					
				}
							
			}else{
				
				
			}
		}
		
		if (port.equals(PORT_2)){

			if (ProtocolImpl.estado_puerta.equals("CERRADA")&&ProtocolImpl2.estado_puerta.equals("CERRADA")&&ProtocolImpl3.estado_puerta.equals("CERRADA")&&ProtocolImpl4.estado_puerta.equals("CERRADA")){		
				
				new RS2322().connect(PORT_2);		
				CommPortSender2.send(new ProtocolImpl().getMessage("power" + "\r"));	
				
				try {
				    Thread.sleep(300);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}		
				
				//NUEVO (SE PUEDE BORRAR DIRECTAMENTE)
				
				if (ProtocolImpl2.estado_puerta.equals("OFF")){
					new RS232().connect(PORT_2);		
					CommPortSender.send(new ProtocolImpl().getMessage("power" + "\r"));		
				}				
				try {
				    Thread.sleep(300);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
		
				//--------------------------------------------
				
							
				new RS2322().connect(PORT_2);
				
				CommPortSender2.send(new ProtocolImpl().getMessage("open" + numero + "\r"));
				
				try {
				    Thread.sleep(500);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS2322().connect(PORT_2);
				
				CommPortSender2.send(new ProtocolImpl().getMessage("close" + numero + "\r"));
				
				try {
				    Thread.sleep(500);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS2322().connect(PORT_2);
				
				CommPortSender2.send(new ProtocolImpl().getMessage("power" +  "\r"));
			
				if (cont==puertas.length){				

					
				
				}else{
					
					list_pendientes_light.get(cont).setVisible(false);
					
					if (cont == puertas.length -1 ){
						
						lb_paso1_dark.setVisible(false);
						lb_paso2_dark.setVisible(false);
						lb_paso3_dark.setVisible(true);
											
					}
					
//-----TEST-----------------------------------------------------------------------									
					try {
						setVendidoSQL();																 						 																					 							
					 } catch (Exception e) {
						// TODO: handle 
						 e.printStackTrace();
					}
//---------------------------------------------------------------------------------	
					
					cont++;			
				
				}
			
			}else{
				
				
			}
		}
		
		if (port.equals(PORT_3)){

			if (ProtocolImpl.estado_puerta.equals("CERRADA")&&ProtocolImpl2.estado_puerta.equals("CERRADA")&&ProtocolImpl3.estado_puerta.equals("CERRADA")&&ProtocolImpl4.estado_puerta.equals("CERRADA")){		
			
				new RS2323().connect(PORT_3);		
				CommPortSender3.send(new ProtocolImpl().getMessage("power" + "\r"));	
				
				try {
				    Thread.sleep(300);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}				
				
				//NUEVO (SE PUEDE BORRAR DIRECTAMENTE)
				
				if (ProtocolImpl3.estado_puerta.equals("OFF")){
					new RS232().connect(PORT_3);		
					CommPortSender.send(new ProtocolImpl().getMessage("power" + "\r"));		
				}				
				try {
				    Thread.sleep(300);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
		
				//--------------------------------------------
							
				new RS2323().connect(PORT_3);
				
				CommPortSender3.send(new ProtocolImpl().getMessage("open" + numero + "\r"));
				
				try {
				    Thread.sleep(500);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS2323().connect(PORT_3);
				
				CommPortSender3.send(new ProtocolImpl().getMessage("close" + numero + "\r"));
				
				try {
				    Thread.sleep(500);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS2323().connect(PORT_3);
				
				CommPortSender3.send(new ProtocolImpl().getMessage("power" +  "\r"));
		
				if (cont==puertas.length){				

					
				
				}else{
					
					list_pendientes_light.get(cont).setVisible(false);
					
					if (cont == puertas.length -1 ){
						
						lb_paso1_dark.setVisible(false);
						lb_paso2_dark.setVisible(false);
						lb_paso3_dark.setVisible(true);
						
					}

//-----TEST-----------------------------------------------------------------------									
					try {
						setVendidoSQL();																 						 																					 							
					 } catch (Exception e) {
						// TODO: handle 
						 e.printStackTrace();
					}
//---------------------------------------------------------------------------------					
							
					cont++;
					
				}
			
			}else{
				
				
			}
		}
		
		if (port.equals(PORT_4)){

			if (ProtocolImpl.estado_puerta.equals("CERRADA")&&ProtocolImpl2.estado_puerta.equals("CERRADA")&&ProtocolImpl3.estado_puerta.equals("CERRADA")&&ProtocolImpl4.estado_puerta.equals("CERRADA")){		
			
				new RS2324().connect(PORT_4);		
				CommPortSender4.send(new ProtocolImpl().getMessage("power" + "\r"));	
				
				try {
				    Thread.sleep(300);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}				
				
				//NUEVO (SE PUEDE BORRAR DIRECTAMENTE)
				
				if (ProtocolImpl4.estado_puerta.equals("OFF")){
					new RS232().connect(PORT_4);		
					CommPortSender.send(new ProtocolImpl().getMessage("power" + "\r"));		
				}				
				try {
				    Thread.sleep(300);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
		
				//--------------------------------------------
				
				new RS2324().connect(PORT_4);
				
				CommPortSender4.send(new ProtocolImpl().getMessage("open" + numero + "\r"));
				
				try {
				    Thread.sleep(500);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS2324().connect(PORT_4);
				
				CommPortSender4.send(new ProtocolImpl().getMessage("close" + numero + "\r"));
				
				try {
				    Thread.sleep(500);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS2324().connect(PORT_4);
				
				CommPortSender4.send(new ProtocolImpl().getMessage("power" +  "\r"));	
				
				if (cont == puertas.length){				
				
									
			
				}else{
					
					list_pendientes_light.get(cont).setVisible(false);
					
					if (cont == puertas.length -1 ){
						
						lb_paso1_dark.setVisible(false);
						lb_paso2_dark.setVisible(false);
						lb_paso3_dark.setVisible(true);
					}
					
//-----TEST-----------------------------------------------------------------------									
					try {
						setVendidoSQL();																 						 																					 							
					 } catch (Exception e) {
						// TODO: handle 
						 e.printStackTrace();
					}
//---------------------------------------------------------------------------------					
					
					cont++;				
				}
							
			}else{				
				
			}
		}
					
	}
	
		
	// CONSULTA ESTADO PUERTAS
	
	public static void consultaEstado() throws NoSuchPortException, PortInUseException, IOException{
		
			String port = null;
			String numero = null;
		
			if (cont==0){ // Quiz deba anular esto para que abra las puertas sin problema de otra abierta al principio
			
				port = new COMports().selectPuerta(puertas[cont]).getCOM();
				numero = new COMports().selectPuerta(puertas[cont]).getNUMBER();
			}
			
			if (cont>0){
				
				port = new COMports().selectPuerta(puertas[cont-1]).getCOM();
				numero = new COMports().selectPuerta(puertas[cont-1]).getNUMBER();
			}
					
			try {
			    Thread.sleep(1000);                 
			} catch(InterruptedException ex) {
			    Thread.currentThread().interrupt();
			}
	
			try {
				
				if(port.endsWith(PORT_1)){
					
					RS232 rs = new RS232();
					rs.connect( PORT_1);//PORT);  
					CommPortSender.send(new ProtocolImpl().getMessage("status" + numero +  "\r"));
							
				}
				
				if(port.endsWith(PORT_2)){
						
					RS2322 rs = new RS2322();
					rs.connect(PORT_2);//PORT);  
					CommPortSender2.send(new ProtocolImpl2().getMessage("status" + numero +  "\r"));
					
				}
						
				if(port.endsWith(PORT_3)){
							
					RS2323 rs = new RS2323();
					rs.connect(PORT_3);//PORT);  
					CommPortSender3.send(new ProtocolImpl3().getMessage("status" + numero +  "\r"));
						
				}
							
				if(port.endsWith(PORT_4)){
								
					RS2324 rs = new RS2324();
					rs.connect( PORT_4);//PORT);  
					CommPortSender4.send(new ProtocolImpl4().getMessage("status" + numero +  "\r"));
						
							
				}							
																							
							
			} catch (Exception e) {

				/**
				 * 
				 * PENDIENTE DE TRATAR SI SE PRODUCE ESTE ERROR
				 * 
				 */		
			}	
		}
		
	public static void setNevera(String armario) throws SQLException{
		
		Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);

		Statement stment = null;
	
		String upArmarios = "UPDATE "+Configure.DATABASE+".armarios SET clase = 'frio' " + " WHERE numero_armario = "+armario+ " and clase = 'congelado' ;" ;
		String upArmarios2 = "UPDATE "+Configure.DATABASE+".armarios SET volumen = 'mediano' " + " WHERE numero_armario = "+armario+ " and clase = 'congelado';" ;

		
		try {

			stment = con.createStatement();
			stment.executeUpdate(upArmarios2);
			stment.executeUpdate(upArmarios);
			stment.close();
					
			     
		} catch (Exception ex) {
        
			ex.printStackTrace();
        
		}	
		
		
	}
	
	
	// SE ESTABLECE EL BULTO COMO VENDIDO
	
	public static void setVendidoSQL() throws SQLException{
		
		Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
		Statement stment = null;

		String queryDelete = "DELETE from "+Configure.DATABASE+".pedidos WHERE numero_armario = '"+puertas[cont]+"' ;"; 	
		String upArmarios = "UPDATE "+Configure.DATABASE+".armarios SET libre = 'si'"
				+ " WHERE numero_armario = "+puertas[cont] + " ;" ;

		
		try {

			stment = con.createStatement();
			stment.executeUpdate(queryDelete);
			stment.executeUpdate(upArmarios);
			stment.close();
				
			     
		} catch (Exception ex) {
        
			ex.printStackTrace();
        
		}	
		
		
	}
			
	public void setVendidoSQLIBG(){
		
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
		 @Override
		 protected Void doInBackground() throws Exception {

			 setVendidoSQL();	 
			 
		 return null;
		 }

		 @Override
		 protected void done() {
			 		
			 
			 
		 }
		};
		
		sw.execute();
	
	}
					
	
	// GENERA FECHA
	
	public static String getDate(){
		
		DateFormat dateFormat = new SimpleDateFormat("YYYY/MM/d H:mm:ss");
		Calendar cal = Calendar.getInstance();		
		return dateFormat.format(cal.getTime()).toString();
		
	}

	
	// POST
	
	public static void sendPost(String numPedido, String estado, String fecha) throws IOException{

		String respuesta = "";
   
		Map<String, String> params = new HashMap<String, String>();
        
		String requestURL = Configure.serverPost_notify_ECOM;
        params.put("cod_pedido", numPedido);
        params.put("estado", estado);
        params.put("fecha", fecha);
   
         
        try {
          
        	HttpUtility.sendPostRequest(requestURL, params);
        
            String[] response = HttpUtility.readMultipleLinesRespone();
            for (String line : response) {
            		
            		System.out.println(line);
                    respuesta = respuesta + line;  		
            }
            
          
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }
       
        HttpUtility.disconnect();	

	}

			
	// ADAPTER DE JPANEL lIST
	
	@SuppressWarnings("rawtypes")
	class ImageListCellRenderer implements ListCellRenderer
	
	{
	  
	  public Component getListCellRendererComponent(JList jlist, 
	                                                Object value, 
	                                                int cellIndex, 
	                                                boolean isSelected, 
	                                                boolean cellHasFocus)
	  {
	    if (value instanceof JPanel)
	    {
	      Component component = (Component) value;
	      component.setForeground (Color.white);
	      return component;
	    }
	    else
	    {

	      return new JLabel("???");
	    }
	  }
	}

	
	// TICKET (FINALIZA LA PANTALLA)
	
	public void ticket() throws Exception{
		
		 ct.cancel(true);
	
		 try {
			
			 sendPost(Pedido.pedido, "R", getDate());
			 
		 } catch (Exception e) {

		// En caso de error lo vuelve a repetir el envvío: esto es una prueba de funcionamiento	
			 
			 try {
					
				 sendPost(Pedido.pedido, "R", getDate());
				 
			 } catch (Exception ee) {
				// TODO: handle exception
			}
		 
		 }
			
		if (cont > 0){

			br.cancel(true);
			
		}		
		
		// Se ponen las variables a 0
			
		Pedido.accion = "";		
//		Pedido.pedido = "";
		Pedido.user = "";		
		
		ProtocolImpl.estado_puerta = "CERRADA";
		ProtocolImpl2.estado_puerta = "CERRADA";
		ProtocolImpl3.estado_puerta = "CERRADA";
		ProtocolImpl4.estado_puerta = "CERRADA";
		ProtocolImpl5.estado_puerta = "CERRADA";
		ProtocolImpl6.estado_puerta = "CERRADA";	
		
    // Crea el di�logo de cierre			
		
	/** final Completado dialog = new Completado();
		
		
        Timer timer = new Timer(5000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            
            	// Cierra la pantalla actual
                
            	dialog.dispose();
            	dialog.setVisible(false);
                
            }
        });
        
        timer.setRepeats(false);
        timer.start();     
        dialog.setModal(true);
        dialog.setVisible(true);

	 **/
		
		final Regenerar dialog = new Regenerar(Pedido.pedido,Configure.DATABASE.replace("consigna_", ""));
		
		Pedido.pedido = "";
		
		dialog.setModal(true);
        dialog.setVisible(true);

        Retirada.this.setModal(false);
        Retirada.this.dispose();
        
        
/** En modo test, una vez que retira el cliente o cierra pantalla, restaura la app
		 * 
		 */
/**		
		try {			
			 reboot();
		 } catch (URISyntaxException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();		
		 } catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		 }				
**/				
	
	}	
		

	// CIERRA LA VENTA
	
	public void closeWindow(){
		
		Pedido.accion = "";		
//		Pedido.pedido = "";
		Pedido.user = "";		
		
		ProtocolImpl.estado_puerta = "CERRADA";
		ProtocolImpl2.estado_puerta = "CERRADA";
		ProtocolImpl3.estado_puerta = "CERRADA";
		ProtocolImpl4.estado_puerta = "CERRADA";
		ProtocolImpl5.estado_puerta = "CERRADA";
		ProtocolImpl6.estado_puerta = "CERRADA";	
		
		
		final Regenerar dialog = new Regenerar(Pedido.pedido,Configure.DATABASE.replace("consigna_", ""));
		
		Pedido.pedido = "";
		
		dialog.setModal(true);
        dialog.setVisible(true);
		
        Retirada.this.setModal(false);
		Retirada.this.dispose();
			
/** En modo test, una vez que retira el cliente o cierra pantalla, restaura la app
		 
		
		try {
			
			 reboot();
	
		 } catch (URISyntaxException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		
		 } catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		
		 }
		 
**/		 	
		
	}
	
	
	// COUNTER
	
	class counter extends SwingWorker<Void, Void>{
		
		boolean doit = false;
		
		@Override
		 protected Void doInBackground() throws Exception {
			
			for (int i = 0 ; i < Configure.counter_start_retiradacompra; i++){
				 
				 try {
					    Thread.sleep(1000);             
					} catch(InterruptedException ex) {
					    Thread.currentThread().interrupt();
					}		 			 
			 }
			
			
			doit = true;
			return null;
		 
		}

		 @Override
		 protected void done() {
			
			if (doit){
				
				try {
					ticket();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}			
				
			}
			 
		 }
		 
	}
	
	public void reboot() throws URISyntaxException, IOException{
		  
		try {
			
			String comando = "C:/Program Files/consigna_3.1/init_apps.bat"; 
			ProcessBuilder pb = new ProcessBuilder(comando);
			pb.start();
			
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();

		}
		  
	}

}
