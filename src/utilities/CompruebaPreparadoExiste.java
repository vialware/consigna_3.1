package utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JOptionPane;

import configure.Configure;

public class CompruebaPreparadoExiste {
	
	private String cod_pedido;
	
	public CompruebaPreparadoExiste(){
		
		
	}
	
	
	public String consultaCodPedido(String pedido) throws Exception{
		
		Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
			    
		Statement stmt = null;
			
		String query = "SELECT * FROM "+Configure.DATABASE+".preparados WHERE id_pedido = " + pedido + " ;" ;
				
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

				estado = "noexiste";
						   				   
			} finally {
				        			    	
				if (stmt != null) { stmt.close(); }			    
				    		 
			}

		return estado;
			
		}

}
