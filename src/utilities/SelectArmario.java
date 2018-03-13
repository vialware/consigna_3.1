package utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

import configure.Configure;

public class SelectArmario {

	private String Armario;
	private String Volumen;
	private String Clase;
		
	public SelectArmario() {
		// TODO Auto-generated constructor stub
		
	}

	public SelectArmario(String volumen, String clase) {
		super();
		Volumen = volumen;
		Clase = clase;
	}
	
	public SelectArmario(String clase) {
		super();
		Clase = clase;
	}

	public String getArmario() {
		return Armario;
	}

	public void setArmario(String armario) {
		Armario = armario;
	}

	public String getVolumen() {
		return Volumen;
	}

	public void setVolumen(String volumen) {
		Volumen = volumen;
	}

	public String getClase() {
		return Clase;
	}

	public void setClase(String clase) {
		Clase = clase;
	}
	
	public  String consultSQL() throws Exception{
			
							
		Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
			    
		Statement stmt = null;
			
		String query = "SELECT * FROM " + Configure.DATABASE + ".armarios WHERE volumen = '" + Volumen + "'"
						+" AND clase = '" + Clase + "' AND libre = 'pre';" ;// se debe cambiar a 'si' para que se pueda usar en devolucion 
				    
			try {
				        
				stmt = con.createStatement();	
				stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
		                   ResultSet.CONCUR_UPDATABLE);		
				ResultSet rs = stmt.executeQuery(query);
			
				rs.first();
				Armario = rs.getString(1);
				
				if (rs.first()==false){			
						
					JOptionPane.showMessageDialog(null,"No quedan armarios."); 		
				
				}
							        		         		   
			} catch (SQLException e ) {
			           
				System.out.println("SQLException: " + e.getMessage());	           
				System.out.println("SQLState: " + e.getSQLState());		          
				System.out.println("VendorError: " + e.getErrorCode());			   
				   
			} finally {
				        			    	
				if (stmt != null) { stmt.close(); }			    
				    		 
			}
			
			return Armario;
		}	
	
	public  String consultSQLPreparados(String pedido, String bulto) throws Exception{
			
		Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
			    
		Statement stmt = null;
		
		String query2 = "SELECT numero_armario FROM " + Configure.DATABASE + ".preparados WHERE volumen = '" + Volumen + "'"
				+" AND clase = '" + Clase + "' AND id_bulto = '"+bulto+"' AND id_pedido = '"+pedido+"';" ;
				    
			try {
				        
				stmt = con.createStatement();	
				stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
		                   ResultSet.CONCUR_UPDATABLE);		
				ResultSet rs = stmt.executeQuery(query2);
			
				rs.first();
				Armario = rs.getString(1);
				
				if (rs.first()==false){			
						
		
				
				}
							        		         		   
			} catch (SQLException e ) {
			         
				JOptionPane.showMessageDialog(null,"Error, este pedido no puede ser preparado."); 	
						   				   
			} finally {
				        			    	
				if (stmt != null) { stmt.close(); }			    
				    		 
			}
			
			return Armario;
		}	

	public  String consultSQLDevueltos() throws Exception{
			
		Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
			    
		Statement stmt = null;
			
		String query = "SELECT * FROM " + Configure.DATABASE + ".armarios WHERE  clase = '" + Clase + "' AND volumen = '" + Volumen + "' AND libre = 'si';" ; 
				    
			try {
				        
				stmt = con.createStatement();	
				stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
		                   ResultSet.CONCUR_UPDATABLE);		
				ResultSet rs = stmt.executeQuery(query);
			
				rs.first();
				Armario = rs.getString(1);
				
				if (rs.first()==false){			
						
	
				
				}
							        		         		   
			} catch (SQLException e ) {
			           
				Armario = "no";
				   
			} finally {
				        			    	
				if (stmt != null) { stmt.close(); }			    
				    		 
			}
			
			return Armario;
		}	

}
