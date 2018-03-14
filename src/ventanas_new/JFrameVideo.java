package ventanas_new;

 
import java.io.File;
import javax.swing.JPanel;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javax.swing.border.LineBorder;
import java.awt.SystemColor;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class JFrameVideo extends JFrame {

   
	private static final long serialVersionUID = 1L;
	private final JFXPanel jfxPanel = new JFXPanel();    
	private JPanel panel_video;
	private JPanel panel_letreros;
	private JPanel panel_info;
//	private String video_Source = "../home/pi/Videos";
	private String video_Source = "C:\\Program Files\\consigna_3.1\\resources\\video.mp4";
	private JPanel panel_carniceria_titulo;
	private JLabel icono_pescado;
	private JLabel titulo_pescaderia;
	private JPanel panel_titulo_turno;
	private JLabel label;
        
    
	public static void main (String args[]) {
		
		JFrameVideo jf = new JFrameVideo();
		jf.setVisible(true);
		
	}	
	
	
    public JFrameVideo() {

        setResizable(false);
        setLocationRelativeTo(null);
        setBounds(0,0,1920,1080);
        
        JPanel jPanel1 = new JPanel();
        jPanel1.setBackground(SystemColor.desktop);
        jPanel1.setBounds(0,0,1920,1080);
        jPanel1.setLayout(null);
        
        panel_video = new JPanel();
        panel_video.setBorder(new LineBorder(new java.awt.Color(153, 180, 209), 0, true));
        panel_video.setBounds(5, 281, 1331, 765);
        jPanel1.add(panel_video);
        panel_video.setLayout(null);
        jfxPanel.setBounds(22, 11, 1299, 726);
        panel_video.add(jfxPanel);
        
        
        getContentPane().add(jPanel1);
        
        panel_letreros = new JPanel();
        panel_letreros.setBorder(new LineBorder(SystemColor.activeCaption, 2, true));
        panel_letreros.setBounds(5, 5, 1331, 272);
        jPanel1.add(panel_letreros);
        panel_letreros.setLayout(null);
        
        panel_carniceria_titulo = new JPanel();
        panel_carniceria_titulo.setBackground(new java.awt.Color(244, 164, 96));
        panel_carniceria_titulo.setBounds(3, 5, 1325, 128);
        panel_letreros.add(panel_carniceria_titulo);
        panel_carniceria_titulo.setLayout(null);
        
        JLabel icono_carne = new JLabel("");
        icono_carne.setIcon(new ImageIcon(JFrameVideo.class.getResource("/images/Meat_44345.png")));
        icono_carne.setBounds(15, 0, 128, 128);
        panel_carniceria_titulo.add(icono_carne);
        
        JLabel titulo_carniceria = new JLabel("CARNICER\u00CDA");
        titulo_carniceria.setForeground(new java.awt.Color(160, 82, 45));
        titulo_carniceria.setFont(new Font("Arial", Font.PLAIN, 110));
        titulo_carniceria.setHorizontalAlignment(SwingConstants.CENTER);
        titulo_carniceria.setBounds(161, 0, 1160, 128);
        panel_carniceria_titulo.add(titulo_carniceria);
        
        JPanel panel = new JPanel();
        panel.setBackground(new java.awt.Color(173, 216, 230));
        panel.setBounds(3, 138, 1325, 128);
        panel_letreros.add(panel);
        panel.setLayout(null);
        
        icono_pescado = new JLabel("");
        icono_pescado.setIcon(new ImageIcon(JFrameVideo.class.getResource("/images/Fish_Food_icon-icons.com_68747.png")));
        icono_pescado.setBounds(15, 0, 128, 128);
        panel.add(icono_pescado);
        
        titulo_pescaderia = new JLabel("PESCADER\u00CDA");
        titulo_pescaderia.setForeground(new java.awt.Color(112, 128, 144));
        titulo_pescaderia.setFont(new Font("Arial", Font.PLAIN, 110));
        titulo_pescaderia.setHorizontalAlignment(SwingConstants.CENTER);
        titulo_pescaderia.setBounds(161, 0, 1160, 128);
        panel.add(titulo_pescaderia);
        
        panel_info = new JPanel();
        panel_info.setBorder(new LineBorder(SystemColor.activeCaption, 2, true));
        panel_info.setBounds(1340, 5, 570, 1041);
        jPanel1.add(panel_info);
        panel_info.setLayout(null);
        
        panel_titulo_turno = new JPanel();
        panel_titulo_turno.setBackground(new java.awt.Color(233, 150, 122));
        panel_titulo_turno.setBounds(0, 0, 570, 102);
        panel_info.add(panel_titulo_turno);
        panel_titulo_turno.setLayout(null);
        
        label = new JLabel("TURNO");
        label.setBounds(0, 0, 570, 102);
        panel_titulo_turno.add(label);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setForeground(new java.awt.Color(165, 42, 42));
        label.setFont(new Font("Arial", Font.BOLD, 70));
        label.setBackground(new java.awt.Color(205, 92, 92));
        
        
        createScene();
   
    }

    private void createScene(){
    	
        Platform.runLater(new Runnable() {
             @Override
             public void run() {    
            	 
                File file = new File(video_Source);                                  
                    MediaPlayer oracleVid = new MediaPlayer(                                       
                        new Media(file.toURI().toString())
                    );

                    jfxPanel.setScene(new Scene(new Group(new MediaView(oracleVid))));                    
                    oracleVid.setVolume(0.7);
                    oracleVid.setCycleCount(MediaPlayer.INDEFINITE);
                    oracleVid.play();
             }
        });
  
    }  
    }
