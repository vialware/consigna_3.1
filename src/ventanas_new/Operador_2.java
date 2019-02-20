package ventanas_new;

import java.awt.Cursor;
import java.awt.Point;
import java.awt.Toolkit;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;

import gestores.Gestor_Devueltos;

import java.awt.Font;

import javax.swing.JLabel;

import gestores.Gestor_Preparados;
import gestores.Gestor_Pendientes;
import gnu.io.NoSuchPortException;
import gnu.io.PortInUseException;

import javax.swing.JTextPane;
import javax.swing.ListSelectionModel;
import javax.swing.border.LineBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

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
import commRxTx.commTest.CommPortSender_test;
import commRxTx.commTest.ProtocolImpl_test;
import commRxTx.commTest.Protocol_test;
import commRxTx.commTest.RS232_test;
import configure.COMports;
import configure.Configure;
import configure.Idioma;
import objetos.Devueltos;
import objetos.Preparados;
import commRxTx.scanner.ProtocolImplScanner;
import commRxTx.scanner.RS232Scanner;
import utilities.CompruebaPreparadoExiste;
import utilities.CompruebaUsuarioExiste;
import utilities.HttpUtility;
import utilities.Interpreter;
import utilities.compruebArmario;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import javax.swing.SwingWorker;
import javax.swing.JList;
import javax.swing.JScrollPane;
import logs.CreateLogComercio;
import logs.CreateLogSucces;

public class Operador_2 extends JDialog {

	private static final long serialVersionUID = 1L;
	
	public static JTextPane txtInfo;
	private static Devueltos devuelto;
	private static Preparados preparado;
	private static String ARMARIO;
	
	private static String PORT_1=COMports.PORT1;
	private static String PORT_2=COMports.PORT2;
	private static String PORT_3=COMports.PORT3;
	private static String PORT_4=COMports.PORT4;
	private static String PORT_5 =COMports.PORT5;
	private static String PORT_6=COMports.PORT6;
	
	private static String PORT_SCAN = COMports.PORT_SCANNER1;
	
	private static ArrayList<String> puertas = new ArrayList<>();
	
	private static Gestor_Devueltos gestor_Devueltos;
	private static Gestor_Preparados gestor_Preparados;
	private static Gestor_Pendientes gestor_Pendientes;
	
	//private static String numeroBultos;
	private static int cuentaBultos = 1;
	
	private static JList list_devueltos;
	private static JList<String> list_preparados;
	
	private static JScrollPane scrollPane_1;
	private static JScrollPane scrollPane;
	
	private static JButton btnColocar;
	private static JButton btnAbrir;
	public static JButton btnOK;
	private static JButton cancelButton;
	
	public static JLabel lb_progress;
	
	private static String url = Configure.serverPost_notify_ECOM;
	private static String url_post = Configure.serverPost_writestate_SED; 
	private static String url_post_sms_server = Configure.serverPost_writestate_SMS_Server; 
	
	private static String pin_generated; 
	
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		
		try {
			Operador dialog = new Operador();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
			
	}

	/**
	 * Create the dialog.
	 */
	
