package ventanas;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingWorker;
import configure.Configure;
import configure.Idioma;
import configure.LanguageCharger;
import excepciones.Ayuda;
import objetos.Pedido;
import javax.swing.SwingConstants;

public class Principal_64_bits extends JDialog {

	private static final long serialVersionUID = 1L;
	public static counter co;


	public static void main(String[] args) {
		
		try {
			
			Principal_64_bits dialog = new Principal_64_bits();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}



	public Principal_64_bits() {
	
		co = new counter();
		co.execute();
		
		setBounds(Configure.screen_position_weight,Configure.screen_position_height,Configure.weigth_aplicacion, Configure.height_aplicacion);
//		setBounds(0,0,1080,1920);
		
		setUndecorated(true);
		setModal(true);

		BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
		Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(cursorImg, new Point(0, 0), "blank cursor");
		setCursor(blankCursor);
		
		{
			JLabel retirar = new JLabel("");
			retirar.setBounds(108, 646, 398, 662);
			retirar.addMouseListener(new MouseAdapter() {
			
				@Override
				public void mouseClicked(MouseEvent arg0) {
										
				// Cerrando el hilo de reinicio
				
					co.cancel(true);
									
					Pedido.accion = "retirar";
					
					/**
					Identificacion panel = new Identificacion();
					panel.setVisible(true);
					panel.setAlwaysOnTop(true);	
					**/
					
					// Nueva versión de un solo identificador.
					
					Identificacion_2 panel = new Identificacion_2();
					panel.setVisible(true);
					panel.setAlwaysOnTop(true);
					
					
					Principal_64_bits.this.dispose();
					
				}
			});
			
			JLabel devolver = new JLabel("");
			devolver.setBounds(569, 638, 398, 670);
			devolver.addMouseListener(new MouseAdapter() {
				
				@Override
				public void mouseClicked(MouseEvent arg0) {
					
				// Cerrando el hilo de reinicio
					
					co.cancel(true);
		
					Pedido.accion = "devolver";
					Identificacion panel = new Identificacion();
					panel.setVisible(true);
					panel.setAlwaysOnTop(true);
					
					Principal_64_bits.this.dispose();
					
				}
			});

			getContentPane().setLayout(null);
			getContentPane().add(retirar);
			getContentPane().add(devolver);
			
		
			
			JLabel label = new JLabel("");
			label.setHorizontalAlignment(SwingConstants.CENTER);
	//		label.setIcon(new ImageIcon(Principal_64_bits.class.getResource("/images/panel_bienvenida.png")));
			label.setIcon(new ImageIcon(Idioma.panel_bienvenida));
			
			label.setBounds(Configure.screen_position_weight,Configure.screen_position_height,Configure.weigth_aplicacion, Configure.height_aplicacion);
	//		label.setBounds(0,0,1080,1920);
			
			getContentPane().add(label);
			
			JPanel panel_help = new JPanel();
			panel_help.setBounds(835, 1743, 170, 177);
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
					ay.setVisible(true);
					
					close();
					
				}	
			});
			panel_help.add(label_help);
		}
		
		JLabel flag_spain = new JLabel("");
		flag_spain.setBounds(56, 1815, 205, 205);
		flag_spain.setIcon(new ImageIcon(Principal_64_bits.class.getResource("/images/flag_sp.png")));
		flag_spain.setHorizontalAlignment(SwingConstants.CENTER);
		getContentPane().add(flag_spain);
		
		flag_spain.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				changeIdiomaIBG("castellano");
				
			}
		});

		
		JLabel flag_catalan = new JLabel("");
		flag_catalan.setBounds(315, 1815, 205, 205);
//		flag_catalan.setIcon(new ImageIcon(Principal_64_bits.class.getResource("/images/flag_ct.png")));
		flag_catalan.setIcon(new ImageIcon(Principal_64_bits.class.getResource("/images/flag_in.png")));

		getContentPane().add(flag_catalan);
		flag_catalan.setHorizontalAlignment(SwingConstants.CENTER);
		flag_catalan.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

//				changeIdiomaIBG("catalan");
				changeIdiomaIBG("english");

				
			}
		});
		
		
		
		JLabel flag_gb = new JLabel("");
		flag_gb.setBounds(585, 1815, 205, 205);
		flag_gb.setIcon(new ImageIcon(Principal_64_bits.class.getResource("/images/flag_in.png")));
		flag_gb.setHorizontalAlignment(SwingConstants.CENTER);
		getContentPane().add(flag_gb);
		
		flag_gb.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				changeIdiomaIBG("english");	
			}
		});
		
		
	//  flag_catalan.setIcon(new ImageIcon("C:\\Program Files\\consigna_3.1\\resources\\Catal�n\\flag.png"));
	/**	
		JLabel flag_france = new JLabel("");
		flag_france.setBounds(550, 1815, 105, 105);
		getContentPane().add(flag_france);
		flag_france.setHorizontalAlignment(SwingConstants.CENTER);
		flag_france.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				changeIdiomaIBG("francais");	
			}
		});
		
	**/		
	//	flag_france.setIcon(new ImageIcon("C:\\Program Files\\consigna_3.1\\resources\\Franc�s\\flag.png"));
	
	}
	
	public class counter extends SwingWorker<Void, Void>{
		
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
				 
			System.out.println("Reiniciando: " + Integer.toString(i));
			 
			}		
			
			doit = true;	
			return null;
		}

		 @Override
		 protected void done() {
			 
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
		 final File currentJar = new File("C:/Program Files/consigna_3.1/consigna_3.1.jar");
		 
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

	public void close(){
		
		co.cancel(true);
		Configure.counter_restart_init = 0;
		Principal_64_bits.this.dispose();
		
		if (Configure.double_screen.equals("1")){
			
						
		}
								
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
			 
						 
			 Principal_64_bits.this.dispose();
			 
			 Principal_64_bits p = new Principal_64_bits();
			 p.setVisible(true);
			 				 
			 
		 }
		};
		
		sw.execute();
		co.cancel(true);
	}

}
