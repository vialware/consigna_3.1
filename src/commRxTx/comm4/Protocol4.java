package commRxTx.comm4;

public interface Protocol4 {  
      
    // protocol manager handles each received byte  
    void onReceive(byte b);  
      
    // protocol manager handles broken stream  
    void onStreamClosed();  
}