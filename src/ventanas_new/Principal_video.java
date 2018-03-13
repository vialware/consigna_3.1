package ventanas_new;

import java.awt.Color;

import javax.swing.JFrame;

import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;

import javax.media.CannotRealizeException;
import javax.media.ControllerEvent;
import javax.media.ControllerListener;
import javax.media.EndOfMediaEvent;
import javax.media.Manager;
import javax.media.NoPlayerException;
import javax.media.Player;
import javax.media.RealizeCompleteEvent;
import javax.media.Time;
import javax.swing.JPanel;
import javax.swing.SwingWorker;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;








import configure.Configure;


public class Principal_video extends javax.swing.JFrame implements ControllerListener{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel video_panel;
	private counter_video co;
	private Player mediaPlayer;
	
	
	public static void main(String[] args) {	
		
		Principal_video frame = new Principal_video();	
		frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
		frame.setVisible(true);
		
			
	}
	
	
	public Principal_video (){
		
		super();
		
		/*
		 * Se inicia el contador del vídeo
		 * o se deja hasta que acabe, según el valor en el xml
		 */
		
		if (Configure.video_time > 0){
			
			co = new counter_video();
			co.execute();	
			
		}
			 
		
		
		// Sin bordes
				
		setUndecorated(true);
				
		
		// Transparent 16 x 16 pixel cursor image.
		
		BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);

		
		// Create a new blank cursor.
		
		Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(cursorImg, new Point(0, 0), "blank cursor");
				
		
		// Anulo el cursor	
		
		setCursor(blankCursor);	
		
		getContentPane().setBackground(Color.WHITE);
		getContentPane().setLayout(null);
		
		video_panel = new JPanel();
		video_panel.setBounds(0, 0, Configure.height_pixels, Configure.weigth_pixels);
		
		getContentPane().add(video_panel);
		video_panel.setLayout(null);
		
		setBackground(Color.WHITE);
		setBounds(0, 0, Configure.height_pixels, Configure.weigth_pixels/2);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		/*
		 * Cargamos el vídeo desde aquí de momento
		 */
		
		try {
		
			URL url = new URL (Configure.video_direction);
			Dimension d = new Dimension (video_panel.getWidth(),video_panel.getHeight());
			
			panelvideo(url,d);
		
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	
	public void panelvideo (URL url, Dimension d){
		
		mediaPlayer = null;
		
		
		try {
			
			Manager.setHint(Manager.LIGHTWEIGHT_RENDERER, true);
			mediaPlayer = Manager.createRealizedPlayer(url);
			Component video = mediaPlayer.getVisualComponent();
			video.setSize(d);
			video.setVisible(true);
			video.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
			
					
					if (Configure.pantalla_doble.equals("1")){
								
						//Se anula cuando para activar el listener
						
						if (Configure.video_time > 0){
							
							co.cancel(true);
							
						}	  
					
						/*
						 * Cargamos el panel de vídeo superior
						 */
						Principal_video_double.main(null);				
						
					}
							
					
					/*
					 * Cargamos el panel del usuario
					 */
					
					Principal p = new Principal();
					p.setModal(true); // añadido nuevo para descativar el puntero de arriba
					p.setVisible(true);
				//	p.setLocation(0, Configure.weigth_pixels - Configure.height_origin);
					p.setLocation(Configure.screen_position_weight, Configure.screen_position_height);
										
					
				}
			});
			
			video_panel.add(video);
			mediaPlayer.addControllerListener((ControllerListener) this);
			mediaPlayer.start();
			
		} catch (NoPlayerException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (CannotRealizeException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	

	public class counter_video extends SwingWorker<Void, Void>{
		
		boolean doit = false;
		int i;
		
		@Override
		 protected Void doInBackground() throws Exception {
			
			for (i = 0 ; i < Configure.video_time; i++){
				 
				 try {
					    Thread.sleep(1000);             
					} catch(InterruptedException ex) {
					    Thread.currentThread().interrupt();
					}	
				 
			System.out.println("Tiempo de vídeo: " + Integer.toString(i));
			 
			}		

			doit = true;
			return null;
		}

		 @Override
		 protected void done() {
		
			 if (doit){ 

				 try {

					reboot();
				
				 } catch (URISyntaxException | IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				 
			 }
		 }
	}
		
	
	public void reboot() throws URISyntaxException, IOException{
		
		// Dos tipos de reboot diferentes
		
		
		// Hace igual que el lsitener: reinicia a partir de un minuto determinado
		
		co = new counter_video();
		co.execute();
		mediaPlayer.setMediaTime(new Time(0));	    	
		mediaPlayer.start();
		

	}


	@Override
	public void controllerUpdate(ControllerEvent ce) {
		
	
		if (ce instanceof EndOfMediaEvent) {
	       		
			mediaPlayer.setMediaTime(new Time(0));	    	
			mediaPlayer.start();
	
		}
		
	}

}
