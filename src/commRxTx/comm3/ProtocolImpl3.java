package commRxTx.comm3;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ProtocolImpl3 implements Protocol3 {  
   
    byte[] buffer = new byte[1024];  
    int tail = 0;  
    public static String estado_puerta="CERRADA"; 

    public void onReceive(byte b) {  
        // simple protocol: each message ends with new line  
        if (b=='\n') {  
            onMessage();  
        } else {  
            buffer[tail] = b;  
            tail++;  
        }  
    }  
   
    public void onStreamClosed() {  
        onMessage();  
    }  
      
    /* 
     * When message is recognized onMessage is invoked  
     */  
    private void onMessage() {  
        if (tail!=0) {  
            // constructing message  
            
        	String message = getMessage(buffer, tail); 
        	
        	
        	// Depurando el mensage ya que salen 3 RECEIVED diferentes
        	
        	Pattern pat1 = Pattern.compile("closed");
            Matcher mat1 = pat1.matcher(message);
            Pattern pat2 = Pattern.compile("opened");
            Matcher mat2 = pat2.matcher(message);
          
            if (mat1.find()) {           	
//            	System.out.println("RECEIVED MESSAGE: " + message);           	
            	estado_puerta="CERRADA";           
            }else{
            	if (mat2.find()) {           	
//            	System.out.println("RECEIVED MESSAGE: " + message);
            	estado_puerta="ABIERTA";	          
            	}
            }
            
        	// ------------------------------------------------------- 
            
            tail = 0; 
//          System.out.println("RECEIVED MESSAGE: " + message);
        }  
    }  
      
    // helper methods   
    public byte[] getMessage(String message) {  
        return (message+" \n").getBytes();  
    }  
      
    public String getMessage(byte[] buffer, int len) {  
        return new String(buffer, 0, tail);  
    }  
    
    
} 