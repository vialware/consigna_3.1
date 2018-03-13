package commRxTx.comm;

public interface Protocol {  

    void onReceive(byte b);  

    void onStreamClosed();  
}