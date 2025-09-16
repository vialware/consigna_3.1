package configure;

import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class HardwareCharger {

		
	public HardwareCharger() {
		super();
		System.out.println("\nLanguageCharger activo ...\n");
	}

	
	public void getFromConfigure(){
				
		@SuppressWarnings("unused")
		ClassLoader charger = getClass().getClassLoader();
		System.out.println("Procediendo a cargar ruta ... \n");
		String ruta = "C:/Program Files/consigna_3.1/configure/hardware_reles.xml";
		System.out.println(ruta);
	
		try {

		//	File fXmlFile = new File(charger.getResource(ruta).getFile()); // Esto solo funciona en modo debug
			File fXmlFile = new File(ruta);
			
			DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
			Document doc = dBuilder.parse(fXmlFile);

			doc.getDocumentElement().normalize();

			System.out.println("\n");
			System.out.println("Elemento principal :" + doc.getDocumentElement().getNodeName());

			NodeList nList = doc.getElementsByTagName("config");

			for (int temp = 0; temp < nList.getLength(); temp++) {

				Node nNode = nList.item(temp);

				System.out.println("\nHardware cargado :" + nNode.getNodeName());
				System.out.println("\n");

				if (nNode.getNodeType() == Node.ELEMENT_NODE) {

					Element eElement = (Element) nNode;
									
					Hardware.reles_direction = eElement.getElementsByTagName("reles_direction").item(0).getTextContent();
					Hardware.placa_1 = eElement.getElementsByTagName("placa_1").item(0).getTextContent();
					Hardware.placa_2 = eElement.getElementsByTagName("placa_2").item(0).getTextContent();
					Hardware.placa_3 = eElement.getElementsByTagName("placa_3").item(0).getTextContent();
					Hardware.placa_4 = eElement.getElementsByTagName("placa_4").item(0).getTextContent();
					Hardware.router = eElement.getElementsByTagName("router").item(0).getTextContent();
					Hardware.raspi = eElement.getElementsByTagName("raspi").item(0).getTextContent();
					Hardware.frio_1 = eElement.getElementsByTagName("frio_1").item(0).getTextContent();
					Hardware.frio_2 = eElement.getElementsByTagName("frio_2").item(0).getTextContent();
					Hardware.frio_3 = eElement.getElementsByTagName("frio_3").item(0).getTextContent();
					Hardware.frio_4 = eElement.getElementsByTagName("frio_4").item(0).getTextContent();
					Hardware.frio_5 = eElement.getElementsByTagName("frio_5").item(0).getTextContent();
					Hardware.frio_6 = eElement.getElementsByTagName("frio_6").item(0).getTextContent();
					Hardware.frio_7 = eElement.getElementsByTagName("frio_7").item(0).getTextContent();
					Hardware.frio_8 = eElement.getElementsByTagName("frio_8").item(0).getTextContent();
					Hardware.numero_frios = eElement.getElementsByTagName("numero_frios").item(0).getTextContent();
			//		COMports.PORT1 = eElement.getElementsByTagName("port1").item(0).getTextContent();
			//		COMports.PORT2 = eElement.getElementsByTagName("port2").item(0).getTextContent();
			//		COMports.PORT3 = eElement.getElementsByTagName("port3").item(0).getTextContent();
			//		COMports.PORT4 = eElement.getElementsByTagName("port4").item(0).getTextContent();
					
				}	
				
			}
			
		    } catch (Exception e) {
			e.printStackTrace();
		    }
	
		  }

}
