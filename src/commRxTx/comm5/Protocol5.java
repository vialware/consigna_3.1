package commRxTx.comm5;

public interface Protocol5 {  
      
    // protocol manager handles each received byte  
    void onReceive(byte b);  
      
    // protocol manager handles broken stream  
    void onStreamClosed();  
}