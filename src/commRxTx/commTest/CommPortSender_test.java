package commRxTx.commTest;

import java.io.IOException;  
import java.io.OutputStream;
 
   
public class CommPortSender_test {  
   
    static OutputStream out;  
    private static String state = "connect";
      
    public static void setWriterStream(OutputStream out) {  
        CommPortSender_test.out = out;  
    }  
      
    public static void send(byte[] bytes) {  
        try {  
            System.out.println("SENDING: " + new String(bytes, 0, bytes.length));  
              
            // sending through serial port is simply writing into OutputStream  
            out.write(bytes);  
            out.flush();  
            
            state = "connect";
            
        } catch (IOException e) {  
            e.printStackTrace();                      
            state = "disconnect";
      
        }  
    } 
    
    public static String getState(){
    	
    	return state;
    }
} 