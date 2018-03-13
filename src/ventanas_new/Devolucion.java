package ventanas_new;

import gnu.io.NoSuchPortException;
import gnu.io.PortInUseException;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.Color;
import java.awt.Cursor;

import javax.swing.border.LineBorder;
import javax.swing.JLabel;

import java.awt.Font;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import javax.swing.ImageIcon;
import javax.swing.JTextPane;
import javax.swing.SwingConstants;
import javax.swing.SwingWorker;
import javax.swing.Timer;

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
import excepciones.Completado;
import objetos.Pedido;
import tickets.qrDialog;
import tickets.ticketDevolucion;
import tickets.PrintSupport;
import tickets.PrintSupport_pegatinas;
import utilities.SelectArmario;

import javax.swing.JComboBox;

public class Devolucion extends JDialog {

	private static final long serialVersionUID = 1L;
	private String txt_box = "";
	private static JTextPane instrucciones;
	private static String PORT_1=COMports.PORT1;
	private static String PORT_2=COMports.PORT2;
	private static String PORT_3=COMports.PORT3;
	private static String PORT_4=COMports.PORT4;
	private static String PORT_5=COMports.PORT5;
	private static String PORT_6=COMports.PORT6;
	private static String ARMARIO = "";
	private static String CLASE = "";
	private static String TAMAÑO = "";
	private static JComboBox comboBox;
	private static JLabel lbCampo;
	private static JTextPane lbGuardeBulto;
	private static JLabel lbNumero;
	private static JLabel lbOK;
	private static JLabel lbTicket;
	private static JLabel lbDevolver;
	private static JLabel lbCancelar;
	
	private static int contador = 60;
	private static int plus = 20;
	
	private static SwingWorker<Void, Void> sw;
	
