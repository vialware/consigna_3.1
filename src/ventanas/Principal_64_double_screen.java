package ventanas;

import java.io.File;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javax.swing.JFrame;
import configure.Configure;

public class Principal_64_double_screen extends JFrame {
  
	private static final long serialVersionUID = 1L;
	private final JFXPanel jfxPanel = new JFXPanel();   
    
	public static void main (String args[]) {
				
		Principal_video_64 jf = new Principal_video_64();
		jf.setVisible(true);
		
	}	
	
    public Principal_64_double_screen() {
 
        setResizable(false);
        setLocationRelativeTo(null);
        setBounds(0,0,Configure.weight_double_screen,Configure.height_double_screen);
        setUndecorated(true);
        jfxPanel.setBounds(0, 0, Configure.weight_double_screen, Configure.height_double_screen);
        
        getContentPane().add(jfxPanel);
           
        createScene_1();   
                
    }
    
    private void createScene_1(){ 
            	 
       File file = new File(Configure.video_direction);                                                            
     
       MediaPlayer oracleVid = new MediaPlayer(new Media(file.toURI().toString()));
             
       MediaView mediaview = new MediaView(oracleVid);
       
       mediaview.setFitWidth(Configure.weight_simple_screen);
               
       mediaview.setFitHeight(Configure.height_simple_screen);              
       
       
       Scene scene = new Scene(new Group(mediaview));       
       jfxPanel.setScene(scene);     
       oracleVid.setVolume(0.7);                          
       oracleVid.setCycleCount(MediaPlayer.INDEFINITE);                         
       oracleVid.play();

         
    }    
 
}
