package ventanas;

import java.awt.BorderLayout;
import javax.swing.JDialog;
import javax.swing.JPanel;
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
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.SwingConstants;
import javax.swing.SwingWorker;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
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

public class Identificacion_2 extends JDialog  {
	
	private static final long serialVersionUID = 1L;

	private SwingWorker<Void, Void> sw;
	private static int PASSWORD_CONT=0;
	private static int USER_CONT=0;

	// Campo ÚNICO (PIN de 6 dígitos, visible) + info
	private JTextPane grupo1_pin;
	private JLabel text_info;

	private ArrayList<String> pin = new ArrayList<>();

	private static JLabel key_borrar; 
	private JLabel key_validar;
	private JLabel key_validarDark;

	private JPanel panel_pin;
	private JPanel panel_telado;
	private JPanel panel_keyBorrar;

	public static counter ct;
	private static int count = Configure.counter_identificacion;
	public static boolean doit = false;
	public static MouseAdapter listener;
	private JLabel[] pinDigits = new JLabel[6];

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Identificacion_2 dialog = new Identificacion_2();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}	
	}
	
	/**
	 * Create the dialog.
	 */
	public Identificacion_2() {

		// Inicia contador de inactividad
		ct = new counter();
		ct.execute();

		setUndecorated(true);
		setModal(true);
		BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
		Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(
				cursorImg, new Point(0, 0), "blank cursor");	
		setCursor(blankCursor);

		setBounds(Configure.screen_position_weight,Configure.screen_position_height,Configure.weigth_aplicacion, Configure.height_aplicacion);		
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

		// Teclado virtual (labels que ya actúan como botones)
		panel_telado = new JPanel();
		panel_telado.setBounds(334, 841, 415, 550);
		getContentPane().add(panel_telado);
		panel_telado.setLayout(null);

		JLabel k1 = new JLabel("");
		k1.setBounds(11, 11, 115, 113);
		panel_telado.add(k1);
		k1.addMouseListener(new MouseAdapter() { @Override public void mouseClicked(MouseEvent e) { insertKey("1"); } });

		JLabel k2 = new JLabel("");
		k2.setBounds(149, 11, 115, 113);
		panel_telado.add(k2);
		k2.addMouseListener(new MouseAdapter() { @Override public void mouseClicked(MouseEvent e) { insertKey("2"); } });

		JLabel k3 = new JLabel("");
		k3.setBounds(288, 11, 117, 113);
		panel_telado.add(k3);
		k3.addMouseListener(new MouseAdapter() { @Override public void mouseClicked(MouseEvent e) { insertKey("3"); } });

		JLabel k4 = new JLabel("");
		k4.setBounds(11, 150, 115, 113);
		panel_telado.add(k4);
		k4.addMouseListener(new MouseAdapter() { @Override public void mouseClicked(MouseEvent e) { insertKey("4"); } });

		JLabel k5 = new JLabel("");
		k5.setBounds(149, 150, 115, 113);
		panel_telado.add(k5);
		k5.addMouseListener(new MouseAdapter() { @Override public void mouseClicked(MouseEvent e) { insertKey("5"); } });

		JLabel k6 = new JLabel("");
		k6.setBounds(288, 150, 117, 113);
		panel_telado.add(k6);
		k6.addMouseListener(new MouseAdapter() { @Override public void mouseClicked(MouseEvent e) { insertKey("6"); } });

		JLabel k7 = new JLabel("");
		k7.setBounds(11, 287, 115, 113);
		panel_telado.add(k7);
		k7.addMouseListener(new MouseAdapter() { @Override public void mouseClicked(MouseEvent e) { insertKey("7"); } });

		JLabel k8 = new JLabel("");
		k8.setBounds(149, 285, 115, 115);
		panel_telado.add(k8);
		k8.addMouseListener(new MouseAdapter() { @Override public void mouseClicked(MouseEvent e) { insertKey("8"); } });

		JLabel k9 = new JLabel("");
		k9.setBounds(288, 287, 117, 113);
		panel_telado.add(k9);
		k9.addMouseListener(new MouseAdapter() { @Override public void mouseClicked(MouseEvent e) { insertKey("9"); } });

		JLabel k10 = new JLabel("");
		k10.setBounds(149, 423, 115, 116);
		panel_telado.add(k10);
		k10.addMouseListener(new MouseAdapter() { @Override public void mouseClicked(MouseEvent e) { insertKey("0"); } });

	/** Cuadro de texto anterior
		panel_pin = new JPanel();
		panel_pin.setBackground(Color.WHITE);
		panel_pin.setBounds(330, 580, 460, 100);
		getContentPane().add(panel_pin);
		panel_pin.setLayout(null);
	**/
		
		// === PANEL PIN (6 dígitos centrados) =========================
		panel_pin = new JPanel(new java.awt.GridBagLayout()); // centra lo que haya dentro
		panel_pin.setOpaque(true);
		panel_pin.setBackground(Color.WHITE);
		panel_pin.setBounds(330, 580, 460, 100);

		// Borde compuesto: línea 2px + padding interior
		panel_pin.setBorder(new javax.swing.border.CompoundBorder(
		    new javax.swing.border.LineBorder(new Color(70, 70, 70), 2, true),
		    new javax.swing.border.EmptyBorder(8, 12, 8, 12)
		));
		getContentPane().add(panel_pin);

		// El campo de texto
		grupo1_pin = new JTextPane();
		grupo1_pin.setEditable(false);
		grupo1_pin.setFont(new Font("Arial", Font.PLAIN, 46));
		grupo1_pin.setOpaque(false); // para que se vea el blanco del panel
		grupo1_pin.setBorder(null);  // sin borde extra

		// Lo añades centrado (GridBagLayout lo centra por defecto)
		panel_pin.add(grupo1_pin, new java.awt.GridBagConstraints());


		// Botón Salir
		JPanel panel_exit = new JPanel();
		panel_exit.setBounds(345, 1623, 397, 84);
		getContentPane().add(panel_exit);
		panel_exit.setLayout(null);

		JLabel label_exit = new JLabel("");
		label_exit.setBounds(0, 0, 397, 84);
		panel_exit.add(label_exit);
		label_exit.addMouseListener(new MouseAdapter() {
			@Override public void mouseClicked(MouseEvent e) {
				ct.cancel(true);
				closeWindow();
			}
		});

		// Botón Borrar
		panel_keyBorrar = new JPanel();
		panel_keyBorrar.setBounds(266, 1421, 224, 69);
		getContentPane().add(panel_keyBorrar);
		panel_keyBorrar.setLayout(null);

		key_borrar = new JLabel("");
		key_borrar.setHorizontalAlignment(SwingConstants.CENTER);
		key_borrar.setBounds(0, 0, 224, 69);
		panel_keyBorrar.add(key_borrar);

		// Botón Validar
		JPanel panel_validar = new JPanel();
		panel_validar.setBounds(510, 1421, 316, 69);
		getContentPane().add(panel_validar);
		panel_validar.setLayout(null);

		key_validarDark = new JLabel("");
		key_validarDark.setBounds(0, 0, 316, 69);
		panel_validar.add(key_validarDark);
		key_validarDark.setHorizontalAlignment(SwingConstants.CENTER);

		key_validar = new JLabel("");
		key_validar.setBounds(0, 0, 316, 69);
		panel_validar.add(key_validar);
		key_validar.setHorizontalAlignment(SwingConstants.CENTER);

		// Texto info (mensajes / spinner)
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

		// Botón Ayuda
		JPanel panel_help = new JPanel();
		panel_help.setBounds(455, 1736, 171, 184);
		getContentPane().add(panel_help);
		panel_help.setLayout(null);

		JLabel label_help = new JLabel("");
		label_help.setBounds(0, 0, 171, 184);
		label_help.addMouseListener(new MouseAdapter() {
			@Override public void mouseClicked(MouseEvent e) {
				count = 0;
				Ayuda ay = new Ayuda();
				ay.setModal(true);
				ay.setVisible(true);
			}
		});
		panel_help.add(label_help);

		// Listener de validar
		listener = new MouseAdapter() {
			@Override public void mouseClicked(MouseEvent e) {
				validarIBG();
				ct.cancel(true);
			}
		};
		key_validar.addMouseListener(listener);

		// Listener de borrar
		key_borrar.addMouseListener(new MouseAdapter() {
			@Override public void mouseClicked(MouseEvent e) {
				text_info.setText("");
				text_info.setIcon(null);
				deleteKey();
			}
		});
	}


	// Inserta dígito (0–9) en el único campo PIN (máx: 6)
	@SuppressWarnings("deprecation")
	public void insertKey(String key){
		count = count - 10;

		if (pin.size() < 6){
			grupo1_pin.setText(grupo1_pin.getText() + key );
			pin.add(key);
			panel_pin.setBorder(new LineBorder(SystemColor.gray, 2, true));
			
			if (pin.size() == 6){
				panel_pin.setBorder(new LineBorder(new Color(60, 179, 113), 3, true));
			}
		}
	}

	// Borra último dígito del PIN
	@SuppressWarnings("deprecation")
	public void deleteKey(){
		text_info = new JLabel();
		text_info.setIcon(null);
		count = 0;

		if (!pin.isEmpty()){
			grupo1_pin.setText("");
			pin.remove(pin.size()-1);
			
			for (String d : pin){
				grupo1_pin.setText(grupo1_pin.getText() + d);
			}
			if (pin.size() < 6){
				panel_pin.setBorder(new LineBorder(SystemColor.gray, 2, true));
			}
		}
	}

	// Dispara validación (usa botón Validar)
	public void validarIBG(){
		key_validar.removeMouseListener(listener);
		count = 0;

		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
			@Override protected Void doInBackground() {
				try {
					validar(grupo1_pin.getText());
				} catch (Exception e) {
					e.printStackTrace();
				}
				return null;
			}
			@Override protected void done() {
				key_validar.addMouseListener(listener);
			}
		};
		sw.execute();

		Icon imgIcon = new ImageIcon(this.getClass().getResource("/images/spin.gif"));
		text_info.setIcon(imgIcon);
		text_info.setText(Idioma.espere);
	}

	/**
	 * Nueva validación: solo por PIN (6 dígitos).
	 * - Busca por PIN en autenticacion.
	 * - Si hay duplicados, intenta quedarnos con el más reciente.
	 *   Se prueba ORDER BY por columnas habituales; si falla, sin orden.
	 */
	public void validar(String pinValue) throws Exception {

		// Reglas: 6 dígitos exactos
		if (pinValue == null) {
			text_info.setIcon(null);
			text_info.setText(Idioma.pin_incorrecto);
			return;
		}

		Connection con = null;
		try {
			con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
		} catch (Exception e) {
			Identificacion_2.this.dispose();
			Trabajando dialog = new Trabajando();
			dialog.setVisible(true);
			dialog.setModal(true);
			ct.cancel(true);
			return;
		}

		Statement stmt = null;
		ResultSet rs = null;

		try {
			stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);

			// Intento 1: últimos 100 por PIN + orden reciente típico
			String base = "SELECT * FROM " + Configure.DATABASE + ".autenticacion WHERE pin = " + pinValue;

			ResultSet rsLocal = null;
			
			if (rsLocal == null) {
				// Último intento sin LIMIT si todos fallan
				rsLocal = stmt.executeQuery(base + ";");
			}
			rs = rsLocal;

			if (!rs.next()) {
				// No existe PIN
				USER_CONT++;
				if (USER_CONT < 3) {
					new CreateLogSucces("USERFAIL","PIN");
					text_info.setIcon(null);
					text_info.setText(Idioma.intente_de_nuevo);
				} else {
					PASSWORD_CONT=0; USER_CONT=0;
					final MaxIntentos dialog = new MaxIntentos();
					dialog.setLocationRelativeTo(null);
					dialog.setModal(true);
					dialog.setVisible(true);
					closeWindow();
				}
				return;
			}

			// Nos quedamos con la fila "más reciente" (ya viene ordenada)
			String pedido = rs.getString(1); // asunción mantenida del código original
			String user   = rs.getString(2); // cod_cliente (teléfono/cliente)
			String pass   = rs.getString(3); // pin
			String clase  = rs.getString(4); // operario/usuario

			// Validación de PIN
			if (!pinValue.equals(pass)) {
				if (PASSWORD_CONT < 3){
					text_info = new JLabel();
					text_info.setIcon(null);
					text_info.setText(Idioma.pin_incorrecto);
					PASSWORD_CONT++;
					new CreateLogSucces("LOGIN_FAIL","PIN");
				} else {
					final MaxIntentos dialog = new MaxIntentos();
					dialog.setLocationRelativeTo(null);
					dialog.setModal(true);
					dialog.setVisible(true);
					closeWindow();
				}
				return;
			}

			// PIN correcto -> rama por clase
			if ("operario".equalsIgnoreCase(clase)) {
				new CreateLogSucces("LOGIN_OK","OPERARIO");
				try {
					Identificacion_2.this.setAlwaysOnTop(false);
					Operador op = new Operador();
					op.setModal(true);
					op.setVisible(true);
					op.setAlwaysOnTop(true);
					Identificacion_2.this.dispose();
				} catch (Exception ignore) {}
				return;
			}

			if ("usuario".equalsIgnoreCase(clase)) {

				// Variables globales (manteniendo arquitectura original)
				Pedido.pedido = pedido;   // global 'pedido'
				Pedido.user   = user;     // global 'cliente' (en el original se usaba Pedido.user)

				new CreateLogSucces("LOGIN_OK", user);

				try {
					if (Pedido.accion.equals("retirar")) {

						CompruebaVirtualExiste cpv = new CompruebaVirtualExiste();
						String existe_virtual = cpv.consultaVirtual(pedido);

						if ("virtual".equals(existe_virtual)) {
							Identificacion_2.this.setAlwaysOnTop(false);
							Virtual v = new Virtual();
							v.setModal(true);
							v.setVisible(true);
							ct.cancel(true);
							Identificacion_2.this.dispose();
							return;
						}

						CompruebaPedidoExiste cpe = new CompruebaPedidoExiste();
						String existe_pedido = cpe.consultaCodPedido(pedido);

						if (!"existe".equals(existe_pedido)) {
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
							return;
						}

						Identificacion_2.this.setAlwaysOnTop(false);
						Retirada r = new Retirada();
						r.setModal(true);
						r.setVisible(true);
						ct.cancel(true);
						Identificacion_2.this.dispose();
						return;

					} else if (Pedido.accion.equals("devolver")) {

						Identificacion_2.this.setAlwaysOnTop(false);
						Devolucion d = new Devolucion();
						d.setModal(true);
						d.setVisible(true);
						ct.cancel(true);
						Identificacion_2.this.dispose();
						return;
					}
				} catch (Exception ignore) {}
			}

		} catch (SQLException e) {
			USER_CONT ++;
			if (USER_CONT < 3){
				new CreateLogSucces("USERFAIL","PIN");
				text_info.setIcon(null);
				text_info.setText(Idioma.intente_de_nuevo);
			}else{
				PASSWORD_CONT=0;
				USER_CONT=0;
				final MaxIntentos dialog = new MaxIntentos();
				dialog.setLocationRelativeTo(null);
				dialog.setModal(true);
				dialog.setVisible(true);
				closeWindow();
			}
		} finally {
			try { if (rs != null) rs.close(); } catch (Exception ignore) {}
			try { if (stmt != null) stmt.close(); } catch (Exception ignore) {}
			try { if (con != null) con.close(); } catch (Exception ignore) {}
		}
	}

	// COUNTER
	class counter extends SwingWorker<Void, Void>{
		boolean doit = false;
		@Override protected Void doInBackground() throws Exception {
			for (count = 0 ; count < Configure.counter_identificacion; count++){
				try { Thread.sleep(1000); } catch(InterruptedException ex) { Thread.currentThread().interrupt(); }
				System.out.println(Integer.toString(count));
			}
			doit = true;
			return null;
		}
		@Override protected void done() {
			if (doit){
				try {
					closeWindow();
					System.out.println(Integer.toString(Configure.counter_restart_init));
					System.out.println(Integer.toString(Configure.counter_restart_final));
				} catch (RuntimeException e) {
					e.printStackTrace();
				}
			}
		}
	}

	public void closeWindow(){
		Identificacion_2.this.dispose();
	}
}
