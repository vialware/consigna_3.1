package ventanas_new;

import configure.LanguageCharger;

import javax.naming.Context;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingWorker;

import configure.Configure;
import configure.Idioma;
import excepciones.Ayuda;
import excepciones.Trabajando;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Point;
import java.awt.Toolkit;

import objetos.Pedido;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;

public class Principal extends JDialog{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public static counter co;
	private static String[] args;
	public static Principal frame;
	
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {	
								
		frame = new Principal();	
		frame.setVisible(true);
			
	}

	/**
	 * Create the application.
	 */
	
	public Principal() {
		
		// Iniciando el contador de reinicio
		
		co = new counter();
		co.execute();
				
		
		// Sin bordes
		setUndecorated(true);
		
		// Transparent 16 x 16 pixel cursor image.
		BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);

		// Create a new blank cursor.
		Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(
		    cursorImg, new Point(0, 0), "blank cursor");
		
		// Anulo el cursor	
		setCursor(blankCursor);	
	
		getContentPane().setBackground(Color.WHITE);
		setBackground(Color.WHITE);
	//	setBounds(0,Configure.weigth_pixels - Configure.height_origin,Configure.weight_origin, Configure.height_origin);
		setBounds(Configure.screen_position_weight,Configure.screen_position_height,Configure.weight_origin, Configure.height_origin);
			
	//	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JLabel retirar = new JLabel("");
		retirar.setBounds(103, 349, 432, 515);
		retirar.addMouseListener(new MouseAdapter() {
		
			@Override
			public void mouseClicked(MouseEvent arg0) {
				
				Principal.this.setModal(false);
				
				// Cerrando el hilo de reinicio
				co.cancel(true);
								
				Pedido.accion = "retirar";
				Identificacion panel = new Identificacion();
		//		panel.setLocation(0,Configure.weigth_pixels - Configure.height_origin);
				panel.setLocation(Configure.screen_position_weight,Configure.screen_position_height);
				panel.setVisible(true);
				
			}
		});
		
