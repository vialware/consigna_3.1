package tickets;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class qrDialog extends JDialog{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public static final JPanel contentPanel = new JPanel();
	public static JLabel lb_qr;

		public qrDialog(String pedido, String tipoBulto, String Fecha, BufferedImage bufferedImage) {
		
			setUndecorated(true);
			BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
			Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(
					cursorImg, new Point(0, 0), "blank cursor");	
			setCursor(blankCursor);
		
			getContentPane().setBackground(Color.WHITE);
			setBounds(100, 100, 371, 406);
			getContentPane().setLayout(null);
			contentPanel.setBounds(0, 0, 410, 443);
			contentPanel.setBackground(Color.WHITE);
			contentPanel.setBorder(null);
			getContentPane().add(contentPanel);
			contentPanel.setLayout(null);
			
			JLabel lb_pedido = new JLabel("Pedido: " + pedido);
			lb_pedido.setBounds(10, 11, 351, 26);
			lb_pedido.setForeground(new Color(218, 41, 28));
			lb_pedido.setFont(new Font("Arial", Font.BOLD, 20));
			contentPanel.add(lb_pedido);
			
			JLabel lb_bulto = new JLabel("Tipo de Bulto: " + tipoBulto);
			lb_bulto.setForeground(new Color(218, 41, 28));
			lb_bulto.setFont(new Font("Arial", Font.BOLD, 20));
			lb_bulto.setBounds(10, 48, 351, 26);
			contentPanel.add(lb_bulto);
			
			JLabel lb_fecha = new JLabel("Fecha: " + Fecha);
			lb_fecha.setForeground(new Color(218, 41, 28));
			lb_fecha.setFont(new Font("Arial", Font.BOLD, 20));
			lb_fecha.setBounds(10, 85, 351, 26);
			contentPanel.add(lb_fecha);
			
			lb_qr = new JLabel("");
			lb_qr.setBounds(70, 134, 250, 250);
			ImageIcon icon = new ImageIcon(bufferedImage);            
            setSize(410,443);
            lb_qr.setIcon( icon ); 
			contentPanel.add(lb_qr);
	
	}
}
