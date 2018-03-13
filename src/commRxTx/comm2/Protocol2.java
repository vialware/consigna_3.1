package commRxTx.comm2;

public interface Protocol2 {  
      
    // protocol manager handles each received byte  
    void onReceive(byte b);  
      
    // protocol manager handles broken stream  
    void onStreamClosed();  
}