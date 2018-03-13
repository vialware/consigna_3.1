package logs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import objetos.Pedido;
import configure.Configure;

public class CreateLogComercio_pedido {
	
	public static ArrayList<Pedido> pedidos;
	
	public CreateLogComercio_pedido(){		
		
		super();
	
	}
	
	public void getPedido(String armario) throws SQLException{
		
		Pedido pedido = new Pedido();
		
		Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);	    
		Statement stmt = null;					
		String query = "SELECT * FROM "+Configure.DATABASE+".pedidos WHERE numero_armario = '" + armario + "' ;" ;		  	    
		try {
			        
			stmt = con.createStatement();			
			stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
	                   ResultSet.CONCUR_UPDATABLE);
			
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
					    
			    
			}
									        		         		   
		} catch (SQLException e ) {
		           
			System.out.println("SQLException: " + e.getMessage());	           
			System.out.println("SQLState: " + e.getSQLState());	          
			System.out.println("VendorError: " + e.getErrorCode());
			   		   
		} finally {
			        		    	
			if (stmt != null) {
				
				stmt.close();
				
			}
			    		    		 
		}
		
		createLog(pedido);
		
	}


	public void createLog(Pedido pedido){
		
		Connection con2 = null;
		
		try {
			
			con2 = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
			
		} catch (Exception e) {
			// TODO: handle exception
		}

		Statement stmt2 = null;
		String queryInsertLog = "INSERT INTO "+Configure.DATABASE_LOGS+".logs_comercio "
			+ " (id_pedido,id_bulto,cod_pais,cod_ubicacion,cod_cliente,volumen,clase,numero_armario,estado)"
			+ " VALUES ('"+pedido.getId_pedido()+"','"+pedido.getId_bulto()+"','"+pedido.getCod_pais()
					  +"','"+pedido.getCod_ubicacion()+"','"+pedido.getCod_cliente()
					  +"','"+pedido.getVolumen()+"','"+pedido.getClase()+"','"+pedido.getNumero_armario()
					  +"','"+"vendido"+"');";
		
		
		try {
			
			stmt2 = con2.createStatement();
			stmt2.executeUpdate(queryInsertLog);
			stmt2.close();

		} catch (SQLException ex) {

			ex.printStackTrace();					
		}	
	
		
	}

}
