package utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import configure.Configure;
import objetos.Pedidos;


public class ConsultRegenerarPedido {
	
	Connection con = null;
	Statement stmt = null;
	ResultSet rs = null;
	String consigna = "";
	
public ConsultRegenerarPedido(String consigna) {
		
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


// Todos los siguientes métodos son los pasos que sigue la consulta desde la web para hacer la regeneracion del pedido en concreto


public ArrayList<Pedidos> RescueArmariosVendidos(String id_pedido) {
	
	ArrayList<Pedidos> list_pedidos = new ArrayList<Pedidos>();
	
	String query = "SELECT * FROM logs_"+consigna+".logs_comercio where id_pedido = '"+id_pedido+"' and estado = 'preparado' ; ";
	
	try {	

		ResultSet rs = (ResultSet) stmt.executeQuery(query);
		
		while(rs.next()){			
			
			list_pedidos.add(new Pedidos(rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getString(7),rs.getString(8),rs.getString(9),rs.getString(10),rs.getString(11)));
						
		}
		

	}catch(SQLException e){		
	

	}	
	
	closeConnection();
	
	return list_pedidos;
}

public ArrayList<Pedidos> RescueArmariosPreparados(String id_pedido) {
	
	ArrayList<Pedidos> list_pedidos = new ArrayList<Pedidos>();
	
	String query = "SELECT * FROM consigna_"+consigna+".preparados where id_pedido = '"+id_pedido+"'; ";
	
	try {	

		ResultSet rs = (ResultSet) stmt.executeQuery(query);
		
		while(rs.next()){			
			
			list_pedidos.add(new Pedidos(rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getString(7),rs.getString(8),rs.getString(10),rs.getString(11),rs.getString(9)));
						
		}
		

	}catch(SQLException e){		
	

	}	
	
	closeConnection();
	
	return list_pedidos;
}

public ArrayList<Pedidos> RescueArmariosPendientes(String id_pedido) {
	
	ArrayList<Pedidos> list_pedidos = new ArrayList<Pedidos>();
	
	String query = "SELECT * FROM consigna_"+consigna+".pedidos where id_pedido = '"+id_pedido+"'; ";
	
	try {	

		ResultSet rs = (ResultSet) stmt.executeQuery(query);
		
		while(rs.next()){			
			
			list_pedidos.add(new Pedidos(rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getString(7),rs.getString(8),rs.getString(10),rs.getString(11),rs.getString(9)));
						
		}
		

	}catch(SQLException e){		
	

	}	
	
	closeConnection();
	
	return list_pedidos;
}


public String CheckfreeBox(String numero_armario) {
	
	String result = "error";
	
	String query = "SELECT libre FROM consigna_"+consigna+".armarios where numero_armario = '"+numero_armario+"';";

	
	try {	

		con = DriverManager.getConnection(System.getProperty("consigna_" + consigna + "-url"));	
		stmt = con.createStatement();
		ResultSet rs = (ResultSet) stmt.executeQuery(query);
		
	
		while(rs.next()){			
			
			result = rs.getString(1);
					
		}
			

	}catch(SQLException e){		
	

	}	

	
	return result;
	
}

public void closeConnection(){
	
	try { rs.close(); } catch (Exception e) { /* ignored */ }
    try { stmt.close(); } catch (Exception e) { /* ignored */ }
    try { con.close(); } catch (Exception e) { /* ignored */ }
    
}


}
