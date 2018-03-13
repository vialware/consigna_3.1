package logs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import objetos.Preparados;
import configure.Configure;

public class CreateLogComercio {
	
	
	public CreateLogComercio(Preparados preparado){		
	
		Connection con2 = null;
		try {
			
			con2 = DriverManager.getConnection(Configure.CONNECT_DATABASE, Configure.USER_DATABASE, Configure.PASS_DATABASE);
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		System.out.println(preparado.getId_pedido()+"\n");
		System.out.println(preparado.getId_bulto()+"\n");
		System.out.println(preparado.getCod_pais()+"\n");
		System.out.println(preparado.getCod_ubicacion()+"\n");
		System.out.println(preparado.getCod_cliente()+"\n");
		System.out.println(preparado.getVolumen()+"\n");
		System.out.println(preparado.getClase()+"\n");
		System.out.println(preparado.getNumero_armario()+"\n");
		
	
		Statement stmt2 = null;
		String queryInsertLog = "INSERT INTO "+Configure.DATABASE_LOGS+".logs_comercio "
			+ " (id_pedido,id_bulto,cod_pais,cod_ubicacion,cod_cliente,volumen,clase,numero_armario,estado)"
			+ " VALUES ('"+preparado.getId_pedido()+"','"+preparado.getId_bulto()+"','"+preparado.getCod_pais()
					  +"','"+preparado.getCod_ubicacion()+"','"+preparado.getCod_cliente()
					  +"','"+preparado.getVolumen()+"','"+preparado.getClase()+"','"+preparado.getNumero_armario()
					  +"','"+"pendiente"+"');";
		
		
		try {
			
			stmt2 = con2.createStatement();
			stmt2.executeUpdate(queryInsertLog);
			stmt2.close();

		} catch (SQLException ex) {

			ex.printStackTrace();					
		}	
	
	
	}
}
