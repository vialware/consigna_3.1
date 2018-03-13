package commRxTx.scanner;

import java.sql.SQLException;
import configure.Configure;
import ventanas_new.Operador;

public class ProtocolImplScanner implements ProtocolScanner {  
   
    byte[] buffer = new byte[1024];  
    int tail = 0;  
    public static String CODIGO;

    public void onReceive(byte b) {  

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
            tail = 0; 
            System.out.println("RECEIVED MESSAGE: " + message);
       
            CODIGO = message;     
            Operador.txtInfo.setText(message);
            
            if (Configure.estado_scanner.equals("si")){
            	
            	inBackGround(message);
            }
        }  
    }  
 
    public byte[] getMessage(String message) {  
        return (message+" \n").getBytes();  
    }  
      
    public String getMessage(byte[] buffer, int len) {  
        return new String(buffer, 0, tail);  
    }  
    
	public void inBackGround(final String message){
		
		try {
			Operador.colocar();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	} 
} 