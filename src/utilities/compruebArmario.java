package utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import configure.Configure;

public class compruebArmario {

@SuppressWarnings("unused")
private String cod_pedido;
	
	public compruebArmario(){
		
		
	}
	
	
	public String consultaArmario(String armario) throws Exception{
		
		Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
			    
		Statement stmt = null;
			
		String query = "SELECT * FROM "+Configure.DATABASE+".pedidos WHERE numero_armario = " + armario + " ;" ;
				
		String estado = "";
		
		try {
				        
				stmt = con.createStatement();	
				stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
		                   ResultSet.CONCUR_UPDATABLE);		
				
				ResultSet rs = stmt.executeQuery(query);		
				
				rs.first();
				
				if (rs.first()==true){			
					
					estado = "existe";			
				
				}
													        		         		   
			} catch (SQLException e ) {
			         
//				return false; 
				estado = "noexiste";
						   				   
			} finally {
				        			    	
				if (stmt != null) { stmt.close(); }			    
				    		 
			}

		return estado;
			
		}
	

	public String consultaArmarioTipoFrio(String armario) throws Exception{
		
		Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
			    
		Statement stmt = null;
			
		String query = "SELECT clase FROM "+Configure.DATABASE+".armarios WHERE numero_armario = " + armario + " ;" ;
				
		String estado = "";
		
		try {
				        
				stmt = con.createStatement();	
				stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);		
				
				ResultSet rs = stmt.executeQuery(query);		
				
				while (rs.next()) {
					
					estado = rs.getString(1);
					
				}
													        		         		   
			} catch (SQLException e ) {

				estado = "noexiste";
						   				   
			} finally {
				        			    	
				if (stmt != null) { stmt.close(); }			    
				    		 
			}

		return estado;
			
		}

}
