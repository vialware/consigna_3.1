package commRxTx.comm;

import gnu.io.CommPortIdentifier;
import gnu.io.SerialPort;

public class RS232 {  
     
    public void connect(String portName) throws Exception {  
        CommPortIdentifier portIdentifier = CommPortIdentifier.getPortIdentifier(portName);  
   
        if (portIdentifier.isCurrentlyOwned()) {  
            System.out.println("Port in use!");  
        } else {  

            SerialPort serialPort = (SerialPort) portIdentifier.open("RS232", 2000);  

            serialPort.setSerialPortParams(  
                38400, SerialPort.DATABITS_8, SerialPort.STOPBITS_1, SerialPort.PARITY_NONE);  

            CommPortSender.setWriterStream(serialPort.getOutputStream());  

            new CommPortReceiver(serialPort.getInputStream()).start();  
        }  
    } 
    
 
}