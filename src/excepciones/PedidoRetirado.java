package excepciones;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Point;
import java.awt.Toolkit;

import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;

import java.awt.Font;
import java.awt.image.BufferedImage;

import javax.swing.SwingConstants;
import javax.swing.ImageIcon;

import configure.Configure;
import configure.Idioma;

public class PedidoRetirado extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	
	public PedidoRetirado() {
		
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
			contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
			getContentPane().add(contentPanel, BorderLayout.CENTER);
			contentPanel.setLayout(null);
		
			JLabel lblNewLabel = new JLabel(Idioma.pedidoRetirado_1);
			lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
			lblNewLabel.setFont(new Font("Arial", Font.ITALIC, 32));
			lblNewLabel.setBounds(172, 570, 736, 106);
			lblNewLabel.setForeground(new Color(218, 41, 28));
			contentPanel.add(lblNewLabel);
		
			JLabel lblNewLabel_1 = new JLabel(Idioma.pedidoRetirado_2);
			lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
			lblNewLabel_1.setFont(new Font("Arial", Font.ITALIC, 32));
			lblNewLabel_1.setBounds(292, 622, 496, 106);
			lblNewLabel_1.setForeground(new Color(218, 41, 28));
			contentPanel.add(lblNewLabel_1);
		
			JLabel lblNewLabel_2 = new JLabel("");
			lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
			lblNewLabel_2.setIcon(new ImageIcon((Idioma.logo_alcampo)));
			lblNewLabel_2.setBounds(183, 120, 714, 330);
			contentPanel.add(lblNewLabel_2);
	
	}
	
}


