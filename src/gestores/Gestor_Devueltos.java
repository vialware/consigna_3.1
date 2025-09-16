package gestores;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.JComboBox;

import configure.Configure;
import objetos.Devueltos;

@SuppressWarnings("rawtypes")
public class Gestor_Devueltos extends JComboBox {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ArrayList<Devueltos> devueltoList;

	@SuppressWarnings("unchecked")
	public Gestor_Devueltos( ) {
		super();
		// TODO Auto-generated constructor stub
		
		devueltoList = new ArrayList<Devueltos>();
		
		try {
			
			Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
			Statement stmt = null;
			String query = "SELECT * FROM "+Configure.DATABASE+".devueltos;" ;
			stmt = con.createStatement();
			stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
	                   ResultSet.CONCUR_UPDATABLE);
						
			ResultSet rs = stmt.executeQuery(query);
			
			while (rs.next()) {
				
			    Devueltos devuelto = new Devueltos(rs.getString(2), rs.getString(3),rs.getString(7), rs.getString(8), rs.getString(9));	
			    this.addItem(devuelto.toString());
			    devueltoList.add(devuelto);
			}
			
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		    		
	}
	
	public ArrayList<Devueltos> getDevuelto(){
		
		return devueltoList;
	}

}