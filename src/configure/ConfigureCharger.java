package configure;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class ConfigureCharger {
	
	public void getFromConfigure(){
		
	//	ClassLoader charger = getClass().getClassLoader();
		System.out.println("\nProcediendo a cargar ruta ... \n");
		String ruta = "/Program Files/consigna_3.1/configure/config.xml";
		String ruta_video = "/Program Files/consigna_3.1/configure/config_video.xml";
		System.out.println(ruta);

		
		try {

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

				System.out.println("\nConfiguracion cargada :" + nNode.getNodeName());
				System.out.println("\n");

				if (nNode.getNodeType() == Node.ELEMENT_NODE) {

					Element eElement = (Element) nNode;
				
					Configure.estacion = eElement.getElementsByTagName("estacion").item(0).getTextContent();
					Configure.consigna_config = eElement.getElementsByTagName("consigna_config").item(0).getTextContent();
					Configure.consigna_state = eElement.getElementsByTagName("consigna_state").item(0).getTextContent();
					Configure.serverPost_write_state_CONSIGNA = eElement.getElementsByTagName("serverPost_write_state_CONSIGNA").item(0).getTextContent();
					Configure.counter_identificacion = Integer.parseInt(eElement.getElementsByTagName("counter_identificacion").item(0).getTextContent());
					Configure.counter_tutorial = Integer.parseInt(eElement.getElementsByTagName("counter_tutorial").item(0).getTextContent());
					Configure.counter_ayuda = Integer.parseInt(eElement.getElementsByTagName("counter_ayuda").item(0).getTextContent());
					Configure.counter_trabajando = Integer.parseInt(eElement.getElementsByTagName("counter_trabajando").item(0).getTextContent());
					Configure.counter_maximointentos =Integer.parseInt( eElement.getElementsByTagName("counter_maximointentos").item(0).getTextContent());
					Configure.counter_restart_init = Integer.parseInt(eElement.getElementsByTagName("counter_restart_init").item(0).getTextContent());
					Configure.counter_restart_final = Integer.parseInt(eElement.getElementsByTagName("counter_restart_final").item(0).getTextContent());
					Configure.counter_start_retiradacompra =Integer.parseInt( eElement.getElementsByTagName("counter_start_retiradacompra").item(0).getTextContent());
					Configure.counter_retiradacompra =Integer.parseInt( eElement.getElementsByTagName("counter_retiradacompra").item(0).getTextContent());
					Configure.serverPost_notify_ECOM = eElement.getElementsByTagName("serverPost_notify_ECOM").item(0).getTextContent();
					Configure.serverPost_writestate_SED = eElement.getElementsByTagName("serverPost_writestate_SED").item(0).getTextContent();
					Configure.serverPost_writestate_SMS_Server = eElement.getElementsByTagName("serverPost_writestate_SMS_Server").item(0).getTextContent();
					Configure.CONNECT_DATABASE = eElement.getElementsByTagName("CONNECT_DATABASE").item(0).getTextContent();
					Configure.DATABASE = eElement.getElementsByTagName("DATABASE").item(0).getTextContent();
					Configure.USER_DATABASE = eElement.getElementsByTagName("USER_DATABASE").item(0).getTextContent();
					Configure.PASS_DATABASE = eElement.getElementsByTagName("PASS_DATABASE").item(0).getTextContent();
					Configure.CONNECT_DATABASE_LOGS = eElement.getElementsByTagName("CONNECT_DATABASE_LOGS").item(0).getTextContent();
					Configure.DATABASE_LOGS = eElement.getElementsByTagName("DATABASE_LOGS").item(0).getTextContent();
					Configure.USER_DATABASE_LOGS = eElement.getElementsByTagName("USER_DATABASE_LOGS").item(0).getTextContent();
					Configure.PASS_DATABASE_LOGS = eElement.getElementsByTagName("PASS_DATABASE_LOGS").item(0).getTextContent();
					Configure.reinicio = eElement.getElementsByTagName("reinicio").item(0).getTextContent();
					Configure.consigna = eElement.getElementsByTagName("consigna").item(0).getTextContent();
					Configure.serverPost_writestate_SMS_Server_virtual = eElement.getElementsByTagName("serverPost_writestate_SMS_Server_virtual").item(0).getTextContent();
					Configure.texto_devolucion = eElement.getElementsByTagName("texto_devolucion").item(0).getTextContent();
									
					Configure.port_1 = eElement.getElementsByTagName("port_1").item(0).getTextContent();
					Configure.port_2 = eElement.getElementsByTagName("port_2").item(0).getTextContent();
					Configure.port_3 = eElement.getElementsByTagName("port_3").item(0).getTextContent();
					Configure.port_4 = eElement.getElementsByTagName("port_4").item(0).getTextContent();
					Configure.port_5 = eElement.getElementsByTagName("port_5").item(0).getTextContent();
					Configure.port_6 = eElement.getElementsByTagName("port_6").item(0).getTextContent();
					Configure.port_7 = eElement.getElementsByTagName("port_7").item(0).getTextContent();
					Configure.port_8 = eElement.getElementsByTagName("port_8").item(0).getTextContent();
					Configure.port_9 = eElement.getElementsByTagName("port_9").item(0).getTextContent();
					Configure.port_10 = eElement.getElementsByTagName("port_10").item(0).getTextContent();
					Configure.port_11 = eElement.getElementsByTagName("port_11").item(0).getTextContent();
					Configure.port_12 = eElement.getElementsByTagName("port_12").item(0).getTextContent();
					Configure.port_13 = eElement.getElementsByTagName("port_13").item(0).getTextContent();
					Configure.port_14 = eElement.getElementsByTagName("port_14").item(0).getTextContent();
					Configure.port_15 = eElement.getElementsByTagName("port_15").item(0).getTextContent();
					Configure.port_16 = eElement.getElementsByTagName("port_16").item(0).getTextContent();
					Configure.port_17 = eElement.getElementsByTagName("port_17").item(0).getTextContent();
					Configure.port_18 = eElement.getElementsByTagName("port_18").item(0).getTextContent();
					Configure.port_19 = eElement.getElementsByTagName("port_19").item(0).getTextContent();
					Configure.port_20 = eElement.getElementsByTagName("port_20").item(0).getTextContent();
					Configure.port_21 = eElement.getElementsByTagName("port_21").item(0).getTextContent();
					Configure.port_22 = eElement.getElementsByTagName("port_22").item(0).getTextContent();
					Configure.port_23 = eElement.getElementsByTagName("port_23").item(0).getTextContent();
					Configure.port_24 = eElement.getElementsByTagName("port_24").item(0).getTextContent();
					Configure.port_25 = eElement.getElementsByTagName("port_25").item(0).getTextContent();
					Configure.port_26 = eElement.getElementsByTagName("port_26").item(0).getTextContent();
					Configure.port_27 = eElement.getElementsByTagName("port_27").item(0).getTextContent();
					Configure.port_28 = eElement.getElementsByTagName("port_28").item(0).getTextContent();
					Configure.port_29 = eElement.getElementsByTagName("port_29").item(0).getTextContent();
					Configure.port_30 = eElement.getElementsByTagName("port_30").item(0).getTextContent();
					Configure.port_31 = eElement.getElementsByTagName("port_31").item(0).getTextContent();
					Configure.port_32 = eElement.getElementsByTagName("port_32").item(0).getTextContent();
					Configure.port_33 = eElement.getElementsByTagName("port_33").item(0).getTextContent();
					Configure.port_34 = eElement.getElementsByTagName("port_34").item(0).getTextContent();
					Configure.port_35 = eElement.getElementsByTagName("port_35").item(0).getTextContent();
					Configure.port_36 = eElement.getElementsByTagName("port_36").item(0).getTextContent();
					Configure.port_37 = eElement.getElementsByTagName("port_37").item(0).getTextContent();
					Configure.port_38 = eElement.getElementsByTagName("port_38").item(0).getTextContent();
					Configure.port_39 = eElement.getElementsByTagName("port_39").item(0).getTextContent();
					Configure.port_40 = eElement.getElementsByTagName("port_40").item(0).getTextContent();
					Configure.port_41 = eElement.getElementsByTagName("port_41").item(0).getTextContent();
					Configure.port_42 = eElement.getElementsByTagName("port_42").item(0).getTextContent();
					Configure.port_43 = eElement.getElementsByTagName("port_43").item(0).getTextContent();
					Configure.port_44 = eElement.getElementsByTagName("port_44").item(0).getTextContent();
					Configure.port_45 = eElement.getElementsByTagName("port_45").item(0).getTextContent();
					Configure.port_46 = eElement.getElementsByTagName("port_46").item(0).getTextContent();
					Configure.port_47 = eElement.getElementsByTagName("port_47").item(0).getTextContent();
					Configure.port_48 = eElement.getElementsByTagName("port_48").item(0).getTextContent();
					Configure.port_49 = eElement.getElementsByTagName("port_49").item(0).getTextContent();
					Configure.port_50 = eElement.getElementsByTagName("port_50").item(0).getTextContent();
					Configure.port_51 = eElement.getElementsByTagName("port_51").item(0).getTextContent();
					Configure.port_52 = eElement.getElementsByTagName("port_52").item(0).getTextContent();
					Configure.port_53 = eElement.getElementsByTagName("port_53").item(0).getTextContent();
					Configure.port_54 = eElement.getElementsByTagName("port_54").item(0).getTextContent();
					Configure.port_55 = eElement.getElementsByTagName("port_55").item(0).getTextContent();
					Configure.port_56 = eElement.getElementsByTagName("port_56").item(0).getTextContent();
					
					Configure.slot_1 = eElement.getElementsByTagName("slot_1").item(0).getTextContent();
					Configure.slot_2 = eElement.getElementsByTagName("slot_2").item(0).getTextContent();
					Configure.slot_3 = eElement.getElementsByTagName("slot_3").item(0).getTextContent();
					Configure.slot_4 = eElement.getElementsByTagName("slot_4").item(0).getTextContent();
					Configure.slot_5 = eElement.getElementsByTagName("slot_5").item(0).getTextContent();
					Configure.slot_6 = eElement.getElementsByTagName("slot_6").item(0).getTextContent();
					Configure.slot_7 = eElement.getElementsByTagName("slot_7").item(0).getTextContent();
					Configure.slot_8 = eElement.getElementsByTagName("slot_8").item(0).getTextContent();
					Configure.slot_9 = eElement.getElementsByTagName("slot_9").item(0).getTextContent();
					Configure.slot_10 = eElement.getElementsByTagName("slot_10").item(0).getTextContent();
					Configure.slot_11 = eElement.getElementsByTagName("slot_11").item(0).getTextContent();
					Configure.slot_12 = eElement.getElementsByTagName("slot_12").item(0).getTextContent();
					Configure.slot_13 = eElement.getElementsByTagName("slot_13").item(0).getTextContent();
					Configure.slot_14 = eElement.getElementsByTagName("slot_14").item(0).getTextContent();
					Configure.slot_15 = eElement.getElementsByTagName("slot_15").item(0).getTextContent();
					Configure.slot_16 = eElement.getElementsByTagName("slot_16").item(0).getTextContent();
					Configure.slot_17 = eElement.getElementsByTagName("slot_17").item(0).getTextContent();
					Configure.slot_18 = eElement.getElementsByTagName("slot_18").item(0).getTextContent();
					Configure.slot_19 = eElement.getElementsByTagName("slot_19").item(0).getTextContent();
					Configure.slot_20 = eElement.getElementsByTagName("slot_20").item(0).getTextContent();	
					Configure.slot_21 = eElement.getElementsByTagName("slot_21").item(0).getTextContent();
					Configure.slot_22 = eElement.getElementsByTagName("slot_22").item(0).getTextContent();
					Configure.slot_23 = eElement.getElementsByTagName("slot_23").item(0).getTextContent();
					Configure.slot_24 = eElement.getElementsByTagName("slot_24").item(0).getTextContent();
					Configure.slot_25 = eElement.getElementsByTagName("slot_25").item(0).getTextContent();
					Configure.slot_26 = eElement.getElementsByTagName("slot_26").item(0).getTextContent();
					Configure.slot_27 = eElement.getElementsByTagName("slot_27").item(0).getTextContent();
					Configure.slot_28 = eElement.getElementsByTagName("slot_28").item(0).getTextContent();
					Configure.slot_29 = eElement.getElementsByTagName("slot_29").item(0).getTextContent();
					Configure.slot_30 = eElement.getElementsByTagName("slot_30").item(0).getTextContent();					
					Configure.slot_31 = eElement.getElementsByTagName("slot_31").item(0).getTextContent();
					Configure.slot_32 = eElement.getElementsByTagName("slot_32").item(0).getTextContent();
					Configure.slot_33 = eElement.getElementsByTagName("slot_33").item(0).getTextContent();
					Configure.slot_34 = eElement.getElementsByTagName("slot_34").item(0).getTextContent();
					Configure.slot_35 = eElement.getElementsByTagName("slot_35").item(0).getTextContent();
					Configure.slot_36 = eElement.getElementsByTagName("slot_36").item(0).getTextContent();
					Configure.slot_37 = eElement.getElementsByTagName("slot_37").item(0).getTextContent();
					Configure.slot_38 = eElement.getElementsByTagName("slot_38").item(0).getTextContent();
					Configure.slot_39 = eElement.getElementsByTagName("slot_39").item(0).getTextContent();
					Configure.slot_40 = eElement.getElementsByTagName("slot_40").item(0).getTextContent();					
					Configure.slot_41 = eElement.getElementsByTagName("slot_41").item(0).getTextContent();
					Configure.slot_42 = eElement.getElementsByTagName("slot_42").item(0).getTextContent();
					Configure.slot_43 = eElement.getElementsByTagName("slot_43").item(0).getTextContent();
					Configure.slot_44 = eElement.getElementsByTagName("slot_44").item(0).getTextContent();
					Configure.slot_45 = eElement.getElementsByTagName("slot_45").item(0).getTextContent();
					Configure.slot_46 = eElement.getElementsByTagName("slot_46").item(0).getTextContent();
					Configure.slot_47 = eElement.getElementsByTagName("slot_47").item(0).getTextContent();
					Configure.slot_48 = eElement.getElementsByTagName("slot_48").item(0).getTextContent();
					Configure.slot_49 = eElement.getElementsByTagName("slot_49").item(0).getTextContent();
					Configure.slot_50 = eElement.getElementsByTagName("slot_50").item(0).getTextContent();					
					Configure.slot_51 = eElement.getElementsByTagName("slot_51").item(0).getTextContent();
					Configure.slot_52 = eElement.getElementsByTagName("slot_52").item(0).getTextContent();
					Configure.slot_53 = eElement.getElementsByTagName("slot_53").item(0).getTextContent();
					Configure.slot_54 = eElement.getElementsByTagName("slot_54").item(0).getTextContent();
					Configure.slot_55 = eElement.getElementsByTagName("slot_55").item(0).getTextContent();
					Configure.slot_56 = eElement.getElementsByTagName("slot_56").item(0).getTextContent();
																
				}	
				
			}
			
		    } catch (Exception e) {
			e.printStackTrace();
		    }finally{
		    	
		    	try {

					File fXmlFile = new File(ruta_video);
					
					DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
					DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
					Document doc = dBuilder.parse(fXmlFile);

					doc.getDocumentElement().normalize();

					System.out.println("\n");
					System.out.println("Elemento principal :" + doc.getDocumentElement().getNodeName());

					NodeList nList = doc.getElementsByTagName("config");

					for (int temp = 0; temp < nList.getLength(); temp++) {

						Node nNode = nList.item(temp);

						System.out.println("\nConfiguracion video cargada :" + nNode.getNodeName());
						System.out.println("\n");

						if (nNode.getNodeType() == Node.ELEMENT_NODE) {

							Element eElement = (Element) nNode;
							
							Configure.weigth_aplicacion = Integer.parseInt(eElement.getElementsByTagName("weigth_aplicacion").item(0).getTextContent());
							System.out.println(Configure.weigth_aplicacion);
							
							Configure.height_aplicacion = Integer.parseInt(eElement.getElementsByTagName("height_aplicacion").item(0).getTextContent());
							System.out.println(Configure.height_aplicacion);
							
							Configure.video_direction = eElement.getElementsByTagName("video_direction").item(0).getTextContent();
							System.out.println(Configure.video_direction);
							
							Configure.weight_simple_screen = Integer.parseInt(eElement.getElementsByTagName("weight_simple_screen").item(0).getTextContent());
							System.out.println(Configure.weight_simple_screen);
							
							Configure.height_simple_screen = Integer.parseInt(eElement.getElementsByTagName("height_simple_screen").item(0).getTextContent());
							System.out.println(Configure.height_simple_screen);
							
							Configure.weight_double_screen = Integer.parseInt(eElement.getElementsByTagName("weight_double_screen").item(0).getTextContent());
							System.out.println(Configure.weight_double_screen);
							
							Configure.height_double_screen = Integer.parseInt(eElement.getElementsByTagName("height_double_screen").item(0).getTextContent());
							System.out.println(Configure.height_double_screen);
							
							Configure.video_time = Integer.parseInt(eElement.getElementsByTagName("video_time").item(0).getTextContent());
							System.out.println(Configure.video_time);
							
							Configure.double_screen = eElement.getElementsByTagName("double_screen").item(0).getTextContent();
							System.out.println(Configure.double_screen);
							
							Configure.screen_position_weight = Integer.parseInt(eElement.getElementsByTagName("screen_position_weight").item(0).getTextContent());
							System.out.println(Configure.screen_position_weight);
							
							Configure.screen_position_height = Integer.parseInt(eElement.getElementsByTagName("screen_position_height").item(0).getTextContent());				
							System.out.println(Configure.screen_position_height);
							
						}
		   
					}
		    	
		    	}catch (Exception e) {
				
		    		e.printStackTrace();
					
		    	}
	
		  }
	}

}
