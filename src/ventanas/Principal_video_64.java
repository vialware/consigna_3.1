package ventanas;


import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javafx.embed.swing.JFXPanel;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import logs.CreateLogComercio_pedido;
import objetos.Pedido;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingWorker;

import configure.Configure;

public class Principal_video_64 extends JFrame {
  
	private static final long serialVersionUID = 1L;
	private final JFXPanel jfxPanel = new JFXPanel();   
    
	public static void main (String args[]) {
				
		Principal_video_64 jf = new Principal_video_64();
		jf.setVisible(true);
		
	}	
	
    public Principal_video_64() {
 
        setResizable(false);
        setLocationRelativeTo(null);
        setBounds(0,0,Configure.weight_simple_screen,Configure.height_simple_screen); 
        setUndecorated(true);
        getContentPane().add(jfxPanel);
           
        createScene_1();  
        
        
        /**
         * Se parametriza aquí la lectura del semáforo en la web
         * para la entrega sin contacto.
         * 
         * - Si está activo o no.
         * - Los segundos de lectura.
         * - Dónde debe leer.
         * 
         */
        
        	// new nuevoPedido().execute();
        
       
    }
    
    private void createScene_1(){ 
            	 
       File file = new File(Configure.video_direction);   
       
       System.out.println(Configure.video_direction);
     
       MediaPlayer oracleVid = new MediaPlayer(new Media(file.toURI().toString()));
             
       MediaView mediaview = new MediaView(oracleVid);
       	
       mediaview.setFitWidth(Configure.weight_simple_screen);
       
       mediaview.setFitHeight(Configure.height_simple_screen);
                  
       mediaview.setOnMouseClicked(new EventHandler<MouseEvent>(){

		@Override
		public void handle(MouseEvent event) {
						
			if (Configure.double_screen.equals("0")){
				
				Principal_64_bits p = new Principal_64_bits();
				p.setVisible(true);			
				p.setAlwaysOnTop(true); 
				p.setModal(true);
				
			}
			
			if (Configure.double_screen.equals("1")){
				
				Principal_64_double_screen e = new Principal_64_double_screen();
				e.setVisible(true);			
				e.setAlwaysOnTop(true);
				
			}
						
		}
    		             	             
       });      
                     
       Scene scene = new Scene(new Group(mediaview));       
       jfxPanel.setScene(scene);     
       oracleVid.setVolume(0.7);                          
       oracleVid.setCycleCount(MediaPlayer.INDEFINITE);                         
       oracleVid.play();

         
    }  
    

    class nuevoPedido extends SwingWorker<Void, Void>{
		
		boolean doit = false;
		
		@Override
		 protected Void doInBackground() throws Exception {
			
			 for (int i = 0; i<5 ; i++) {
		        	
		        	String conectarBaseDatos = "";
		        	
		        	System.out.println("Consultando para entrega sin contacto... "+i+"\n");
		        	
		        	try {
						conectarBaseDatos = readURL();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
		        	
		        	
		        	if (conectarBaseDatos.equals("nuevo")) {
		        		
		        		System.out.print("Hay un nuevo pedido para recoger\n");
		        		openSinContacto();
		        				        		        		
		        	}
		        	
		        	
		        	try {
						Thread.sleep(15000);    
					} catch(InterruptedException ex) {
						Thread.currentThread().interrupt();
					}
		        	
		       	i = 0;
		        	
		       }
			return null;
		 
		}

		 @Override
		 protected void done() {
			
			
			 
		 }
		 
	}
       
    public void openSinContacto() {
    	
    	
    	
    	
    }
      
    public String consultIdPedido () {
    	
    	String pedido = "";
    	
    	
    	return pedido;
    	
    	
    	
    }
    
    public static void consultSQL(String id_pedido) throws Exception{
		
				
		// Se añade nuevo la generación de un objeto pedido para la creación del log completo.
		 	
		CreateLogComercio_pedido.pedidos = new ArrayList<Pedido>();
		Pedido pedido = new Pedido();
		
		ArrayList<String> list_puertas = new ArrayList<String>();
		ArrayList<String> list_bultos = new ArrayList<String>();
		
				
		Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);	    
		Statement stmt = null;					
		String query = "SELECT * FROM "+Configure.DATABASE+".pedidos WHERE id_pedido = '" + id_pedido + "' ORDER BY clase ASC;" ;		  	    
		
		try {
			        
			stmt = con.createStatement();			
			stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
			
			ResultSet rs = stmt.executeQuery(query);
			
			while (rs.next()) {
				
				pedido.setId_pedido(rs.getString(2));
				pedido.setId_bulto(rs.getString(3));
				pedido.setCod_pais(rs.getString(4));
				pedido.setCod_ubicacion(rs.getString(5));
				pedido.setCod_cliente(rs.getString(6));
				pedido.setVolumen(rs.getString(7));
				pedido.setClase(rs.getString(8));
				pedido.setNumero_armario(rs.getString(9));
				
				CreateLogComercio_pedido.pedidos.add(pedido);
						  
			    list_bultos.add(rs.getString(3));
			    list_puertas.add(rs.getString(9));			    
			    
			}
						        		         		   
		} catch (SQLException e ) {
		           
			System.out.println("SQLException: " + e.getMessage());	           
			System.out.println("SQLState: " + e.getSQLState());	          
			System.out.println("VendorError: " + e.getErrorCode());
			   		   
		} finally {
			        		    	
			if (stmt != null) { stmt.close(); }
			    		    		 
		}
					
			
	}
 
    public static String readURL() throws IOException {
		
		final URL url;
		
		String respuesta = "";
		
		try {
	    	
	        url = new URL("http://104.155.83.89/perfiles_consignas/test/ONLINE_Service/pedido"+Configure.consigna+".txt");
	        final URLConnection conn = url.openConnection();
	        conn.connect();
	        
	        BufferedReader in = new BufferedReader(new InputStreamReader(url.openStream()));
	        
	        String inputLine;
	        
	        while ((inputLine = in.readLine()) != null)
	          
	        	respuesta = inputLine;
	        
	        in.close();
	  	        
	      	    
	    } catch (MalformedURLException e) {
	    
	    	throw new RuntimeException(e);
	    
	    } catch (IOException e) {

	    
	    }
		
		return respuesta;
        		
	}	
    
}
