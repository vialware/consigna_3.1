package commRxTx.comm4;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ProtocolImpl4 implements Protocol4 {  
   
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
      
    private void onMessage() {  
        if (tail!=0) {  
            
        	String message = getMessage(buffer, tail);     	
        	Pattern pat1 = Pattern.compile("closed");
            Matcher mat1 = pat1.matcher(message);
            Pattern pat2 = Pattern.compile("opened");
            Matcher mat2 = pat2.matcher(message);
            Pattern pat3 = Pattern.compile("OFF");
            Matcher mat3 = pat3.matcher(message);
          
            if (mat1.find()) {           	 	
            	estado_puerta="CERRADA";           
            }else{
            	if (mat2.find()) {           	
            	estado_puerta="ABIERTA";	          
            	}else {
            		if (mat3.find()) {           	
                    	estado_puerta="OFF";
            		}else {        			
            			if (message.equals(null)) {           	
                         estado_puerta="OFF"; 
            			}
            		}
            	}
            }
            
            tail = 0; 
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