	public Operador_2() {
		
		try {
			Configure.estado_scanner = "si";
			new RS232Scanner().connect(PORT_SCAN);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		setUndecorated(true);
		setModal(true);
		setBounds(0, 0, Configure.weight_origin, Configure.height_origin);
		getContentPane().setLayout(null);
		
		BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
		Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(
		cursorImg, new Point(0, 0), "blank cursor");	
		setCursor(blankCursor);
		
		getContentPane().setBackground(Color.WHITE);
		getContentPane().setLayout(null);
		{
		
		
			JPanel panel = new JPanel();
			panel.setBorder(new LineBorder(new Color(218, 41, 28), 1, true));
			panel.setBounds(10, 10, Configure.weight_origin - 20, Configure.height_origin - 20);
			getContentPane().add(panel);
			panel.setLayout(null);
		
			
			txtInfo = new JTextPane();
			txtInfo.setFont(new Font("Arial", Font.PLAIN, 30));
			txtInfo.setText("GESTI\u00D3N DE PEDIDOS");
			txtInfo.setBackground(Color.LIGHT_GRAY);
			txtInfo.setForeground(Color.RED);
			txtInfo.setBounds(10, 10, 1040, 70);
			panel.add(txtInfo);
			
		/**	
		 *  Se cambia la ubicación de los botones para evitar problemas de borde de pantalla
		 * 
			btnColocar = new JButton(Idioma.colocar);
			btnColocar.setBounds(10, 11, 100, 50);
			panel.add(btnColocar);
			
			btnAbrir = new JButton(Idioma.abrir);
			btnAbrir.setBounds(120, 11, 100, 50);
			panel.add(btnAbrir);
			btnAbrir.setForeground(new Color(218, 41, 28));
			
			btnOK = new JButton("OK");
			btnOK.setBounds(230, 11, 100, 50);
			panel.add(btnOK);
			btnOK.setForeground(new Color(218, 41, 28));
			btnOK.setVisible(false);
			
		**/	
			
			{
								
				JPanel cabecera_preparados = new JPanel();
				cabecera_preparados.setBorder(new LineBorder(Color.LIGHT_GRAY));
				cabecera_preparados.setBounds(22, 730, 497, 46);
				panel.add(cabecera_preparados);
				cabecera_preparados.setLayout(null);
				
				JLabel lb_preparados = new JLabel(Idioma.lbl_preparados_operador);
				lb_preparados.setBounds(10, 5, 149, 25);
				cabecera_preparados.add(lb_preparados);
				lb_preparados.setFont(new Font("Arial", Font.BOLD, 20));
				lb_preparados.setForeground(new Color(218, 41, 28));
			
			//* Botones colocar y ok	
				
				btnColocar = new JButton(Idioma.colocar);
				btnColocar.setBounds(160, 5, 85, 30);
				cabecera_preparados.add(btnColocar);
				
				btnOK = new JButton("OK");
				btnOK.setBounds(250, 5, 85, 30);
				cabecera_preparados.add(btnOK);
				btnOK.setForeground(new Color(218, 41, 28));
				btnOK.setVisible(true);
				
				//-----------------------------
				
				JPanel cabecera_devueltos = new JPanel();
				cabecera_devueltos.setBorder(new LineBorder(Color.LIGHT_GRAY));
				cabecera_devueltos.setBounds(541, 730, 497, 46);
				panel.add(cabecera_devueltos);
				cabecera_devueltos.setLayout(null);		
				
				JLabel lb_devueltos = new JLabel(Idioma.lbl_devueltos_operador);
				lb_devueltos.setBounds(10, 5, 142, 25);
				cabecera_devueltos.add(lb_devueltos);
				lb_devueltos.setFont(new Font("Arial", Font.BOLD, 20));
				lb_devueltos.setForeground(new Color(218, 41, 28));
				
				
			//* Botones abrir	
				
				btnAbrir = new JButton(Idioma.abrir);
				btnAbrir.setBounds(160, 5, 85, 30);
				cabecera_devueltos.add(btnAbrir);
				btnAbrir.setForeground(new Color(218, 41, 28));
				
				cancelButton = new JButton(Idioma.txt_btn_salir_operador);
				cancelButton.setBounds(250, 5, 85, 30);
				cabecera_devueltos.add(cancelButton);
				cancelButton.addActionListener(new ActionListener() {
							
					@Override
							
					public void actionPerformed(ActionEvent arg0) {				
							// TODO Auto-generated method stub
								
						exit();
										
					}
						
				});
				
				// --------------------------------
				
				
				JPanel panel_preparados = new JPanel();
				panel_preparados.setBorder(new LineBorder(Color.LIGHT_GRAY));
				panel_preparados.setBounds(22, 230, 497, 603);
				panel.add(panel_preparados);
				
	
/*
 * 
 * 			-----------------------------------------------------------------
 * 
 */
				panel_preparados.setLayout(null);
				
				scrollPane = new JScrollPane();
				scrollPane.setBounds(10, 11, 477, 581);
				panel_preparados.add(scrollPane);
				
				list_preparados = new JList();
				list_preparados.setForeground(Color.GRAY);
				list_preparados.setFont(new Font("Arial", Font.BOLD, 20));
				
				scrollPane.setViewportView(list_preparados);
			
				list_preparados.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
				list_preparados.setBackground(Color.WHITE);
				list_preparados.setModel(modelList_preparados());
				
				list_preparados.addListSelectionListener(new ListSelectionListener() {
					
					@Override
					public void valueChanged(ListSelectionEvent e) {
						// TODO Auto-generated method stub
						
						  if (e.getValueIsAdjusting() == false) {

						        if (list_preparados.getSelectedIndex() == -1) {
						        
//						            JOptionPane.showMessageDialog(null, "no");

						        } else {
						        
///						        	JOptionPane.showMessageDialog(null, list_preparados.getSelectedValue());
						        	preparado = gestor_Preparados.getPreparado().get(list_preparados.getSelectedIndex());
						        	ARMARIO = preparado.getNumero_armario();
						        	txtInfo.setText("PUERTA SELECCIONADA: " + ARMARIO);
						        }
						    }
						
					}
				});
				

/*
 * 
 * 			--------------------------------------------------------------------------------------------------
 * 		
 */
				
				
				JPanel panel_devueltos = new JPanel();
				panel_devueltos.setBorder(new LineBorder(Color.LIGHT_GRAY));
				panel_devueltos.setBounds(541, 230, 497, 603);
				panel.add(panel_devueltos);
				panel_devueltos.setLayout(null);
				
				
/*
 * 
 * 			-----------------------------------------------------------------
 * 
 */				
								
				scrollPane_1 = new JScrollPane();
				scrollPane_1.setBounds(10, 11, 477, 581);
				panel_devueltos.add(scrollPane_1);
				
				list_devueltos = new JList();
				list_devueltos.setForeground(Color.GRAY);
				list_devueltos.setFont(new Font("Arial", Font.BOLD, 20));
			
				scrollPane_1.setViewportView(list_devueltos);
					
				list_devueltos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
				list_devueltos.setBackground(Color.WHITE);
				list_devueltos.setModel(modelList_devueltos());
				
				lb_progress = new JLabel("");
				lb_progress.setBounds(376, 29, 46, 14);
				panel.add(lb_progress);
				
				list_devueltos.addListSelectionListener(new ListSelectionListener() {
					
					@Override
					public void valueChanged(ListSelectionEvent e) {
						// TODO Auto-generated method stub
						
						  if (e.getValueIsAdjusting() == false) {

						        if (list_devueltos.getSelectedIndex() == -1) {
						        
						            JOptionPane.showMessageDialog(null, "no");

						        } else {

						        	devuelto = gestor_Devueltos.getDevuelto().get(list_devueltos.getSelectedIndex());
						        	ARMARIO = devuelto.getArmario();
						        	txtInfo.setText(Idioma.txt_info_puertaSeleccionada_operador + ARMARIO);
						        }
						    }
						
					}
				});
				
/*
 * 
 * 			-----------------------------------------------------------------
 * 
 */				
			
			}
		
			btnOK.addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent arg0) {
					// TODO Auto-generated method stub
					
					String compArmario = null;
					try {
						compArmario = new compruebArmario().consultaArmario(preparado.getNumero_armario());
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				
					if(preparado.getNumero_armario().equals(null) || ARMARIO.equals(" ")){	
				
						JOptionPane.showMessageDialog(null, Idioma.aviso_ningun_bulto_seleccionado_operador);
						
						
					}else {
						
						if(compArmario.equals("existe")){
							
							JOptionPane.showMessageDialog(null, Idioma.aviso_bulto_preparado_operador);
					
						}else{

							ok_progress();
					
						}
					}
				}
			});
			btnAbrir.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent arg0) {
					
				try {
					abrir(ARMARIO);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	
				}
			});
			btnColocar.addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent arg0) {
				
					colocar_manual();
					
				}
			});	

		}	
		
	}
	
		
	// BOTONES
	
	
	public static void abrir(String armario) throws Exception{			
		
		tiltText();
		String port = new COMports().selectPuerta(armario).getCOM();
		String numero = new COMports().selectPuerta(armario).getNUMBER();
		
		try {
		    Thread.sleep(1000);                 
		} catch(InterruptedException ex) {
		    Thread.currentThread().interrupt();
		}
		
		port = new COMports().selectPuerta(armario).getCOM();
		numero = new COMports().selectPuerta(armario).getNUMBER();
		
		if (port.equals(PORT_1)){
				
			if (ProtocolImpl.estado_puerta.equals("CERRADA")){		
				
				new RS232().connect(PORT_1);		
				CommPortSender.send(new ProtocolImpl().getMessage("power" + "\r"));	
				
				try {
				    Thread.sleep(500);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}				
				
							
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
				
				CommPortSender.send(new ProtocolImpl().getMessage("power" + numero + "\r"));

				
				puertas.add(armario);
				txtInfo.setText(Idioma.aviso_pulse_ok_operador);
				
				ARMARIO = armario;
				
				new CreateLogSucces("OPEN" + armario, "TRANSPORTISTA");
		
			}else {

				JOptionPane.showMessageDialog(null, Idioma.aviso_cierre_puerta_operador);
				
			}
		
		}
		
		if (port.equals(PORT_2)){
			
			if (ProtocolImpl.estado_puerta.equals("CERRADA")){		
				
				new RS2322().connect(PORT_2);		
				CommPortSender2.send(new ProtocolImpl().getMessage("power" + "\r"));	
				
				try {
				    Thread.sleep(500);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}				
				
							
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
				
				CommPortSender2.send(new ProtocolImpl().getMessage("power" + numero + "\r"));

				
				puertas.add(armario);
				txtInfo.setText(Idioma.aviso_pulse_ok_operador);
				
				ARMARIO = armario;
				
				new CreateLogSucces("OPEN" + armario, "TRANSPORTISTA");
		
			}else {

				JOptionPane.showMessageDialog(null, Idioma.aviso_cierre_puerta_operador);
				
			}
			
		}
		
		if (port.equals(PORT_3)){
			
			if (ProtocolImpl.estado_puerta.equals("CERRADA")){		
				
				new RS2323().connect(PORT_3);		
				CommPortSender3.send(new ProtocolImpl().getMessage("power" + "\r"));	
				
				try {
				    Thread.sleep(500);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}				
				
							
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
				
				CommPortSender3.send(new ProtocolImpl().getMessage("power" + numero + "\r"));

				
				puertas.add(armario);
				txtInfo.setText(Idioma.aviso_pulse_ok_operador);
				
				ARMARIO = armario;
				
				new CreateLogSucces("OPEN" + armario, "TRANSPORTISTA");
		
			}else {

				JOptionPane.showMessageDialog(null, Idioma.aviso_cierre_puerta_operador);
				
			}
		}
		
		if (port.equals(PORT_4)){
			

			if (ProtocolImpl.estado_puerta.equals("CERRADA")){		
				
				new RS2324().connect(PORT_4);		
				CommPortSender4.send(new ProtocolImpl().getMessage("power" + "\r"));	
				
				try {
				    Thread.sleep(1000);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}				
				
							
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
				
				CommPortSender4.send(new ProtocolImpl().getMessage("power" + numero + "\r"));

				
				puertas.add(armario);
				txtInfo.setText(Idioma.aviso_pulse_ok_operador);
				
				ARMARIO = armario;
				
				new CreateLogSucces("OPEN" + armario, "TRANSPORTISTA");
		
			}else {

				JOptionPane.showMessageDialog(null, Idioma.aviso_cierre_puerta_operador);
				
			}
		
		}
		
		/**
		
		if (port.equals(PORT_5)){
			
			if (ProtocolImpl.estado_puerta.equals("CERRADA")){		
				
				new RS2325().connect(PORT_5);		
				CommPortSender5.send(new ProtocolImpl().getMessage("close" + numero + "\r"));	
				
				try {
				    Thread.sleep(1000);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS2325().connect(PORT_5);
				
				CommPortSender5.send(new ProtocolImpl5().getMessage("open" + numero + "\r"));

				
				puertas.add(armario);
				txtInfo.setText(Idioma.aviso_pulse_ok_operador);
				
				ARMARIO = armario;
		
				new CreateLogSucces("OPEN" + armario, "TRANSPORTISTA");
				
			}else {

				JOptionPane.showMessageDialog(null, Idioma.aviso_cierre_puerta_operador);
				
			}
			
		}
		
		if (port.equals(PORT_6)){
			
			if (ProtocolImpl.estado_puerta.equals("CERRADA")){		
				
				new RS2326().connect(PORT_6);		
				CommPortSender6.send(new ProtocolImpl().getMessage("close" + numero + "\r"));	
				
				try {
				    Thread.sleep(1000);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS2326().connect(PORT_6);
				
				CommPortSender6.send(new ProtocolImpl().getMessage("open" + numero + "\r"));

				
				puertas.add(armario);
				txtInfo.setText(Idioma.aviso_pulse_ok_operador);	
			
				ARMARIO = armario;
		
				new CreateLogSucces("OPEN" + armario, "TRANSPORTISTA");
				
			}else {

				JOptionPane.showMessageDialog(null, Idioma.aviso_cierre_puerta_operador);
				
			}
		}
		
		**/

	}
	
	
	public static void ok() throws Exception{
		
		consultaEstado();	
		
		if (ProtocolImpl.estado_puerta.equals("CERRADA")&&ProtocolImpl2.estado_puerta.equals("CERRADA")&&ProtocolImpl3.estado_puerta.equals("CERRADA")&&ProtocolImpl4.estado_puerta.equals("CERRADA")&&ProtocolImpl5.estado_puerta.equals("CERRADA")&&ProtocolImpl6.estado_puerta.equals("CERRADA")){
		
			Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
			Statement stmt = null;
			String queryInsert = "INSERT INTO "+Configure.DATABASE+".pedidos "
					+ " (id_pedido,id_bulto,cod_pais,cod_ubicacion,cod_cliente,volumen,clase,numero_armario,estado,libre)"
					+ " VALUES ('"+preparado.getId_pedido()+"','"+preparado.getId_bulto()+"','"+preparado.getCod_pais()
							  +"','"+preparado.getCod_ubicacion()+"','"+preparado.getCod_cliente()
							  +"','"+preparado.getVolumen()+"','"+preparado.getClase()+"','"+preparado.getNumero_armario()
							  +"','"+"pendiente "+"','"+"no"+"');";
		
			String queryDelete = "DELETE from "+Configure.DATABASE+".preparados WHERE numero_armario = '"+preparado.getNumero_armario()+"' ;"; 					
			String queryUpdate = "UPDATE "+Configure.DATABASE+".armarios SET libre = 'no' WHERE numero_armario = '"+preparado.getNumero_armario()+"' ;"; 
		
			
			try {

				stmt = con.createStatement();
				stmt.executeUpdate(queryInsert);
				stmt.executeUpdate(queryDelete);
				stmt.executeUpdate(queryUpdate);

								
				// Se pone antes la confirmación del siguiente execute porque no ocurre siempre y borra el registro
				
					list_preparados.setModel(modelList_preparados());
					txtInfo.setText(" ");
								
				// -------------------------------------------------------------------------------------------------

				stmt.close();

			} catch (Exception ex) {
       
				ex.printStackTrace();					
			}	
			
			sendPostSED();	
			
		}else{
			
			txtInfo.setText(Idioma.aviso_cierre_puerta_operador);		
		}
		
		
			/*
			 * Creamos el LOG
			 */	
			new CreateLogComercio(preparado);
		
	
			// Aquí genera el PIN aleatorio
			
			pin_generated = generatePIN();
			
			
		
			String comprueba = new CompruebaPreparadoExiste().consultaCodPedido(preparado.getId_pedido());
			
	
			String query_INSERT = "INSERT INTO "+Configure.DATABASE+".autenticacion (id_pedido,cod_cliente,pin,usuario,aviso)"
					+ " VALUES ('"+preparado.getId_pedido()+"','"+preparado.getCod_cliente()+"','"+ pin_generated +"','usuario','no');";
			
			String query_UPDATE = "UPDATE "+Configure.DATABASE+".autenticacion SET id_pedido = '"+preparado.getId_pedido()+"' , "
					+ "pin = '"+pin_generated+"' WHERE cod_cliente = '"+preparado.getCod_cliente()+"';"; 
			
			
			if(!comprueba.equals("existe")){	
				
				String usuario_auth = new CompruebaUsuarioExiste().consultaCodPedido(preparado.getCod_cliente());
				
				Connection con2 = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
				Statement stmt2 = null;	
				
				if(!usuario_auth.equals("existe")){
				
			
					try {

						stmt2 = con2.createStatement();				
						stmt2.executeUpdate(query_INSERT);
						stmt2.close();							
			  
					} catch (Exception ex) {
       
						ex.printStackTrace();					
					}
					
				}else {
					
					try {

						stmt2 = con2.createStatement();
						// Hago también un insert para que un mismo cliente pueda tener varios pedidos ya 
						// que si actualiza un cliente existente solo tendría posibilidad de retirar el último generado	
						//	stmt2.executeUpdate(query_UPDATE); 
						
						stmt2.executeUpdate(query_INSERT);
						stmt2.close();							
			  
					} catch (Exception ex) {
       
						ex.printStackTrace();					
					}				
					
				}
				
				
				/*
				 * Aviso al sistema de envío de SMS
				 */				
				sendPostSMS_SERVER();			

				/*
				 * Aviso a ECOM
				 */
				sendPost(preparado.getId_pedido(), "T", getDate());		
				
				/*
				 * Aviso al sistema ALMI 
				 */
				sendPostSED();						
						
		}
				
	}
	
	
	public static void colocar_manual(){
		
		btnOK.setVisible(false);
		preparado = gestor_Preparados.getPreparado().get(list_preparados.getSelectedIndex());
		
		final JDialog dlgProgress = new JDialog(null, null, null);

		JProgressBar pbProgress = new JProgressBar(0, 100);
		pbProgress.setIndeterminate(true);
		dlgProgress.setUndecorated(true);
		dlgProgress.getContentPane().add(BorderLayout.CENTER, pbProgress);
		dlgProgress.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
		dlgProgress.setSize(300, 30);
		dlgProgress.setLocationRelativeTo(Operador.lb_progress);
		dlgProgress.setModal(true);
		txtInfo.setText(Idioma.aviso_preparando_operador);
		
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
		 @Override
		 protected Void doInBackground() throws Exception {

			 abrir(ARMARIO);
			 			 			
		 return null;
		 }

		 @Override
		 protected void done() {
			
			 dlgProgress.dispose();
			 txtInfo.setText(Idioma.aviso_finalizado_operador);
			 btnOK.setVisible(true);
		 }
		};
		sw.execute(); // this will start the processing on a separate thread
		dlgProgress.setVisible(true); 	
	}
	
	
	
	// MÉTODO CONSULTA ESTADO PUERTA
	
	public static void consultaEstado() throws NoSuchPortException, PortInUseException, IOException{

		int i = puertas.size();
	
		String port = new COMports().selectPuerta(puertas.get(i-1)).getCOM();
		String numero = new COMports().selectPuerta(puertas.get(i-1)).getNUMBER();
	
		try {
			
			if(port.endsWith(PORT_1)){
				
				RS232 rs = new RS232();
				rs.connect( PORT_1);//PORT);  
				CommPortSender.send(new ProtocolImpl().getMessage("status" + numero +  "\r"));
			}
			
			if(port.endsWith(PORT_2)){
				
				RS2322 rs = new RS2322();
				rs.connect(PORT_2);//PORT);  
				CommPortSender2.send(new ProtocolImpl().getMessage("status" + numero +  "\r"));
			}
			
			if(port.endsWith(PORT_3)){
				
				RS2323 rs = new RS2323();
				rs.connect(PORT_3);//PORT);  
				CommPortSender3.send(new ProtocolImpl().getMessage("status" + numero +  "\r"));
			}
			
			if(port.endsWith(PORT_4)){
				
				RS2324 rs = new RS2324();
				rs.connect( PORT_4);//PORT);  
				CommPortSender4.send(new ProtocolImpl().getMessage("status" + numero +  "\r"));
			}
			
			if(port.endsWith(PORT_5)){
				
				RS2325 rs = new RS2325();
				rs.connect(PORT_5);//PORT);  
				CommPortSender5.send(new ProtocolImpl().getMessage("status" + numero +  "\r"));
			}
			
			if(port.endsWith(PORT_6)){
				
				RS2326 rs = new RS2326();
				rs.connect(PORT_6);//PORT);  
				CommPortSender6.send(new ProtocolImpl().getMessage("status" + numero +  "\r"));
			}
			
			
		} catch (Exception e) {
		// TODO: handle exception
		}	
		
		System.out.print(ProtocolImpl.estado_puerta);
	}
	
	
	
	// BACK GROUND PROGRESS DIALOG OK BOTON
	
	public static void ok_progress(){
	
		btnOK.setVisible(false);
		final JDialog dlgProgress = new JDialog(null, null, null);

		JProgressBar pbProgress = new JProgressBar(0, 100);
		pbProgress.setIndeterminate(true);
		dlgProgress.setUndecorated(true);
		dlgProgress.getContentPane().add(BorderLayout.CENTER, pbProgress);
		dlgProgress.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
		dlgProgress.setSize(300, 30);
		dlgProgress.setLocationRelativeTo(Operador.lb_progress);
		dlgProgress.setModal(true);
		txtInfo.setText(Idioma.aviso_preparando_operador);
		
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
		 @Override
		 protected Void doInBackground() throws Exception {

			 try {
				 
				 ok();
										
			} catch (Exception e) {
				// TODO: handle exception
			}	
			
			 return null;
		 }

		 @Override
		 protected void done() {
			
			 dlgProgress.dispose();
			 txtInfo.setText(Idioma.aviso_finalizado_operador);		 
			 btnOK.setVisible(true);
		
		 }
		};
		sw.execute(); // this will start the processing on a separate thread
		dlgProgress.setVisible(true);
		
	}
	
	
	
	// Metodo que crea el objeto preparados y rescata el armario del donde está lo que se lee
	
	public static void colocar() throws SQLException{
					
		Operador.btnOK.setVisible(false);
		final JDialog dlgProgress = new JDialog(null, null, null);//true means that the dialog created is modal

		JProgressBar pbProgress = new JProgressBar(0, 100);
		pbProgress.setIndeterminate(true);
		dlgProgress.setUndecorated(true);
		dlgProgress.add(BorderLayout.CENTER, pbProgress);
		dlgProgress.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE); // prevent the user from closing the dialog
		dlgProgress.setSize(300, 30);
		dlgProgress.setLocationRelativeTo(Operador.lb_progress);
		dlgProgress.setModal(true);
		Operador.txtInfo.setText(Idioma.aviso_preparando_operador);
		
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
		 @Override
		 protected Void doInBackground() throws Exception {

			Interpreter interpreter = new Interpreter();
			String armario = interpreter.interpretingQRcode(ProtocolImplScanner.CODIGO); // Saca el armario donde está el bulto y a la vez genera el objeo preparados			
			preparado = interpreter.getPreparado(); // Rescata el objeto preparados	
			//numeroBultos = interpreter.getNUmBultos(); // Rescata el número de bultos que tiene el pedido. Puede se interesante conservarlo//
			 
			 try {
					
					tiltText();
					abrir(armario);
					
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
		 return null;
		 }

		 @Override
		 protected void done() {
			
			 dlgProgress.dispose();
			 Operador.txtInfo.setText(Idioma.aviso_finalizado_operador);
			 Operador.btnOK.setVisible(true);
		 }
		};
		sw.execute(); // comienza el proceso en otro hilo
		dlgProgress.setVisible(true); 
		
	}
		
	
	
	// Envía el POST indicando que ya está el pedido pendiente de recoger
	
	public static void sendPost(String numPedido, String estado, String fecha) throws IOException{
      
	/**
		//Envío directo
			
			String[] params_2 = new String [5];
			
			params_2 [0] = Configure.serverPost_notify_ECOM;//"www.alcampo.es";
			params_2 [1] = numPedido;
			params_2 [2] = estado;
			params_2 [3] = fecha;
			params_2 [4] =  "";
			
			utilities.updateConsigmentStatus.main(params_2);		
		
			
	**/			
	
		// Envío a nuestro servidor	
			
		String respuesta = "";
   
		Map<String, String> params = new HashMap<String, String>();
        
        String requestURL = url;//Configure.serverPost_notify_ECOM;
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

	
	
	// Envía el POST para que actualice la aplicación del SED
	

	public static String sendPostSED() throws IOException{
		
        // Sending POST request
		
		String respuesta = "";
   
		Map<String, String> params = new HashMap<String, String>();
        
        String requestURL = url_post;
        params.put("state", "PENDIENTE");
         
        try {
          
        	HttpUtility.sendPostRequest(requestURL, params);
        
            String[] response = HttpUtility.readMultipleLinesRespone();
            for (String line : response) {
            		
            		System.out.println(line);
                    respuesta = respuesta + line;  		

            }
            
            return respuesta;
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        
        HttpUtility.disconnect();
        System.out.println(respuesta);
        return respuesta;
		
	}
	
	
	// NUEVA VERSIÓN DE FIREBASE
	// Envia el POSt para ejecutar el SMS
	
	
	
	public static String sendPostSMS_SERVER() throws IOException{
		
        // Sending POST request
		
		String respuesta = "";
   
		Map<String, String> params = new HashMap<String, String>();
        
        String requestURL = url_post_sms_server;
  
        params.put("user", preparado.getCod_cliente());
	    params.put("pin", pin_generated);// Debe recoger el pin generado
	    params.put("consigna", Configure.estacion);
         
        try {
          
        	HttpUtility.sendPostRequest(requestURL, params);
        
            String[] response = HttpUtility.readMultipleLinesRespone();
            for (String line : response) {
            		
            		System.out.println(line);
                    respuesta = respuesta + line;  		

            }
            
            return respuesta;
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        
        HttpUtility.disconnect();
        System.out.println(respuesta);
        return respuesta;
		
	}
	
	
	
	// Genera un PIN aleatorio
	
	public static String generatePIN() {
	    
		int randomPIN = (int)(Math.random()*9000)+1000;

		return String.valueOf(randomPIN);
	    
	}
	
	
	
	// HORA ACTUAL
	
	public static String getDate(){
		
		DateFormat dateFormat = new SimpleDateFormat(Configure.formato_fecha);
		Calendar cal = Calendar.getInstance();	
		cal.add(Calendar.HOUR, Configure.desfase_hora);
		return dateFormat.format(cal.getTime()).toString();
		
	}
	
	
	
	// Items List Views
	
	private static DefaultListModel modelList_preparados(){
		  			
		gestor_Preparados = new Gestor_Preparados();
		ArrayList<Preparados> pre = new ArrayList<Preparados>();
		pre = gestor_Preparados.getPreparado();
		String[] pre_list = new String[pre.size()];
		
		for(int i = 0; i< pre.size(); i++){
			
		//	pre_list[i]=pre.get(i).toString();
			pre_list[i]=pre.get(i).getId_pedido().toString();
			
			
		}
		
		DefaultListModel<String> model = new DefaultListModel<>();
		 
		for(int i = 0; i< pre.size(); i++){
			
			model.addElement(pre_list[i]);			
		}
		 
		return model;
		
	}
	
	private static DefaultListModel modelList_devueltos(){
			
		gestor_Devueltos = new Gestor_Devueltos();
		ArrayList<Devueltos> dev = new ArrayList<Devueltos>();
		dev = gestor_Devueltos.getDevuelto();
		String[] dev_list = new String[dev.size()];
		
		for(int i = 0; i< dev.size(); i++){
			
			dev_list[i]=dev.get(i).toString();
			
		}
		
		DefaultListModel<String> model = new DefaultListModel<>();
		 
		for(int i = 0; i< dev.size(); i++){
			
			model.addElement(dev_list[i]);			
		}
		 
		return model;
		
	}

	
	
	public static void abriendo(final String armario){
		
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
			 @Override
			 protected Void doInBackground() throws Exception {

				 abrir(armario);			 
				 return null;
			 }

			 @Override
			 protected void done() {

			
			 }
			};
			sw.execute(); 
	}
			
	public static void tiltText(){
		
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
			 @Override
			 protected Void doInBackground() throws Exception {

				 for (int Ii = 0; Ii < 5; Ii++){
					 
					 txtInfo.setForeground(Color.white);
					 try {
						    Thread.sleep(500);                 
						} catch(InterruptedException ex) {
						    Thread.currentThread().interrupt();
						}
					 txtInfo.setForeground(Color.red);
					 try {
						    Thread.sleep(500);                 
						} catch(InterruptedException ex) {
						    Thread.currentThread().interrupt();
						}
				 }
				 
			 return null;
			 }

			 @Override
			 protected void done() {
				 
				 txtInfo.setText(Idioma.aviso_guarde_en_armario_operador + ARMARIO);
			
			 }
			};
			sw.execute();
			txtInfo.setText(Idioma.aviso_abriendo_puerta_operador);	
	}

	
	
	// EXIT
	
	public void exit(){
		
		Configure.estado_scanner = "no";
		final JDialog dlgProgress = new JDialog(null, null, null);
		preparado = new Preparados(); // Pone a 0 el preparado para que no guarde el último.


		JProgressBar pbProgress = new JProgressBar(0, 100);
		pbProgress.setIndeterminate(true);
		dlgProgress.setUndecorated(true);
		dlgProgress.getContentPane().add(BorderLayout.CENTER, pbProgress);
		dlgProgress.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
		dlgProgress.setSize(300, 30);
		dlgProgress.setLocationRelativeTo(Operador.lb_progress);
		dlgProgress.setModal(true);
		txtInfo.setText("Saliendo...");
		
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
			 @Override
			 protected Void doInBackground() throws Exception {

				ProtocolImpl.estado_puerta = "CERRADA";
				ProtocolImpl2.estado_puerta = "CERRADA";
				ProtocolImpl3.estado_puerta = "CERRADA";
				ProtocolImpl4.estado_puerta = "CERRADA";
				ProtocolImpl5.estado_puerta = "CERRADA";
				ProtocolImpl6.estado_puerta = "CERRADA";

				// INICIANDO EL CONTADOR DE LA PANTALLA PRINCIPAL
				
				Configure.counter_restart_init = 0;
				Configure.counter_restart_final = 15;
				
				/**
				
			    Principal.co = new Principal.counter();
				Principal.co.execute();
					
				**/				
								
				return null;
			 }

			 @Override
			 protected void done() {					 
				 
				 dlgProgress.dispose();	
				 Operador_2.this.dispose();
				 
				 
				 try {
					reboot();
				} catch (URISyntaxException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
					
			 }
			};
			sw.execute();
			dlgProgress.setVisible(true);
	}
	
	
	public void reboot() throws URISyntaxException, IOException{
		
		 final String javaBin = System.getProperty("java.home") + File.separator + "bin" + File.separator + "java";
		 final File currentJar = new File("C:/Program Files/consigna_3.0/consigna_3.0.jar");
		 
		  /* is it a jar file? */
		  if(!currentJar.getName().endsWith(".jar"))
		    return;

		  /* Build command: java -jar application.jar */
		  final ArrayList<String> command = new ArrayList<String>();
		  command.add(javaBin);
		  command.add("-jar");
		  command.add(currentJar.getPath());

		  final ProcessBuilder builder = new ProcessBuilder(command);
		  builder.start();
		  System.exit(0);
		
	}
		
	
	
}
