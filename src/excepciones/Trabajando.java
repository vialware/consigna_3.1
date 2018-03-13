package excepciones;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingWorker;

import java.awt.image.BufferedImage;

import javax.swing.ImageIcon;

import ventanas_new.Principal;
import configure.Configure;
import configure.Idioma;
import excepciones.Ayuda.counter;

public class Trabajando extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	public int count = 0;
	private counter co;
	
		public Trabajando() {
			
			//----------------
			
			co = new counter();
			co.execute();
			
			//----------------
			
			setUndecorated(true);
			BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
			Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(
					cursorImg, new Point(0, 0), "blank cursor");	
			setCursor(blankCursor);
		
			getContentPane().setBackground(Color.WHITE);
		//	setBounds(0,Configure.weigth_pixels - Configure.height_origin,Configure.weight_origin, Configure.height_origin);
			setBounds(Configure.screen_position_weight,Configure.screen_position_height,Configure.weight_origin, Configure.height_origin);
			getContentPane().setLayout(new BorderLayout());
			contentPanel.setBackground(Color.WHITE);
			getContentPane().add(contentPanel, BorderLayout.CENTER);
			contentPanel.setLayout(null);
		
		
			JLabel lblNewLabel_2 = new JLabel("");
			lblNewLabel_2.setIcon(new ImageIcon((Idioma.trabajando)));
			lblNewLabel_2.setBounds(0, 0, Configure.weight_origin, Configure.height_origin);
			contentPanel.add(lblNewLabel_2);
			
			JPanel panel_help = new JPanel();
			panel_help.setBounds(0, 781, 101, 83);
			contentPanel.add(panel_help);
			panel_help.setLayout(null);
			
			JLabel label_help = new JLabel("");
			label_help.setBounds(0, 0, 123, 98);
			label_help.addMouseListener(new MouseAdapter() {
				
				@Override
				public void mouseClicked(MouseEvent arg0) {

					count = 0;
					co.cancel(true);
					Trabajando.this.dispose();
					
					Ayuda ay = new Ayuda();
					ay.setModal(true);
					ay.setVisible(true);
					
				}	
			});
			panel_help.add(label_help);
			
			JPanel panel_exit = new JPanel();
			panel_exit.setBounds(1156, 926, 123, 98);
			contentPanel.add(panel_exit);
			panel_exit.setLayout(null);
			
			JLabel label_exit = new JLabel("");
			label_exit.setBounds(0, 0, 123, 98);
			panel_exit.add(label_exit);
			
			label_exit.addMouseListener(new MouseAdapter() {
				
				@Override
				public void mouseClicked(MouseEvent arg0) {

					co.cancel(true);
					Trabajando.this.dispose();
					
				}	
			});
			
	}
		
	// COUNTER
		
		class counter extends SwingWorker<Void, Void>{
			
			@Override
			 protected Void doInBackground() throws Exception {
				
				for (count = 0 ; count < Configure.counter_ayuda; count++){
					 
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
				
				 closeWindow();
				 
			 }
		}
		
	
		public void closeWindow(){
			
			co.cancel(true);
			
			Principal.co = new Principal.counter();
			Principal.co.execute();
			
			Trabajando.this.dispose();
			
		}
		
}
