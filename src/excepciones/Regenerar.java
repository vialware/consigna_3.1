package excepciones;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URISyntaxException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import configure.Configure;
import objetos.Pedidos;
import utilities.ConsultRegenerarPedido;
import utilities.UpdatePedido;

public class Regenerar extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JLabel botonSi;
	private JLabel botonNo;
	private String numeroPedido;
	private String consigna;
	private Connection con = null;
	private Statement stmt = null;
	private ResultSet rs = null;
	

	public Regenerar(String numeroPedido, String consigna) {
		
		this.numeroPedido = numeroPedido;
		this.consigna = consigna;
		
		setUndecorated(true);
		
		// Se conecta la base de datos previamente sólo en modo TEST
/**		
		try {
			
			con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);	
			stmt = con.createStatement();	
			stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
	                   ResultSet.CONCUR_UPDATABLE);	
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
**/
		
		// Ocultar el cursor
		BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
		Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(cursorImg, new Point(0, 0), "blank cursor");
		setCursor(blankCursor);

		getContentPane().setBackground(Color.WHITE);
		setBounds(Configure.screen_position_weight, Configure.screen_position_height,
				Configure.weigth_aplicacion, Configure.height_aplicacion);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(Color.WHITE);
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		// Botón invisible: SÍ
		botonSi = new JLabel();
		botonSi.setBounds(300, 880, 480, 100);
		botonSi.setCursor(new Cursor(Cursor.HAND_CURSOR));
		botonSi.setOpaque(false);
		botonSi.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				onClickSi();
			}
		});
		contentPanel.add(botonSi);

		// Botón invisible: NO
		botonNo = new JLabel();
		botonNo.setBounds(300, 1020, 480, 100);
		botonNo.setCursor(new Cursor(Cursor.HAND_CURSOR));
		botonNo.setOpaque(false);
		botonNo.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				onClickNo();
			}
		});
		contentPanel.add(botonNo);

		// Imagen de fondo
		JLabel lblFondo = new JLabel();
		lblFondo.setIcon(new ImageIcon("C:/Program Files/consigna_3.1/resources/Castellano/regenerar.png"));
		lblFondo.setBounds(0, 0, Configure.weigth_aplicacion, Configure.height_aplicacion);
		contentPanel.add(lblFondo);
		contentPanel.setComponentZOrder(lblFondo, contentPanel.getComponentCount() - 1);
	}

	private void onClickSi() {
		System.out.println("Has hecho clic en SÍ");
		mostrarDialogoFinal();
	}

	/* ------------------------------------------------------------------ */
	/*  Muestra diálogo, consulta BBDD en segundo plano y actualiza UI    */
	/* ------------------------------------------------------------------ */
	private void mostrarDialogoFinal() {

	    /* ---------- diálogo modal ----------------------------------------- */
	    JDialog finalDialog = new JDialog(this, true);
	    finalDialog.setUndecorated(true);
	    finalDialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
	    finalDialog.setBounds(Configure.screen_position_weight, Configure.screen_position_height,
	                          Configure.weigth_aplicacion, Configure.height_aplicacion);

	    JPanel panel = new JPanel(null);
	    panel.setBackground(Color.WHITE);
	    finalDialog.setContentPane(panel);

	    /* ---------- spinner ------------------------------------------------ */
	    JLabel spinner = new JLabel(new ImageIcon(getClass().getResource("/images/spin.gif")));
	    int s = 120;
	    spinner.setBounds((Configure.weigth_aplicacion - s) / 2,
	                      (Configure.height_aplicacion - s) / 2 + 90, s, s);
	    panel.add(spinner);

	    /* ---------- mensaje inicial --------------------------------------- */
	    JLabel msgInicial = new JLabel(
	        "<html><div style='text-align:center;'>Su pedido se está regenerando.<br>" +
	        "Podrá retirarlo de nuevo utilizando el mismo PIN que usó al principio.</div></html>",
	        SwingConstants.CENTER);
	    msgInicial.setFont(new Font("SansSerif", Font.BOLD, 52));
	    msgInicial.setBounds((Configure.weigth_aplicacion - 1100) / 2,
	                         (Configure.height_aplicacion / 2) - 220, 1100, 280);
	    panel.add(msgInicial);

	    /* ---------- registra inicio para controlar 10 s -------------------- */
	    final long start = System.currentTimeMillis();

	    /* ---------- SwingWorker: consulta BBDD ---------------------------- */
	    SwingWorker<String, Void> worker = new SwingWorker<String, Void>() {

	        @Override
	        protected String doInBackground() {
	        
	        /**	
	        	ArrayList<Pedidos> lista = RescuePedido(numeroPedido, consigna);
	            System.out.println(">> Lista recuperada, tamaño = " + lista.size());

	            StringBuilder sb = new StringBuilder(
	              "<html><div style='text-align:center;'>Taquillas a regenerar:<br>");
	            for (Pedidos p : lista) sb.append(p.getNumero_armario()).append("<br>");
	            if (lista.isEmpty()) sb.append("(ninguna)");
	            sb.append("</div></html>");
	            return sb.toString();
	            
	        **/
	        	
	        	return reCharge(numeroPedido, consigna);
	        }

	        @Override
	        protected void done() {
	            try {
	                String html = get();       // resultado listo
	                /* tiempo transcurrido desde que se mostró msgInicial */
	                long elapsed = System.currentTimeMillis() - start;
	                long wait = Math.max(0, 10_000 - elapsed);  // lo que falta hasta 10 s

	                /* tras 'wait' ms, ocultamos inicial, mostramos listado */
	                new Timer((int) wait, e -> {
	                    spinner.setVisible(false);
	                    msgInicial.setVisible(false);

	                    JLabel msgFinal = new JLabel(html, SwingConstants.CENTER);
	                    msgFinal.setFont(new Font("SansSerif", Font.BOLD, 46));
	                    msgFinal.setBounds((Configure.weigth_aplicacion - 1100) / 2,
	                                       (Configure.height_aplicacion / 2) - 180, 1100, 360);
	                    panel.add(msgFinal);
	                    panel.revalidate();
	                    panel.repaint();

	                    /* 5 s para que el cliente lea las taquillas -------- */
	                    new Timer(5_000, ev -> {
	                        try { reboot(); } catch (Exception ex) { ex.printStackTrace(); }
	                        finalDialog.dispose();
	                        dispose();
	                    }).start();
	                }).start();

	            } catch (Exception ex) {
	                ex.printStackTrace();
	            }
	        }
	    };
	    worker.execute();

	    /* ---------- mostrar diálogo (bloqueante) -------------------------- */
	    finalDialog.setVisible(true);
	}



	private void onClickNo() {
		
		System.out.println("Has hecho clic en NO");
		dispose();

		final Completado dialog = new Completado();
		
		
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
 
/**        
        try {
			reboot();
		} catch (URISyntaxException | IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
**/		
	}

    // Ejecutar el batch
	public void reboot() throws URISyntaxException, IOException {
		try {
			String comando = "C:/Program Files/consigna_3.1/init_apps.bat";
			ProcessBuilder pb = new ProcessBuilder(comando);
			pb.start();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// Método para TEST que no aplica en la estructura de la clase
	
	public ArrayList<Pedidos> RescuePedido (String id_pedido, String consigna) {
		
		ArrayList<Pedidos> list_pedidos = new ArrayList<Pedidos>();
		
		String query = "SELECT * FROM logs_test.logs_comercio where id_pedido = '"+id_pedido+"' and estado = 'preparado'; ";
		
		try {	

			rs = (ResultSet) stmt.executeQuery(query);
			
			while(rs.next()){			
				
				list_pedidos.add(new Pedidos(rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getString(7),rs.getString(8),rs.getString(9),rs.getString(10),rs.getString(11)));
							
			}
			

		}catch(SQLException e){		
		

		}	
		
		closeConnection();
		
		return list_pedidos;
	}
	
	public String reCharge(String cod_pedido, String consigna){
			
 		String resultado ="Pedido regenerado, ya puede volcer a retirarlo.";
 
		   	ArrayList<Pedidos> list_pedidos = new ArrayList<Pedidos>();
		
			ConsultRegenerarPedido crp = new ConsultRegenerarPedido(consigna);
			list_pedidos = crp.RescueArmariosVendidos(cod_pedido);
			
			crp.closeConnection();
			
				
			try{
		 		
				UpdatePedido up = new UpdatePedido(consigna);
 				up.deletePedido(cod_pedido);
 				up.closeConnection();
 			
			}catch(SQLException e){
 				
 				resultado = "error registrando en la base de datos";

			}catch(ClassNotFoundException ee){
 				
				resultado = "error en el control de la base de datos";
 			
			} catch (IOException e) {
				
				resultado = "error en el control de la base de datos";
				
			}finally{
				
				resultado ="Pedido regenerado";
			}
			
			
			for (int i = 0; i < list_pedidos.size();i++){
				
				try{
	 		
					UpdatePedido up = new UpdatePedido(consigna);
	 				up.setOnDataBase(list_pedidos.get(i), consigna);
	 				up.closeConnection();
	 			
				}catch(SQLException e){
	 				
	 				resultado = "error registrando en la base de datos";

				}catch(ClassNotFoundException ee){
	 				
					resultado = "error en el control de la base de datos";
	 			
				}finally{
					
					resultado ="Pedido regenerado";
				}
				
			}
			
			for (int i = 0; i < list_pedidos.size();i++){
				
				try{
		 	 		
					UpdatePedido up = new UpdatePedido(consigna);
	 				up.actualizar(list_pedidos.get(i).getNumero_armario(),"no");
	 				up.closeConnection();
	 			
				}catch(Exception e){
	 				
	 				resultado = "error registrando en la base de datos";

				}finally{
					
					resultado ="Pedido regenerado";
				}
				
				
			}
		
		 return resultado;
		}
	
	public void closeConnection(){
		
		try { rs.close(); } catch (Exception e) { /* ignored */ }
	    try { stmt.close(); } catch (Exception e) { /* ignored */ }
	    try { con.close(); } catch (Exception e) { /* ignored */ }
	    
	}
}
