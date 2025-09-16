package gestores;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.JComboBox;

import configure.Configure;
import objetos.Preparados;

@SuppressWarnings({ "rawtypes", "serial" })
public class Gestor_Preparados extends JComboBox {

	private ArrayList<Preparados> preparadoList;

		@SuppressWarnings("unchecked")
		public Gestor_Preparados( ) {
			super();
			// TODO Auto-generated constructor stub
			
			preparadoList = new ArrayList<Preparados>();
			try {
				
				Connection con = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
				Statement stmt = null;
				String query = "SELECT * FROM "+Configure.DATABASE+".preparados;" ;
				stmt = con.createStatement();
				stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
		                   ResultSet.CONCUR_UPDATABLE);
							
				ResultSet rs = stmt.executeQuery(query);
				
				while (rs.next()) {
					
				    Preparados preparado = new Preparados(rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9),rs.getString(10),rs.getString(11));
				    this.addItem(preparado.toString());
				    preparadoList.add(preparado);
			
				}
				
			
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			    		
		}
			
		public ArrayList<Preparados> getPreparado(){
			
			return preparadoList;
		
		}	

}