		JLabel devolver = new JLabel("");
		devolver.setBounds(545, 349, 432, 515);
		devolver.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {
				
				Principal.this.setModal(false);
				
				// Cerrando el hilo de reinicio
				co.cancel(true);
				
				Trabajando trabajando = new Trabajando();
			//	trabajando.setLocation(0, Configure.weigth_pixels - Configure.height_origin);
				trabajando.setLocation(Configure.screen_position_weight, Configure.screen_position_height);
				trabajando.setModal(true);
				trabajando.setVisible(true);
				
			}
		});

		getContentPane().setLayout(null);
		getContentPane().add(retirar);
		getContentPane().add(devolver);
		
		JPanel panel_banderas_izquierdo = new JPanel();
		panel_banderas_izquierdo.setBackground(Color.WHITE);
		panel_banderas_izquierdo.setBounds(800, 10, 280, 70);
		getContentPane().add(panel_banderas_izquierdo);
		panel_banderas_izquierdo.setLayout(null);
		
		JLabel flag_spain = new JLabel("");
		flag_spain.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				changeIdiomaIBG("castellano");
				
			}
		});
		flag_spain.setIcon(new ImageIcon("C:\\Program Files\\consigna_3.0\\resources\\Castellano\\flag.png"));
		flag_spain.setBounds(0, 0, 60, 60);
		panel_banderas_izquierdo.add(flag_spain);
		
		JLabel flag_gb = new JLabel("");
		flag_gb.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				changeIdiomaIBG("english");	
			}
		});
		flag_gb.setIcon(new ImageIcon("C:\\Program Files\\consigna_3.0\\resources\\Inglés\\flag.png"));
		flag_gb.setBounds(70, 0, 60, 60);
		panel_banderas_izquierdo.add(flag_gb);
		
		JLabel flag_france = new JLabel("");
		flag_france.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				changeIdiomaIBG("francais");	
			}
		});
		flag_france.setIcon(new ImageIcon("C:\\Program Files\\consigna_3.0\\resources\\Francés\\flag.png"));
		flag_france.setBounds(140, 0, 60, 60);
		panel_banderas_izquierdo.add(flag_france);
		
	
		JLabel flag_catalan = new JLabel("");
		flag_catalan.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				changeIdiomaIBG("catalán");	
			}
		});
		flag_catalan.setIcon(new ImageIcon("C:\\Program Files\\consigna_3.0\\resources\\Catalán\\flag.png"));
		flag_catalan.setBounds(210, 0, 60, 60);
		panel_banderas_izquierdo.add(flag_catalan);
		
	
		
		JLabel label = new JLabel("");
		label.setIcon(new ImageIcon((Idioma.panel_bienvenida)));
		
		label.setBounds(0, 0, 1080, 864);
		getContentPane().add(label);
		
		JPanel panel_help = new JPanel();
		panel_help.setBounds(0, 781, 101, 83);
		getContentPane().add(panel_help);
		panel_help.setLayout(null);
		
		JLabel label_help = new JLabel("");
		label_help.setBounds(0, 0, 123, 98);
		label_help.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent arg0) {

				co.cancel(true);
				
				Ayuda ay = new Ayuda();				
				ay.setModal(true);
			//	ay.setLocation(0,Configure.weigth_pixels - Configure.height_origin);
				ay.setLocation(Configure.screen_position_weight,Configure.screen_position_height);
				ay.setVisible(true);
				
			}	
		});
		panel_help.add(label_help);
		
	}
	

	public static class counter extends SwingWorker<Void, Void>{
		
		boolean doit = false;
		int i;
		
		@Override
		 protected Void doInBackground() throws Exception {
			
			for (i = Configure.counter_restart_init ; i < Configure.counter_restart_final; i++){
				 
				 try {
					    Thread.sleep(1000);             
					} catch(InterruptedException ex) {
					    Thread.currentThread().interrupt();
					}	
				 
			System.out.println("Reinicio de Sistema: " + Integer.toString(i));
			 
			}		
			
			doit = true;	
			return null;
		}

		 @Override
		 protected void done() {
			
			Configure.counter_restart_init = i;
			 
			if (doit){
			 
				try {
					
					if (Configure.reinicio.equals("shutdown")){
						
						shutdown();
						
					}
					
					if (Configure.reinicio.equals("reboot")){
						
						reboot();
						
					}
					
					if (Configure.reinicio.equals("close")){
						
						close();
																		
					}
					
				} catch (RuntimeException | IOException | URISyntaxException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}	
			}
		 }
	}
	
		
	public static void shutdown() throws RuntimeException, IOException {
	 
	    Runtime.getRuntime().exec("shutdown.exe -r -t 0");
	    System.exit(0);
	
	}
	
	
	public static void reboot() throws URISyntaxException, IOException{
		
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


	public static void close(){
		
		Configure.counter_restart_init = 0;
		
		
	}
	
	
	public void changeIdioma(String idioma){
				
		Configure.selected_language = idioma;
		Configure.counter_restart_init = 0;

		try {
			
			LanguageCharger lc = new LanguageCharger();		
			lc.getFromConfigure(idioma);
														
		} catch (Exception re) {
		
		}
		
	}
	

	public void changeIdiomaIBG(String idioma){
				
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
		 @Override
		 protected Void doInBackground() throws Exception {

			 
			// Cerrando el hilo de reinicio
			 co.cancel(true);
			 
			 changeIdioma(idioma);
			 
			 
		 return null;
		
		 }

		 @Override
		 protected void done() {
			 
			 Principal p = new Principal();
		//	 p.setLocation(0, Configure.weigth_pixels - Configure.height_origin);
			 p.setLocation(Configure.screen_position_weight, Configure.screen_position_height);
			 p.setModal(true);
			 p.setVisible(true);
			 
			 
			 Principal.this.setModal(false);	 
			 Principal.this.dispose();
			 
		 }
		};
		sw.execute();
		co.cancel(true);
	}	

}
