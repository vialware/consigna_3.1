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
import javax.media.Manager;
import javax.media.NoPlayerException;
import javax.media.Player;
import javax.swing.JPanel;

import configure.Configure;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


public class Principal_video_double extends javax.swing.JFrame {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel video_panel_top;
	private JPanel user_panel;
	
	
	
	public static void main(String[] args) {	
		
		Principal_video_double frame = new Principal_video_double();	
		frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
		frame.setVisible(true);
			
	}
	
	
	public Principal_video_double (){
		
		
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
		getContentPane().setLayout(null);
		
		setBackground(Color.BLACK);
		setBounds(0, 0, Configure.height_pixels, Configure.weigth_pixels/2);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		video_panel_top = new JPanel();
		video_panel_top.setBounds(0,0,Configure.height_pixels, Configure.weigth_pixels - Configure.height_origin);
		
		getContentPane().add(video_panel_top);
		video_panel_top.setLayout(null);
					
		
		
		/*
		 * Cargamos el vídeo desde aquí de momento
		 */
		
		try {
		
			URL url = new URL (Configure.video_direction);
			Dimension d = new Dimension (video_panel_top.getWidth(),video_panel_top.getHeight());
			
			panelvideo_all_screen(url,d);
		
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
	}
		
	
	public void panelvideo_all_screen (URL url, Dimension d){
		
		//Player mediaPlayer = null;	
		
		try {
			
			Manager.setHint(Manager.LIGHTWEIGHT_RENDERER, true);
			Player mediaPlayer = Manager.createRealizedPlayer(url);
			Component video = mediaPlayer.getVisualComponent();
			video.setSize(d);
			video.setVisible(true);
			video.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
				
					//--
				
				}
			});
			video_panel_top.add(video);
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

}
