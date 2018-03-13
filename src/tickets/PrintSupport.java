package tickets;
 
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;

import javax.print.PrintService;
import javax.print.PrintServiceLookup;
import javax.print.attribute.HashPrintServiceAttributeSet;
import javax.print.attribute.PrintServiceAttributeSet;
import javax.print.attribute.standard.PrinterName;
import javax.swing.RepaintManager;
 
/**
 *
 * @author User
 */
public class PrintSupport implements Printable {
 
    private Component print_component;
    private static PrintService[] printServices;
    private PrintService printService;
    PageFormat pageFormat;
    
    public static String printerName = "Zebra KR203";
 
    public static void printComponent(Component c) {
        new PrintSupport(c).doPrint();
    }
 
    public PrintSupport(Component comp) {
        this.print_component = comp;
    }
 
    public void doPrint() {
    
    	PrinterJob printJob = PrinterJob.getPrinterJob();
        /**
         * 	MIO AÑADIDO
         */
        
        PrintServiceAttributeSet printServiceAttributeSet = new HashPrintServiceAttributeSet();
        printServiceAttributeSet.add(new PrinterName(printerName, null));
        printServices = PrintServiceLookup.lookupPrintServices(null, printServiceAttributeSet);
        
        pageFormat = new PageFormat(); // If you want to adjust heigh and width etc. of your paper.
        pageFormat = printJob.defaultPage();
     
        /**
         * 
         * 
         */
        
//        printJob.setPrintable(this);
       
        /**
         * 	MIO AÑADIDO
         */
        
        PrinterJob printerjob = PrinterJob.getPrinterJob();
        printerjob.setPrintable(new PrintSupport(print_component), pageFormat);
        
        /**
         * 
         * 
         */
    
   /**     
        if (printJob.printDialog()) {
            try {
                printJob.print();
            } catch (PrinterException pe) {
                System.out.println("Error printing: " + pe);
            }
        }
   **/
        
        /**
         * 
         * 	MIO AÑADIDO
         * 
         */
        
        
        try {
            printService = printServices[0];
            printerjob.setPrintService(printService); // Try setting the printer you want
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Error: No printer named '" + printerName + "', using default printer.");
            pageFormat = printerjob.defaultPage(); // Set the default printer instead.
        } catch (PrinterException exception) {
            System.err.println("Printing error: " + exception);
        }

        try {
            printerjob.print(); // Actual print command
        } catch (PrinterException exception) {
            System.err.println("Printing error: " + exception);
        }
        
        
        /**
         * 
         * 
         */
        
    }
 
    @Override
    public int print(Graphics g, PageFormat pageFormat, int pageIndex) {
        if (pageIndex > 0) {
            return (NO_SUCH_PAGE);
        } else {
            Graphics2D g2d = (Graphics2D) g;
            g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
            disableDoubleBuffering(print_component);
            print_component.paint(g2d);
            enableDoubleBuffering(print_component);
            return (PAGE_EXISTS);
        }
    }
 
    public static void disableDoubleBuffering(Component c) {
        RepaintManager currentManager = RepaintManager.currentManager(c);
        currentManager.setDoubleBufferingEnabled(false);
    }
 
    public static void enableDoubleBuffering(Component c) {
        RepaintManager currentManager = RepaintManager.currentManager(c);
        currentManager.setDoubleBufferingEnabled(true);
    }
}