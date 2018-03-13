package excepciones;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Point;
import java.awt.Toolkit;

import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JLabel;

import java.awt.image.BufferedImage;

import javax.swing.ImageIcon;

import configure.Configure;
import configure.Idioma;

public class Completado extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();

	
		public Completado() {
		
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
			lblNewLabel_2.setIcon(new ImageIcon(Idioma.completado));
			lblNewLabel_2.setBounds(0, 0, Configure.weight_origin, Configure.height_origin);
			contentPanel.add(lblNewLabel_2);
			
	
	}
}
