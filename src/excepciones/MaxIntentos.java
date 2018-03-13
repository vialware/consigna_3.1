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
import javax.swing.SwingWorker;

import javax.swing.JLabel;

import java.awt.image.BufferedImage;

import javax.swing.ImageIcon;

import configure.Configure;
import configure.Idioma;
import ventanas_new.Principal;


public class MaxIntentos extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private static MaxIntentos dialog;
	private static counter ct;

		
		public MaxIntentos() {
			
			// COMINZA COUNTER
			
			ct = new counter();
			ct.execute();
					
			// ---------------
		
			setUndecorated(true);
			BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
			Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(
					cursorImg, new Point(0, 0), "blank cursor");	
			setCursor(blankCursor);
		
			getContentPane().setBackground(Color.WHITE);
	//		setBounds(0,Configure.weigth_pixels - Configure.height_origin,Configure.weight_origin, Configure.height_origin);
			setBounds(Configure.screen_position_weight,Configure.screen_position_height,Configure.weight_origin, Configure.height_origin);
			getContentPane().setLayout(new BorderLayout());
			contentPanel.setBackground(Color.WHITE);
			getContentPane().add(contentPanel, BorderLayout.CENTER);
			contentPanel.setLayout(null);
		
		
			JLabel lblNewLabel_2 = new JLabel("");
			lblNewLabel_2.setIcon(new ImageIcon(Idioma.max_intentos));
			lblNewLabel_2.setBounds(0,0,Configure.weight_origin, Configure.height_origin);
			contentPanel.add(lblNewLabel_2);
			
			JPanel panel_exit = new JPanel();
			panel_exit.setBounds(974, 780, 106, 84);
			contentPanel.add(panel_exit);
			panel_exit.setLayout(null);
			
			JLabel label_exit = new JLabel("");
			label_exit.setBounds(0, 0, 123, 98);
			panel_exit.add(label_exit);
			label_exit.addMouseListener(new MouseAdapter() {
				
				@Override
				public void mouseClicked(MouseEvent arg0) {
 
					// MaxIntentos.this.dispose();
					
				}	
			});
	
	}
		

		class counter extends SwingWorker<Void, Void>{
			
			@Override
			 protected Void doInBackground() throws Exception {
				
				for (int i = 0 ; i < Configure.counter_maximointentos; i++){
					 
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
				
				 MaxIntentos.this.dispose();
				 
			 }
		}

}