	private static JPanel panel_instrucciones;
	private static JPanel DataPanel;
	private static JTextPane textPane;
	private static JButton bt_tipo1;
	private static JButton bt_tipo2;
	private static JButton bt_tipo3;
	private static JButton bt_tipo4;
	private static JButton bt_tipo5;
	
//	private static int numeroConsultasEstado = 0;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Devolucion dialog = new Devolucion();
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
	public Devolucion() {
		
		// Se inicia el contador de inactividad	
		counter();
		// ------------------------------------	
		
		setUndecorated(true);
		setModal(true);
		BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
		Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(
		cursorImg, new Point(0, 0), "blank cursor");	
		setCursor(blankCursor);	
			
		setBounds(0, 0, 1300, 1024);
		getContentPane().setLayout(null);
		
		JPanel contenpanel = new JPanel();
		contenpanel.setLayout(null);
		contenpanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		contenpanel.setBackground(Color.WHITE);
		contenpanel.setBounds(0, 0, 1300, 1024);
		getContentPane().add(contenpanel);
		
		DataPanel = new JPanel();
		DataPanel.setBorder(new LineBorder(new Color(218, 41, 28), 1, true));
		DataPanel.setBackground(Color.WHITE);
		DataPanel.setBounds(355, 324, 588, 463);
		contenpanel.add(DataPanel);
		DataPanel.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setLayout(null);
		panel.setBorder(null);
		panel.setBackground(Color.WHITE);
		panel.setBounds(10, 11, 566, 90);
		DataPanel.add(panel);
		
		instrucciones = new JTextPane();
		instrucciones.setText("Seleccione el tipo de producto para su devolución");
		instrucciones.setForeground(new Color(218, 41, 28));
		instrucciones.setFont(new Font("Arial", Font.BOLD, 25));
		instrucciones.setEditable(false);
		instrucciones.setBounds(10, 0, 546, 90);
		panel.add(instrucciones);
		
		lbOK = new JLabel("");
		lbOK.setIcon(new ImageIcon("C:/Program Files/consigna_2.0/resources/key_ok.png"));
		lbOK.setBounds(202, 268, 179, 72);
		lbOK.setVisible(false); // Se queda desactivado hasta que de la orden la aplicación
		DataPanel.add(lbOK);
		lbOK.addMouseListener(new MouseAdapter() {
			
			  @Override
	            public void mouseClicked(MouseEvent e)
	            {	
				  
				  contador = contador + plus;
				  
				  try {
					oK();
				} catch (NoSuchPortException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (PortInUseException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}			  
	            }		
		});
		
		lbDevolver = new JLabel("");
		lbDevolver.setIcon(new ImageIcon(("C:/Program Files/consigna_2.0/resources/key_devolver.png")));
		lbDevolver.setBounds(25, 268, 152, 72);
		lbDevolver.setVisible(false);
		DataPanel.add(lbDevolver);
		
		bt_tipo1 = new JButton("seco-peque\u00F1o");
		bt_tipo1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				CLASE = "seco";
				TAMAÑO = "pequeño";
				lbCampo.setText("SECO-PEQUEÑO");
				instrucciones.setText("Ha seleccionado: " + lbCampo.getText() + " \n" + "Pulse 'DEVOLVER'");
				lbNumero.setText(" ");
				lbDevolver.setVisible(true);
				lbCancelar.setVisible(true);
				lbOK.setVisible(false);
				lbTicket.setVisible(false);
				contador = contador + plus;
				bt_tipo1.setVisible(false);
				bt_tipo2.setVisible(false);
				bt_tipo3.setVisible(false);
				bt_tipo4.setVisible(false);
				bt_tipo5.setVisible(false);
			}
		});
		bt_tipo1.setFont(new Font("Arial", Font.BOLD, 22));
		bt_tipo1.setForeground(Color.RED);
		bt_tipo1.setBackground(Color.WHITE);
		bt_tipo1.setBounds(11, 112, 180, 60);
		DataPanel.add(bt_tipo1);
		
		bt_tipo2 = new JButton("seco-vertical");
		bt_tipo2.setFont(new Font("Arial", Font.BOLD, 24));
		bt_tipo2.setForeground(Color.RED);
		bt_tipo2.setBackground(Color.WHITE);
		bt_tipo2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				
				CLASE = "seco";
				TAMAÑO = "mediano";
				lbCampo.setText("SECO-VERTICAL");
				lbNumero.setText(" ");
				instrucciones.setText("Ha seleccionado: " + lbCampo.getText() + " \n" + "Pulse 'DEVOLVER'");
				lbDevolver.setVisible(true);
				lbCancelar.setVisible(true);
				lbOK.setVisible(false);
				lbTicket.setVisible(false);
				contador = contador + plus;
				bt_tipo1.setVisible(false);
				bt_tipo2.setVisible(false);
				bt_tipo3.setVisible(false);
				bt_tipo4.setVisible(false);
				bt_tipo5.setVisible(false);
			}
		});
		bt_tipo2.setBounds(202, 112, 180, 60);
		DataPanel.add(bt_tipo2);
		
		bt_tipo3 = new JButton("seco-XXL");
		bt_tipo3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				CLASE = "seco";
				TAMAÑO = "grande";
				lbCampo.setText("SECO-XXL");
				lbNumero.setText(" ");
				instrucciones.setText("Ha seleccionado: " + lbCampo.getText() + " \n" + "Pulse 'DEVOLVER'");
				lbDevolver.setVisible(true);
				lbCancelar.setVisible(true);
				lbOK.setVisible(false);
				lbTicket.setVisible(false);
				contador = contador + plus;
				bt_tipo1.setVisible(false);
				bt_tipo2.setVisible(false);
				bt_tipo3.setVisible(false);
				bt_tipo4.setVisible(false);
				bt_tipo5.setVisible(false);
				
			}
		});
		bt_tipo3.setFont(new Font("Arial", Font.BOLD, 24));
		bt_tipo3.setForeground(Color.RED);
		bt_tipo3.setBackground(Color.WHITE);
		bt_tipo3.setBounds(393, 112, 180, 60);
		DataPanel.add(bt_tipo3);
		
		bt_tipo4 = new JButton("frio");
		bt_tipo4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				CLASE = "frio";
				TAMAÑO = "mediano";
				lbCampo.setText("FRIO");
				lbNumero.setText(" ");
				instrucciones.setText("Ha seleccionado: " + lbCampo.getText() + " \n" + "Pulse 'DEVOLVER'");
				lbDevolver.setVisible(true);
				lbCancelar.setVisible(true);
				lbOK.setVisible(false);
				lbTicket.setVisible(false);
				contador = contador + plus;
				bt_tipo1.setVisible(false);
				bt_tipo2.setVisible(false);
				bt_tipo3.setVisible(false);
				bt_tipo4.setVisible(false);
				bt_tipo5.setVisible(false);
				
			}
		});
		bt_tipo4.setFont(new Font("Arial", Font.BOLD, 26));
		bt_tipo4.setForeground(Color.BLUE);
		bt_tipo4.setBackground(Color.WHITE);
		bt_tipo4.setBounds(273, 197, 186, 60);
		DataPanel.add(bt_tipo4);
		
		bt_tipo5 = new JButton("congelado");
		bt_tipo5.setFont(new Font("Arial", Font.BOLD, 26));
		bt_tipo5.setForeground(Color.WHITE);
		bt_tipo5.setBackground(Color.BLUE);
		bt_tipo5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				CLASE = "congelado";
				TAMAÑO = "grande";
				lbCampo.setText("CONGELADO");
				lbNumero.setText(" ");
				instrucciones.setText("Ha seleccionado: " + lbCampo.getText() + " \n" + "Pulse 'DEVOLVER'");
				lbDevolver.setVisible(true);
				lbCancelar.setVisible(true);
				lbOK.setVisible(false);
				lbTicket.setVisible(false);
				contador = contador + plus;
				bt_tipo1.setVisible(false);
				bt_tipo2.setVisible(false);
				bt_tipo3.setVisible(false);
				bt_tipo4.setVisible(false);
				bt_tipo5.setVisible(false);
			}
		});
		bt_tipo5.setBounds(69, 197, 180, 60);
		DataPanel.add(bt_tipo5);
		
				lbTicket = new JLabel("");
				lbTicket.setBounds(25, 268, 152, 72);
				DataPanel.add(lbTicket);
				lbTicket.setIcon(new ImageIcon(("C:/Program Files/consigna_2.0/resources/key_ticket.png")));
				lbTicket.setVisible(false);
				lbTicket.addMouseListener(new MouseAdapter() {
					
					  @Override
	            public void mouseClicked(MouseEvent e)
	            {	
						  
						  contador = contador + plus;
//						  ticket();	
						  inbackgroundTicket();
	            }		
				});
		
		panel_instrucciones = new JPanel();
		panel_instrucciones.setBackground(Color.WHITE);
		panel_instrucciones.setBorder(null);
		panel_instrucciones.setBounds(10, 11, 566, 252);
		DataPanel.add(panel_instrucciones);
		panel_instrucciones.setLayout(null);
		
		textPane = new JTextPane();
		textPane.setForeground(new Color(218, 41, 28));
		textPane.setFont(new Font("Arial", Font.BOLD, 28));
		textPane.setBackground(Color.WHITE);
		textPane.setBounds(0, 0, 566, 252);
		
		panel_instrucciones.add(textPane);
		panel_instrucciones.setVisible(false);
		
		
		lbCancelar = new JLabel("");
		lbCancelar.setIcon(new ImageIcon(("C:/Program Files/consigna_2.0/resources/key_cancelar.png")));
		lbCancelar.setVisible(false);
		lbCancelar.setBounds(404, 268, 152, 72);
		lbCancelar.addMouseListener(new MouseAdapter() {
			
			  @Override
	            public void mouseClicked(MouseEvent e)
	            {		
				  
				  	panel_instrucciones.setVisible(false);
				  	bt_tipo1.setVisible(true);
					bt_tipo2.setVisible(true);
					bt_tipo3.setVisible(true);
					bt_tipo4.setVisible(true);
					bt_tipo5.setVisible(true);
					lbCancelar.setVisible(false);
					lbDevolver.setVisible(false);
					instrucciones.setText("Seleccione otro tipo para devolución o pulse 'SALIR'");
					
	            }						
		});
		DataPanel.add(lbCancelar);
		
		lbCampo = new JLabel("");
		lbCampo.setBounds(125, 380, 222, 40);
		DataPanel.add(lbCampo);
		lbCampo.setFont(new Font("Arial Black", Font.BOLD, 20));
		lbCampo.setForeground(Color.GRAY);
		lbCampo.setHorizontalAlignment(SwingConstants.CENTER);
		lbCampo.setVisible(false);
			
		lbDevolver.addMouseListener(new MouseAdapter() {
			
			  @Override
	            public void mouseClicked(MouseEvent e)
	            {	
				  
				  lbCancelar.setVisible(false);
				  devolver();	
				  contador = contador + plus;
	            }		
		});
		
		JLabel lblDevolucinDeCompra = new JLabel("Devoluci\u00F3n de Compra");
		lblDevolucinDeCompra.setHorizontalAlignment(SwingConstants.CENTER);
		lblDevolucinDeCompra.setBounds(447, 211, 405, 28);
		contenpanel.add(lblDevolucinDeCompra);
		lblDevolucinDeCompra.setForeground(Color.WHITE);
		lblDevolucinDeCompra.setFont(new Font("Arial", Font.BOLD, 30));
		
		lbNumero = new JLabel("");
		lbNumero.setBounds(500, 816, 168, 164);
		contenpanel.add(lbNumero);
		lbNumero.setForeground(Color.RED);
		lbNumero.setFont(new Font("Arial", Font.PLAIN, 110));
		lbNumero.setHorizontalAlignment(SwingConstants.CENTER);
		
		JButton button = new JButton("");
		button.setBounds(1155, 926, 124, 98);
		contenpanel.add(button);
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				
				sw.cancel(true);		
	//			exit();
	        
			}
		});
		
		JLabel lb_fondo = new JLabel("");
		lb_fondo.setIcon(new ImageIcon(("C:/Program Files/consigna_2.0/resources_new/fondo_general.png")));
		lb_fondo.setBounds(0, 0, 1300, 1024);
		contenpanel.add(lb_fondo);
		
		lbGuardeBulto = new JTextPane();
		lbGuardeBulto.setEditable(false);
		lbGuardeBulto.setBorder(null);
		lbGuardeBulto.setBackground(Color.WHITE);
		lbGuardeBulto.setForeground(Color.RED);
		lbGuardeBulto.setFont(new Font("Arial", Font.PLAIN, 18));
		lbGuardeBulto.setBounds(355, 816, 111, 40);
		contenpanel.add(lbGuardeBulto);
	}
	
	
	
	// MÉTODO FINALIZAR
	
	public void finalizar() throws Exception{
			
			consultaEstado();
			
			try {
			    Thread.sleep(1000);                 //1000 milliseconds is one second.
			} catch(InterruptedException ex) {
			    Thread.currentThread().interrupt();
			}
			
			if (ProtocolImpl.estado_puerta.equals("CERRADA")&&ProtocolImpl2.estado_puerta.equals("CERRADA")&&ProtocolImpl3.estado_puerta.equals("CERRADA")&&ProtocolImpl4.estado_puerta.equals("CERRADA")&&ProtocolImpl5.estado_puerta.equals("CERRADA")&&ProtocolImpl6.estado_puerta.equals("CERRADA")){

				instrucciones.setText("La operación ha sido realizada con éxito");
			
				try {
					
					Pedido.accion = "";		// Se ponen las variables a 0
					Pedido.pedido = "";
					Pedido.user = "";
				    Thread.sleep(4000);    //El sistema espera 5 segundos para abandonar la página e irse al principio
				
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}	
					
				Devolucion.this.dispose();
				
			}else{
				
				instrucciones.setText("Cierre la puerta antes por favor");
		
			}
		}
	
	
	
	// MÉTODO ABRIR PUERTA
	
	public static void abrir() throws Exception{			
	
		consultaEstado();	
				
		String port = new COMports().selectPuerta(ARMARIO).getCOM();
		String numero = new COMports().selectPuerta(ARMARIO).getNUMBER();
		
		try {
		    Thread.sleep(1000);                 
		} catch(InterruptedException ex) {
		    Thread.currentThread().interrupt();
		}
		
		port = new COMports().selectPuerta(ARMARIO).getCOM();
		numero = new COMports().selectPuerta(ARMARIO).getNUMBER();
		
		if (port.equals(PORT_1)){
				
			if (ProtocolImpl.estado_puerta.equals("CERRADA")&&ProtocolImpl2.estado_puerta.equals("CERRADA")&&ProtocolImpl3.estado_puerta.equals("CERRADA")&&ProtocolImpl4.estado_puerta.equals("CERRADA")&&ProtocolImpl5.estado_puerta.equals("CERRADA")&&ProtocolImpl6.estado_puerta.equals("CERRADA")){		
			
				new RS232().connect(PORT_1);		
				CommPortSender.send(new ProtocolImpl().getMessage("close" + numero + "\r"));	
			
				try {
					Thread.sleep(1000);               
				} catch(InterruptedException ex) {
					Thread.currentThread().interrupt();
				}
		
				new RS232().connect(PORT_1);
			
				CommPortSender.send(new ProtocolImpl().getMessage("open" + numero + "\r"));
				
				lbOK.setVisible(true);
				instrucciones.setText("2.- Pegue la etiqueta en el producto y guárdelo en el armario " + ARMARIO + ", cierre la puerta y pulse 'OK'");
	
			}else {

				instrucciones.setText("CIERRE LA PUERTA POR FAVOR");
			}
		
		}
		
		if (port.equals(PORT_2)){
			
			if (ProtocolImpl.estado_puerta.equals("CERRADA")&&ProtocolImpl2.estado_puerta.equals("CERRADA")&&ProtocolImpl3.estado_puerta.equals("CERRADA")&&ProtocolImpl4.estado_puerta.equals("CERRADA")&&ProtocolImpl5.estado_puerta.equals("CERRADA")&&ProtocolImpl6.estado_puerta.equals("CERRADA")){		
				
				new RS2322().connect(PORT_2);		
				CommPortSender2.send(new ProtocolImpl().getMessage("close" + numero + "\r"));	
				
				try {
				    Thread.sleep(1000);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS2322().connect(PORT_2);
				
				CommPortSender2.send(new ProtocolImpl().getMessage("open" + numero + "\r"));
				
				lbOK.setVisible(true);
				instrucciones.setText("2.- Pegue la etiqueta en el producto y guárdelo en el armario " + ARMARIO + ", cierre la puerta y pulse 'OK'");//"Guarde el producto en la puerta indicada y después pulse OK");
		
			}else {

				instrucciones.setText("CIERRE LA PUERTA POR FAVOR");
				
			}
			
		}	
		
		if (port.equals(PORT_3)){
			
			if (ProtocolImpl.estado_puerta.equals("CERRADA")&&ProtocolImpl2.estado_puerta.equals("CERRADA")&&ProtocolImpl3.estado_puerta.equals("CERRADA")&&ProtocolImpl4.estado_puerta.equals("CERRADA")&&ProtocolImpl5.estado_puerta.equals("CERRADA")&&ProtocolImpl6.estado_puerta.equals("CERRADA")){		
				
				new RS2323().connect(PORT_3);		
				CommPortSender3.send(new ProtocolImpl().getMessage("close" + numero + "\r"));	
				
				try {
				    Thread.sleep(1000);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS2323().connect(PORT_3);				
				CommPortSender3.send(new ProtocolImpl().getMessage("open" + numero + "\r"));
				
				lbOK.setVisible(true);
				instrucciones.setText("2.- Pegue la etiqueta en el producto y guárdelo en el armario " + ARMARIO + ", cierre la puerta y pulse 'OK'");
		
			}else {

				instrucciones.setText("CIERRE LA PUERTA POR FAVOR");
				
			}
		}
		
		if (port.equals(PORT_4)){
			
			if (ProtocolImpl.estado_puerta.equals("CERRADA")&&ProtocolImpl2.estado_puerta.equals("CERRADA")&&ProtocolImpl3.estado_puerta.equals("CERRADA")&&ProtocolImpl4.estado_puerta.equals("CERRADA")&&ProtocolImpl5.estado_puerta.equals("CERRADA")&&ProtocolImpl6.estado_puerta.equals("CERRADA")){		
				
				new RS2324().connect(PORT_4);		
				CommPortSender4.send(new ProtocolImpl().getMessage("close" + numero + "\r"));	
				
				try {
				    Thread.sleep(1000);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS2324().connect(PORT_4);				
				CommPortSender4.send(new ProtocolImpl().getMessage("open" + numero + "\r"));
				
				lbOK.setVisible(true);
				instrucciones.setText("2.- Pegue la etiqueta en el producto y guárdelo en el armario " + ARMARIO + ", cierre la puerta y pulse 'OK'");
		
			}else {

				instrucciones.setText("CIERRE LA PUERTA POR FAVOR");
				
			}
		}
		
		if (port.equals(PORT_5)){
			
			if (ProtocolImpl.estado_puerta.equals("CERRADA")&&ProtocolImpl2.estado_puerta.equals("CERRADA")&&ProtocolImpl3.estado_puerta.equals("CERRADA")&&ProtocolImpl4.estado_puerta.equals("CERRADA")&&ProtocolImpl5.estado_puerta.equals("CERRADA")&&ProtocolImpl6.estado_puerta.equals("CERRADA")){		
				
				new RS2325().connect(PORT_5);		
				CommPortSender5.send(new ProtocolImpl().getMessage("close" + numero + "\r"));	
				
				try {
				    Thread.sleep(1000);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS2325().connect(PORT_5);
				
				CommPortSender5.send(new ProtocolImpl().getMessage("open" + numero + "\r"));
				
				lbOK.setVisible(true);
				instrucciones.setText("2.- Pegue la etiqueta en el producto y guárdelo en el armario " + ARMARIO + ", cierre la puerta y pulse 'OK'");
		
			}else {

				instrucciones.setText("CIERRE LA PUERTA POR FAVOR");
				
			}
		}
		
		if (port.equals(PORT_6)){
			
			if (ProtocolImpl.estado_puerta.equals("CERRADA")&&ProtocolImpl2.estado_puerta.equals("CERRADA")&&ProtocolImpl3.estado_puerta.equals("CERRADA")&&ProtocolImpl4.estado_puerta.equals("CERRADA")&&ProtocolImpl5.estado_puerta.equals("CERRADA")&&ProtocolImpl6.estado_puerta.equals("CERRADA")){		
				
				new RS2326().connect(PORT_6);		
				CommPortSender6.send(new ProtocolImpl().getMessage("close" + numero + "\r"));	
				
				try {
				    Thread.sleep(1000);               
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
			
				new RS2326().connect(PORT_6);
				
				CommPortSender6.send(new ProtocolImpl().getMessage("open" + numero + "\r"));
				
				lbOK.setVisible(true);
				instrucciones.setText("2.- Pegue la etiqueta en el producto y guárdelo en el armario " + ARMARIO + ", cierre la puerta y pulse 'OK'");
		
			}else {

				instrucciones.setText("CIERRE LA PUERTA POR FAVOR");
				
			}
		}
		
	}
	
	
	
	// MÉTODO CONSULTA ESTADO
	
	public static void consultaEstado() throws NoSuchPortException, PortInUseException, IOException{
		
		String port = new COMports().selectPuerta(ARMARIO).getCOM();
		String numero = new COMports().selectPuerta(ARMARIO).getNUMBER();
	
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
			
			if(port.endsWith(PORT_5)){
				
				RS2325 rs = new RS2325();
				rs.connect(PORT_5);//PORT);  
				CommPortSender5.send(new ProtocolImpl5().getMessage("status" + numero +  "\r"));
			}
			
			if(port.endsWith(PORT_6)){
				
				RS2326 rs = new RS2326();
				rs.connect(PORT_6);//PORT);  
				CommPortSender6.send(new ProtocolImpl6().getMessage("status" + numero +  "\r"));
			}
			
			
		} catch (Exception e) {
		// TODO: handle exception
		}	
		
		System.out.print(ProtocolImpl.estado_puerta);	
	
	}
	
	
	
	// DEVUELVE EL PEDIDO, LO PONE EN ESTADO DEVUELTO
	
	public void devuelvePedido(String armario) throws SQLException{
		
		Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);

		Statement stment = null;
		
		// El pedido se pone en libre = si para que no ocupe lugar
		
		String upPedidos = "UPDATE " + Configure.DATABASE + ".armarios SET libre = 'si'"+	// HAY QUE PONERLO EN DEV PARA QUE SE PUEDA PREASIGNAR AQUÍ
						" WHERE numero_armario= '"+armario+"';" ;
		
		String insertDevueltos= "INSERT INTO " + Configure.DATABASE + ".devueltos (id,id_pedido,id_bulto,cod_pais,cod_ubicacion,"
								+ "cod_cliente,volumen,clase,numero_armario, estado,libre)"+
								" VALUES ("+null+",'"+Pedido.pedido+"',"+null+","+null+","+null+",'"+Pedido.user+"'"
										+",'"+TAMAÑO+"','"+CLASE+"','"+armario+"','devuelto'"+","+null+");";
		
		try {

			stment = con.createStatement();
			stment.executeUpdate(upPedidos); 
			stment.executeUpdate(insertDevueltos);
			stment.close();
			        
		} catch (Exception ex) {
        
			ex.printStackTrace();
        
		}			
	}
	
	
	
	//	IMPRIME TICKET DE DEVOLUCIÓN
	
	public void ticket(){
		
		int st = 0;
		
		try{
			
	//		qrGenerator(Pedido.pedido, lbCampo.getText(),getDate(), new QRCreator().createQR(Pedido.pedido + " " + lbCampo.getText() + " " + getDate(), 250));
			PrintSupport_pegatinas.printComponent_pegatinas(qrDialog.contentPanel);
			st= 1;
			
		}catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			st = 0;
		}
		
		if (st == 0){
			
			instrucciones.setText("Vuelva a pulsar TICKET por favor");
	
		}else{
		
			instrucciones.setText("Coloque la pegatina en el producto");
			try {
				abrir();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	public void inbackgroundTicket(){
		
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
			
		@Override
		 protected Void doInBackground() throws Exception {

			ticket();	
				
		 return null;
		 }

		 @Override
		 protected void done() {
			

		 }
		 
		};
		sw.execute(); // this will start the processing on a separate thread
		instrucciones.setText("Espere un momento por favor..."); //this will block user input as long as the processing task is working	
		textPane.setVisible(false);
		lbTicket.setVisible(false);
	}
	
	
	
	// DEVOLVER
	
	public void devolver(){
		
		try {

			instrucciones.setText(" ");
			inBackGroundDevolver();
			
		} catch (Exception e) {

			e.printStackTrace();
		}

	}
			
	public void inBackGroundDevolver(){

		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {

			String	armario = "";
			
		@Override
		 protected Void doInBackground() throws Exception {

			armario = new SelectArmario(TAMAÑO,CLASE).consultSQLDevueltos();	
				
		 return null;
		 }

		 @Override
		 protected void done() {
			
			 if (armario.equals("no")){

					exit_noarmarios();
								
				}else{
				
					DataPanel.setVisible(true);
					panel_instrucciones.setVisible(true);
					lbGuardeBulto.setText("PUERTA:");
					lbNumero.setText(armario);
					ARMARIO = armario;
					lbTicket.setVisible(true);
					textPane.setText("1.- Obtenga la PEGATINA que debe adherir al producto que devuelve pulsando el botón 'TICKET' \n \n");		
				
				}	
		 }
		 
		};
		sw.execute(); 
		instrucciones.setText("Espere un momento por favor...");
		lbDevolver.setVisible(false);
		bt_tipo1.setVisible(false);
		bt_tipo2.setVisible(false);
		bt_tipo3.setVisible(false);
		bt_tipo4.setVisible(false);
		bt_tipo5.setVisible(false);
	}
	
	
	//	OK
	
	public void oK () throws NoSuchPortException, PortInUseException, IOException{
		
		inBackGroundOk();

	}
	
	public void inBackGroundOk(){

		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
			
		@Override
		 protected Void doInBackground() throws Exception {

			consultaEstado();
				
		 return null;
		 }

		 @Override
		 protected void done() {
			
			 try {
				    Thread.sleep(1000);                 //1000 milliseconds is one second.
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
				
				if (ProtocolImpl.estado_puerta.equals("CERRADA")&&ProtocolImpl2.estado_puerta.equals("CERRADA")&&ProtocolImpl3.estado_puerta.equals("CERRADA")
						&& ProtocolImpl4.estado_puerta.equals("CERRADA")&&ProtocolImpl5.estado_puerta.equals("CERRADA")&&ProtocolImpl6.estado_puerta.equals("CERRADA")){
					
					try {

						try {
							
							final ticketDevolucion qr = new ticketDevolucion(Pedido.pedido , null , getDate(), null);
							
							qr.setVisible(false);
							qr.setLocationRelativeTo(null);
							qr.setModal(true);
							qr.setAlwaysOnTop(true);
							
							qr.dispose();
							
						} catch (Exception e) {
						
					
						}
							
						try {
						    Thread.sleep(1000);                 //1000 milliseconds is one second.
						} catch(InterruptedException ex) {
						    Thread.currentThread().interrupt();
						}

						PrintSupport.printComponent(ticketDevolucion.contentPanel);
							
						Pedido.accion = "";		// Se ponen las variables a 0
						Pedido.pedido = "";
						Pedido.user = "";	
						devuelvePedido(ARMARIO);
						exit();
						
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				
				
				}else{
					
					instrucciones.setText("Cierre la puerta antes por favor.");
					lbOK.setVisible(true);
				}	
		 }
		 
		};
		sw.execute(); // this will start the processing on a separate thread
		instrucciones.setText("Espere un momento por favor..."); //this will block user input as long as the processing task is working	
		lbOK.setVisible(false);
	}

	
	
	// COUNTER
	
	public void counter(){
		
		sw = new SwingWorker<Void, Void>() {
			 @Override
			 protected Void doInBackground() throws Exception {

				 for (int i =0;i<contador;i++){
					 
					 try {
						    Thread.sleep(1000);             
						} catch(InterruptedException ex) {
						    Thread.currentThread().interrupt();
						}		 			 
				 }
				
			 return null;
			 }

			 @Override
			 protected void done() {

//				 Devolucion.this.dispose();
				 exit();
				 			 
			 }
			};
			sw.execute(); 	
	}
	
	
	
	// EXIT
	
	public void exit(){
					
		ProtocolImpl.estado_puerta = "CERRADA";
		ProtocolImpl2.estado_puerta = "CERRADA";
		ProtocolImpl3.estado_puerta = "CERRADA";
		ProtocolImpl4.estado_puerta = "CERRADA";
		ProtocolImpl5.estado_puerta = "CERRADA";
		ProtocolImpl6.estado_puerta = "CERRADA";	

		final Completado dialog = new Completado();
        Timer timer = new Timer(3000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dialog.setVisible(false);
                dialog.dispose();
            }
        });
        timer.setRepeats(false);
        timer.start();
        dialog.setModal(true);
        dialog.setVisible(true);
        Devolucion.this.dispose();
        
		// ----------------------------------------------------------------
		// INICIANDO EL CONTADOR DE LA PANTALLA PRINCIPAL
		
        /** Para clase static solo
	    	
	    	Principal.co = new Principal.counter();
			Principal.co.execute();
	
		**/
        
        Principal counter = new Principal();
        counter.co.execute();
        
        
        
        /**	
	
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
			 @Override
			 protected Void doInBackground() throws Exception {

				ProtocolImpl.estado_puerta = "CERRADA";
				ProtocolImpl2.estado_puerta = "CERRADA";
				ProtocolImpl3.estado_puerta = "CERRADA";
				ProtocolImpl4.estado_puerta = "CERRADA";
				ProtocolImpl5.estado_puerta = "CERRADA";
				ProtocolImpl6.estado_puerta = "CERRADA";
				
				 return null;
			
			 }

			 @Override
			 protected void done() {

				 final Completado dialog = new Completado();
			        Timer timer = new Timer(3500, new ActionListener() {
			            public void actionPerformed(ActionEvent e) {
//			                dialog.setVisible(false);
			                dialog.dispose();
			            }
			        });
			        timer.setRepeats(false);
			        timer.start();
			        dialog.setModal(true);
			        dialog.setVisible(true);
					Devolucion.this.dispose();
			 }
			};
			sw.execute();
			
	**/		
	}
	

	//	GENERADOR DE QR
	
	public void qrGenerator(final String pedido, final String tipoBulto, final String Fecha, final BufferedImage image ){
		
		final qrDialog qr = new qrDialog(pedido, tipoBulto, Fecha, image);
		
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
			
			@Override
			 protected Void doInBackground() throws Exception {

				 try {
					    Thread.sleep(8000);             
					} catch(InterruptedException ex) {
					    Thread.currentThread().interrupt();
					}
					
			 return null;
			 }

			 @Override
			 protected void done() {
				
				 qr.dispose();
				
			 }
			 
			};
			sw.execute(); 
			qr.setVisible(false);
			qr.setLocationRelativeTo(textPane);
			qr.setModal(true);
			qr.setAlwaysOnTop(true);
	
	} 

	
	// EXIT CUANDO NO HAY ARMARIOS
	
	public void exit_noarmarios(){
		
		// ----------------------------------------------------------------
		// INICIANDO EL CONTADOR DE LA PANTALLA PRINCIPAL
		
		/** Solo clase static (Principal)
		
	    Principal.co = new Principal.counter();
		Principal.co.execute();
		
		**/
		
		Principal counter = new Principal();
        counter.co.execute();
		
		
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
			
			@Override
			 protected Void doInBackground() throws Exception {

				try {
				    Thread.sleep(4000);      
				} catch(InterruptedException ex) {
				    Thread.currentThread().interrupt();
				}
				
				ProtocolImpl.estado_puerta = "CERRADA";
				ProtocolImpl2.estado_puerta = "CERRADA";
				ProtocolImpl3.estado_puerta = "CERRADA";
				ProtocolImpl4.estado_puerta = "CERRADA";
				ProtocolImpl5.estado_puerta = "CERRADA";
				ProtocolImpl6.estado_puerta = "CERRADA";
				

					
			 return null;
			 }

			 @Override
			 protected void done() {
				
				exit();
			 }
			 
			};
			sw.execute(); 		
			instrucciones.setText("No hay ningún armario disponible para la devolución, por favor pruebe mas tarde.\n" + "Gracias.");
		
	}

	
	
	// HORA ACTUAL

	public String getDate(){
		
		DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
		Calendar cal = Calendar.getInstance();
		
		return dateFormat.format(cal.getTime());
		
	}

}

