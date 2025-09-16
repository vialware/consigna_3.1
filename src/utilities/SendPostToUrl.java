package utilities;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import utilities.HttpUtility;

public class SendPostToUrl {
	
	
	public SendPostToUrl(String url, String name_param, String param){
		
		super();
		
		Map<String, String> params = new HashMap<String, String>();
		params.put(name_param, param);
		String respuesta = "";
		
		try {
	          
        	HttpUtility.sendPostRequest(url, params);
        
            String[] response = HttpUtility.readMultipleLinesRespone();
            for (String line : response) {

                    respuesta = respuesta + line;  		

            }
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }
       
        HttpUtility.disconnect();
		
	}
	
	public SendPostToUrl(String url, String name_param1, String param1, String name_param2, String param2){
		
		super();
		
		Map<String, String> params = new HashMap<String, String>();
		params.put(name_param1, param1);
		params.put(name_param2, param2);
		String respuesta = "";
		
		try {
	          
        	HttpUtility.sendPostRequest(url, params);
        
            String[] response = HttpUtility.readMultipleLinesRespone();
            for (String line : response) {

                    respuesta = respuesta + line;  		

            }
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }
       
        HttpUtility.disconnect();
		
	}
	

	public SendPostToUrl(String url, String name_param1, String param1, String name_param2, String param2, String name_param3, String param3){
		
		super();
		
		Map<String, String> params = new HashMap<String, String>();
		params.put(name_param1, param1);
		params.put(name_param2, param2);
		params.put(name_param3, param3);
		String respuesta = "";
		
		try {
	          
        	HttpUtility.sendPostRequest(url, params);
        
            String[] response = HttpUtility.readMultipleLinesRespone();
            for (String line : response) {

                    respuesta = respuesta + line;  		

            }
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }
       
        HttpUtility.disconnect();
		
	}
	
}
