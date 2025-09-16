package utilities;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import configure.Configure;
import objetos.Pedidos;


public class UpdatePedido {

	Connection con = null;
	Statement stmt = null;
	String consigna = "";
	
	public UpdatePedido(String consigna) throws SQLException{
	
		super();
	
		this.consigna = consigna;
		
		try {
			
			con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);	
			stmt = con.createStatement();	
			stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
	                   ResultSet.CONCUR_UPDATABLE);	
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
		
	}


	public String actualizar(String armario, String estado) throws  IOException, ClassNotFoundException{
		
		String resultado = "";	
		String queryUpdate = "UPDATE consigna_"+consigna+".armarios SET libre = '"+estado+"' WHERE numero_armario = '"+armario+"' ;";
		
		try {	
						
			stmt = con.createStatement();		
			stmt.executeUpdate(queryUpdate);			
		

		}catch(SQLException e){
			
			return resultado =  "error_update_estado_taquillas";
			
		}
		
		return resultado;
	}
	

	public String verificar(String armario) throws  IOException, ClassNotFoundException{
		
		String resultado = "";	
		String queryUpdate = "UPDATE consigna_"+consigna+".pedidos SET estado = 'pendiente' WHERE numero_armario = '"+armario+"' ;";
		
		try {	
						
			stmt = con.createStatement();		
			stmt.executeUpdate(queryUpdate);			
		

		}catch(SQLException e){
			
			return resultado =  "error_update_estado_taquillas";
			
		}
		
		return resultado;
	}
	
	
	public String deletePreparado(String pedido) throws  IOException, ClassNotFoundException{
		
		String resultado = "";	
		String queryUpdate = "DELETE FROM consigna_"+consigna+".preparados WHERE id_pedido = '"+pedido+"' ;";
		
		try {	
						
			stmt = con.createStatement();		
			stmt.executeUpdate(queryUpdate);			
		

		}catch(SQLException e){
			
			return resultado =  "error_delete_estado_taquillas";
			
		}
		
		return resultado;
	}
	
	
	public String deletePedido(String pedido) throws  IOException, ClassNotFoundException{
		
		String resultado = "";	
		String queryUpdate = "DELETE FROM consigna_"+consigna+".pedidos WHERE id_pedido = '"+pedido+"' ;";
		
		try {	
						
			stmt = con.createStatement();		
			stmt.executeUpdate(queryUpdate);			
		

		}catch(SQLException e){
			
			return resultado =  "error_delete_estado_taquillas";
			
		}
		
		return resultado;
	}
	
	
	public void setOnDataBase(Pedidos preparado, String consigna) throws SQLException, ClassNotFoundException{
		
		String query = "INSERT INTO consigna_"+consigna+".pedidos "
				+ " (id_pedido,id_bulto,cod_pais,cod_ubicacion,cod_cliente,volumen,clase,numero_armario,estado,libre)"
				+ " VALUES ('"+preparado.getId_pedido()+"','"+preparado.getId_bulto()+"','"+preparado.getCod_pais()
							  +"','"+preparado.getCod_ubicacion()+"','"+preparado.getCod_cliente()
							  +"','"+preparado.getVolumen()+"','"+preparado.getClase()+"','"+preparado.getNumero_armario()
							  +"','pendiente','no');";
		
		try {
			
			stmt = con.createStatement();
			stmt.executeUpdate(query);
			  
		} catch (Exception ex) {
			ex.printStackTrace();		
		}

	}
	

	public void comLimp(String consigna) throws SQLException, ClassNotFoundException{
		
		try {
			
			finLimp(consigna);
			
		}catch (Exception e) {
			// TODO: handle exception
		}
		
		
		for (int i = 1; i < 53; i++ ) {
			
			String armario = Integer.toString(i);
			
			if (i < 10) {
				
				armario = "0" + armario;
				
			}
						
			String query = "INSERT INTO consigna_"+consigna+".devueltos (numero_armario) VALUES ('"+armario+"');";
			
			try {
				
				stmt = con.createStatement();
				stmt.executeUpdate(query);
				  
			} catch (Exception ex) {
				ex.printStackTrace();		
			}
			
		}
		
	}
	
	
	public void finLimp(String consigna) throws SQLException, ClassNotFoundException{
		
		
		for (int i = 1; i < 53; i++ ) {
			
			String armario = Integer.toString(i);
			
			if (i < 10) {
				
				armario = "0" + armario;
				
			}
						
			String queryUpdate = "DELETE FROM consigna_"+consigna+".devueltos WHERE numero_armario = '"+armario+"' ;";
			
			try {	
							
				stmt = con.createStatement();		
				stmt.executeUpdate(queryUpdate);			
			

			}catch(SQLException e){
				
			}
			
		}
		
	}
	

	public void setOnDevolucion (String consigna, String armario) throws SQLException, ClassNotFoundException{
		
		String query = "INSERT INTO consigna_"+consigna+".devueltos (numero_armario) VALUES ('"+armario+"');";
		
		try {
			
			stmt = con.createStatement();
			stmt.executeUpdate(query);
			  
		} catch (Exception ex) {
			ex.printStackTrace();		
		}

	}
	
	
	public void closeConnection(){
		
	    try { stmt.close(); } catch (Exception e) { /* ignored */ }
	    try { con.close(); } catch (Exception e) { /* ignored */ }
	}

}