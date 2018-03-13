package commRxTx.comm3;
import java.io.IOException;  
import java.io.InputStream;  
   
public class CommPortReceiver3 extends Thread {  
   
    InputStream in;  
    Protocol3 protocol = new ProtocolImpl3();  
   
    public CommPortReceiver3(InputStream in) {  
        this.in = in;  
    }  
      
    public void run() {  
        try {  
            int b;  
            while(true) {  
                  
                // if stream is not bound in.read() method returns -1  
                while((b = in.read()) != -1) {  
                    protocol.onReceive((byte) b);  
                }  
                protocol.onStreamClosed();  
                  
                // wait 10ms when stream is broken and check again  
                sleep(10);  
            }  
        } catch (IOException e) {  
            e.printStackTrace();  
        } catch (InterruptedException e) {  
            e.printStackTrace();  
        }   
    }  
}  