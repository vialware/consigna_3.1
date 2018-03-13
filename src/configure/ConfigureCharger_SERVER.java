package configure;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;
import configure.Configure;


public class ConfigureCharger_SERVER {
	
	
public void getFromConfigure() throws IOException, NoRouteToHostException{
		
	// LA DIRECCION QUE SE ATACA PARA DESCARGAR EL CONFIG SE DEBE PARAMETRIZAR AL INSTALAR LA APP POR PRIMERA VEZ.
	
	String respuesta ="";
	
	URL oracle = new URL(Configure.consigna_config); 
	
    BufferedReader in = new BufferedReader(new InputStreamReader(oracle.openStream()));
    
    String inputLine;
    
    
    
    while ((inputLine = in.readLine()) != null)
      
    	respuesta = inputLine;
    
    in.close();	
	System.out.println(respuesta);
	
	try{
		
		/*
		 * En lugar del config.xml deberá descargar un video.mpg/video.mp4
		 * No hay que hacer nada, solo cambiara el nombre
		 */
		
		File inputFile = new File("C:/Program Files/consigna_2.0/configure/config.xml");// video.mp4/video.mpg
		URL copyurl;
		InputStream outputFile;
		copyurl=new URL(Configure.consigna_config);
		outputFile=copyurl.openStream();
		FileOutputStream out = new FileOutputStream(inputFile);
		int c;
		
		while ((c = outputFile.read()) != -1)		
			out.write(c);
			outputFile.close();
			out.close();
		
	}catch( NoRouteToHostException a){
	
		System.out.println("Imposible conectar con el servidor");
		a.printStackTrace();
		
	}
		
}
	
	/*
	 * Este configurador se encarga de recoger los valores generales de configuración de la app y 
	 * de las placas conectadas.
	 */
		
	
	private static String readAll(Reader rd) throws IOException {
	    
		StringBuilder sb = new StringBuilder();
	    
		int cp;
	    
		while ((cp = rd.read()) != -1) {
	    
			sb.append((char) cp);
	    
		}
	    
		return sb.toString();
	  
	}
	  
	
	public static JSONObject readJsonFromUrl(String url) throws IOException, JSONException {
	    
	
		InputStream is = new URL(url).openStream();
	    
	    
		try {
	     
	    
			BufferedReader rd = new BufferedReader(new InputStreamReader(is, Charset.forName("UTF-8")));
	      
			String jsonText = readAll(rd);
	      
			JSONObject json = new JSONObject(jsonText);
	      
			
			
			return json;
	 
		} 
		
		finally {
	      
			is.close();
	   
	    }
	  
	  }

	

}
