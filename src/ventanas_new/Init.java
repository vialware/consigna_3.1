package ventanas_new;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.net.URLConnection;
import java.sql.SQLDataException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JProgressBar;
import javax.swing.SwingWorker;

import configure.Configure;
import configure.ConfigureCharger_SERVER;
import configure.ConfigureCharger_XML;
import configure.Idioma;
import utilities.HttpUtility;
import ventanas_new.Principal.counter;
import configure.LanguageCharger;


public class Init extends JFrame {
	public Init() {
	}

	private static String respuesta;

	public static void main ( String args[]) throws IOException{
						
			secondPlaneConfigure_Server(args);
						
	}
	
	
	public static void secondPlaneConfigure_Server (String args[]){

		
		final JDialog dlgProgress = new JDialog(null, null, null);
		
		JProgressBar pbProgress = new JProgressBar(0,50);
		pbProgress.setIndeterminate(true);
		pbProgress.setBackground(Color.WHITE);
		pbProgress.setForeground(new Color(255, 140, 0));
		
		dlgProgress.setUndecorated(true);
		dlgProgress.getContentPane().add(BorderLayout.CENTER, pbProgress);
		dlgProgress.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
		dlgProgress.setSize(100, 20);
		dlgProgress.setLocationRelativeTo(null);
		dlgProgress.setModal(true);           

		
		SwingWorker<Void, Void> sw = new SwingWorker<Void, Void>() {
		
			@Override
		
			protected Void doInBackground() throws Exception {
					
				
				try {
						
					ConfigureCharger_XML con = new ConfigureCharger_XML();
					con.getFromConfigure();	

					
					readURL();
					
					System.out.println(respuesta);
										
					if (readURL() && respuesta.equals("PENDIENTE")){
						
						System.out.println("Nueva configuración del Servidor");
						
						ConfigureCharger_SERVER con2 = new ConfigureCharger_SERVER();
						con2.getFromConfigure();
					
						sendPost();
						
					}
					
					else {
						
			        	System.out.println("No existen configuraciones nuevas");
					
					}
							
								
				} catch ( Exception a) {
						
					
					
				}
			
			
			
			
				try {
				
					LanguageCharger lc = new LanguageCharger();		
					lc.getFromConfigure(Configure.selected_language);				
					
				} catch (Exception e) {
				
				// Se debe escribir un dialogo que diga que no se ha podido cargar la conexión de la consigna
				// Habría que depurarlo por tipo de error
				
			}				
			
				return null;
		
			}
	 
			@Override
			protected void done() {

				Principal_video.main(args);
				
							 
			}
		};	
		sw.execute(); 
		
	}
	

	public static String sendPost() throws IOException{
		
        // Sending POST request
		
		String respuesta = "";
   
		Map<String, String> params = new HashMap<String, String>();
        
        String requestURL = Configure.serverPost_write_state_CONSIGNA;
        params.put("state", "PENDIENTE_no");
        
   
         
        try {
          
        	HttpUtility.sendPostRequest(requestURL, params);
        
            String[] response = HttpUtility.readMultipleLinesRespone();
            for (String line : response) {
            		
            		System.out.println(line);
                    respuesta = respuesta + line;  		

            }
            
            return respuesta;
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        HttpUtility.disconnect();	
        return respuesta;
		
	}
	
	
	public static boolean readURL() throws IOException {
		
		final URL url;
		
		try {
	    	
	        url = new URL(Configure.consigna_state);
	        final URLConnection conn = url.openConnection();
	        conn.connect();
	        
	        BufferedReader in = new BufferedReader(new InputStreamReader(url.openStream()));
	        
	        String inputLine;
	        
	        while ((inputLine = in.readLine()) != null)
	          
	        	respuesta = inputLine;
	        
	        in.close();
	  	        
	        return true;
	    
	    } catch (MalformedURLException e) {
	    
	    	throw new RuntimeException(e);
	    
	    } catch (IOException e) {
	     
	    	return false;
	    
	    }
        		
	}	

}
