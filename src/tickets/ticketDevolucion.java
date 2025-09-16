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
import javax.swing.SwingConstants;

public class ticketDevolucion extends JDialog{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public static final JPanel contentPanel = new JPanel();

		public ticketDevolucion(String pedido, String tipoBulto, String Fecha, BufferedImage bufferedImage) {
		
			setUndecorated(true);
			BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
			Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(
					cursorImg, new Point(0, 0), "blank cursor");	
			setCursor(blankCursor);
		
			getContentPane().setBackground(Color.WHITE);
			setBounds(100, 100, 371, 406);
			getContentPane().setLayout(null);
			contentPanel.setBounds(0, 0, 410, 552);
			contentPanel.setBackground(Color.WHITE);
			contentPanel.setBorder(null);
			getContentPane().add(contentPanel);
			contentPanel.setLayout(null);
			
			JLabel lb_pedido = new JLabel("N\u00BA pedido: " + pedido);
			lb_pedido.setHorizontalAlignment(SwingConstants.LEFT);
			lb_pedido.setBounds(115, 178, 259, 26);
			lb_pedido.setForeground(Color.BLACK);
			lb_pedido.setFont(new Font("Arial", Font.PLAIN, 18));
			contentPanel.add(lb_pedido);
			
			JLabel lb_fecha = new JLabel(Fecha);
			lb_fecha.setHorizontalAlignment(SwingConstants.CENTER);
			lb_fecha.setForeground(Color.BLACK);
			lb_fecha.setFont(new Font("Arial", Font.PLAIN, 14));
			lb_fecha.setBounds(36, 515, 351, 26);
			contentPanel.add(lb_fecha);
			
			JLabel lblJustificanteDeEntrega = new JLabel("JUSTIFICANTE DE DEVOLUCIÓN");
			lblJustificanteDeEntrega.setFont(new Font("Arial", Font.PLAIN, 18));
			lblJustificanteDeEntrega.setHorizontalAlignment(SwingConstants.CENTER);
			lblJustificanteDeEntrega.setBounds(61, 46, 287, 14);
			contentPanel.add(lblJustificanteDeEntrega);
			
			JLabel lblNewLabel = new JLabel("Su devolución se ha realizado");
			lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
			lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
			lblNewLabel.setBounds(62, 92, 285, 26);
			contentPanel.add(lblNewLabel);
			
			JLabel lblCo = new JLabel("correctamente.");
			lblCo.setFont(new Font("Arial", Font.PLAIN, 18));
			lblCo.setBounds(145, 117, 119, 26);
			contentPanel.add(lblCo);
			
			JLabel lblDisponeDe = new JLabel("Dispone del albar\u00E1n de entrega dentro de una bolsa");
			lblDisponeDe.setFont(new Font("Tahoma", Font.PLAIN, 14));
			lblDisponeDe.setHorizontalAlignment(SwingConstants.CENTER);
			lblDisponeDe.setBounds(36, 287, 338, 26);
			contentPanel.add(lblDisponeDe);
			
			JLabel lblNewLabel_1 = new JLabel("en su pedido. Si desea consultar o imprimir el ticket");
			lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
			lblNewLabel_1.setFont(new Font("Arial", Font.PLAIN, 14));
			lblNewLabel_1.setBounds(36, 313, 338, 26);
			contentPanel.add(lblNewLabel_1);
			
			JLabel lblDeCompra = new JLabel("de compra puede hacerlo en");
			lblDeCompra.setFont(new Font("Arial", Font.PLAIN, 14));
			lblDeCompra.setHorizontalAlignment(SwingConstants.CENTER);
			lblDeCompra.setBounds(36, 338, 338, 26);
			contentPanel.add(lblDeCompra);
			
			JLabel lblAlcampo = new JLabel("ALCAMPO S.A");
			lblAlcampo.setFont(new Font("Arial", Font.PLAIN, 18));
			lblAlcampo.setHorizontalAlignment(SwingConstants.LEFT);
			lblAlcampo.setBounds(115, 215, 218, 26);
			contentPanel.add(lblAlcampo);
			
			JLabel lblWwwalimentacionalcampoes = new JLabel("www.alimentacion.alcampo.es");
			lblWwwalimentacionalcampoes.setFont(new Font("Arial", Font.BOLD, 14));
			lblWwwalimentacionalcampoes.setBounds(46, 363, 218, 26);
			contentPanel.add(lblWwwalimentacionalcampoes);
			
			JLabel lblEnElApartado = new JLabel("en el apartado");
			lblEnElApartado.setFont(new Font("Arial", Font.PLAIN, 14));
			lblEnElApartado.setBounds(262, 363, 112, 26);
			contentPanel.add(lblEnElApartado);
			
			JLabel lblMiCuenta = new JLabel("mi cuenta.");
			lblMiCuenta.setHorizontalAlignment(SwingConstants.CENTER);
			lblMiCuenta.setFont(new Font("Arial", Font.PLAIN, 14));
			lblMiCuenta.setBounds(160, 385, 90, 26);
			contentPanel.add(lblMiCuenta);
			@SuppressWarnings("unused")
			ImageIcon icon = new ImageIcon(bufferedImage);            
            setSize(410,552);
	
	}
}
