package gestores;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.JComboBox;

import configure.Configure;
import objetos.Pendientes;

@SuppressWarnings("rawtypes")
public class Gestor_Pendientes extends JComboBox {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArrayList<Pendientes> pendienteList;
	
	private Pendientes pendiente;
	
		@SuppressWarnings("unchecked")
		public Gestor_Pendientes( ) {
			super();
			// TODO Auto-generated constructor stub
			
			
			try {
				
				Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
				Statement stmt = null;
				String query = "SELECT * FROM "+Configure.DATABASE+".pedidos WHERE estado = 'pendiente';" ;
				stmt = con.createStatement();
				stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
		                   ResultSet.CONCUR_UPDATABLE);
							
				ResultSet rs = stmt.executeQuery(query);
				
				while (rs.next()) {
					
				    pendiente = new Pendientes(rs.getString(2), rs.getString(3),rs.getString(7), rs.getString(8), rs.getString(9));	
				    this.addItem(pendiente.toString());
				
				}
				
			
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			    		
		}
		
		public ArrayList<Pendientes> getPendiente(){
			
			return pendienteList;
			
		}

}
