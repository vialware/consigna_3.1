package commRxTx.scanner;

import gnu.io.CommPortIdentifier;
import gnu.io.SerialPort;

public class RS232Scanner {  
     
    public void connect(String portName) throws Exception {  
        CommPortIdentifier portIdentifier = CommPortIdentifier.getPortIdentifier(portName);  
   
        if (portIdentifier.isCurrentlyOwned()) {  
            System.out.println("Port in use!");  
        } else {  
            // points who owns the port and connection timeout  
            SerialPort serialPort = (SerialPort) portIdentifier.open("RS232Scanner", 2000);  
              
            // setup connection parameters  
            serialPort.setSerialPortParams(  
                38400, SerialPort.DATABITS_8, SerialPort.STOPBITS_1, SerialPort.PARITY_NONE);  
   
            // setup serial port writer  
            CommPortSenderScan.setWriterStream(serialPort.getOutputStream());  
              
            // setup serial port reader  
            new CommPortReceiverScan(serialPort.getInputStream()).start();  
        }  
    } 
}