package logs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import configure.Configure;

public class CreateLogSucces {
	
	/*
	 * Los posibles sucesos que se gestionan son:
	 * 
	 * 				- CREATEPED+numero pedido--> creación de un pedido
	 * 				- DELPRE+numero preparado--> eliminación de un preparado
	 * 				- DELPED+NUMERO pedido--> eliminación de un pedido
	 * 				
	 * 
	 * 
	 * 				- SISTEMA:
	 * 
	 * 						LICENCIAOFF  ---->  Licencia de software inexistente 
	 * 						LICENCIAOK   ---->  Licencia de software correcta
	 * 						LICENCIAFAIL ---->  Licencia de software caducada
	 * 
	 * 
	 *  
	 * 				- USUARIO:
	 * 
	 * 						LOGINOK ---->  Logueo correcto
	 * 						LOGIFAIL+USUARIO   ---->  Logueo incorrecto
	 * 						OPEN+ARMARIO ----> apertura de puerta transportista o limpieza
	 *						CLEANCONFIRM ----> limpieza confirmada	
	 * 						ASKPIN -----> usuario solicita pin
	 */
	
	
	String currentIP="";
	
	public CreateLogSucces(String suceso, String usuario_activo){
			
		/*
		 * Detectamos la IP primero
		 */
					
			try {
				currentIP = myIP();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		
		Connection con2 = null;
		
		try {
			con2 = DriverManager.getConnection(Configure.CONNECT_DATABASE_LOGS, Configure.USER_DATABASE_LOGS, Configure.PASS_DATABASE_LOGS);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		Statement stmt2 = null;
		String queryInsertLog = "INSERT INTO "+Configure.DATABASE_LOGS+".logs_sucesos "
				+ " (id_suceso,usuario_activo,ip_origen,consigna_origen)"
				+ " VALUES ('"+suceso+"','"+usuario_activo+"','"+currentIP+"','"+Configure.estacion +"');";
			
		
		try {

			stmt2 = con2.createStatement();
			stmt2.executeUpdate(queryInsertLog);
			stmt2.close();

		} catch (Exception ex) {
   
			ex.printStackTrace();					
		}
		
		
	}
	
	
	// IP
	
		public String myIP() throws IOException{
			
			URL whatismyip = new URL("http://checkip.amazonaws.com");
			BufferedReader in = new BufferedReader(new InputStreamReader(
			                whatismyip.openStream()));

			String ip = in.readLine();
			
			return ip;
		}

}
