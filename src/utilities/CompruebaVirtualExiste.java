package utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import configure.Configure;

public class CompruebaVirtualExiste {
	
	public CompruebaVirtualExiste() {
		
	}
	

	public String consultaVirtual(String pedido) throws Exception{
		
		Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
			    
		Statement stmt = null;
			
		String query = "SELECT estado FROM consigna_virtual.pedidos WHERE id_pedido = " + pedido;
				
		String estado = "";
		
		try {
				        
				stmt = con.createStatement();	
				stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
		                   ResultSet.CONCUR_UPDATABLE);		
				
				ResultSet rs = stmt.executeQuery(query);		
				
				rs.first();
				
				if (rs.first()==true){			
					
					estado = "virtual";			
				
				}
													        		         		   
			} catch (SQLException e ) {

				estado = "novirtual";
						   				   
			} finally {
				        			    	
				if (stmt != null) { stmt.close(); }			    
				    		 
			}

		return estado;
			
		}

}
