package commRxTx.commTest;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ProtocolImpl_test implements Protocol_test {  
   
    byte[] buffer = new byte[1024];  
    int tail = 0;  
    public static String estado_puerta="on"; 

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
            
        	String message = getMessage(buffer, tail); 
        	
        	Pattern pat1 = Pattern.compile("Power On");
            Matcher mat1 = pat1.matcher(message);
            Pattern pat2 = Pattern.compile("Power Off");
            Matcher mat2 = pat2.matcher(message);
          
            if (mat1.find()) {           	          	
            	estado_puerta="on";           
            }else{
            	if (mat2.find()) {           	
            	estado_puerta="off";	          
            	}
            }
            
        	// ------------------------------------------------------- 
            
            tail = 0; 
        }  
    }  
      
 
    public byte[] getMessage(String message) {  
        return (message+" \n").getBytes();  
    }  
      
    public String getMessage(byte[] buffer, int len) {  
        return new String(buffer, 0, tail);  
    }  
    
    
} 