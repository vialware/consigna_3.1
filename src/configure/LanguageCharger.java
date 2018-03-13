package configure;

import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import configure.Idioma;

public class LanguageCharger {

	public String idioma;
	
	public LanguageCharger(String idioma) {
		super();
		// TODO Auto-generated constructor stub
		this.idioma = idioma;
	}
	
	public LanguageCharger() {
		super();
		System.out.println("\nLanguageCharger activo ...\n");
	}

	public String getIdioma() {
		return idioma;
	}

	public void setIdioma(String idioma) {
		this.idioma = idioma;
	}
	
	public void getFromConfigure(String idioma){
				
		ClassLoader charger = getClass().getClassLoader();
		System.out.println("Procediendo a cargar ruta ... \n");
		String ruta = "/Program Files/consigna_3.0/idiomas/"+idioma+".xml";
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

			NodeList nList = doc.getElementsByTagName(idioma);

			for (int temp = 0; temp < nList.getLength(); temp++) {

				Node nNode = nList.item(temp);

				System.out.println("\nIdioma cargado :" + nNode.getNodeName());
				System.out.println("\n");

				if (nNode.getNodeType() == Node.ELEMENT_NODE) {

					Element eElement = (Element) nNode;
					
					/*
					 * 
					 * CARGA DE LITERALES:
					 * 
					 * 		- LOS LEE DEL XML Y LOS CARGA COMO VARIABLES ESTÁTICAS
					 * 
					 */
					
					Idioma.identificacion = eElement.getElementsByTagName("identificacion").item(0).getTextContent();
					Idioma.identificacion_dev = eElement.getElementsByTagName("identificacion_dev").item(0).getTextContent();
					Idioma.pedidoRetirado_1 = eElement.getElementsByTagName("pedidoRetirado_1").item(0).getTextContent();
					Idioma.pedidoRetirado_2 = eElement.getElementsByTagName("pedidoRetirado_2").item(0).getTextContent();
					Idioma.txt_btn_salir_operador = eElement.getElementsByTagName("txt_btn_salir_operador").item(0).getTextContent();
					Idioma.lbl_preparados_operador = eElement.getElementsByTagName("lbl_preparados_operador").item(0).getTextContent();
					Idioma.lbl_devueltos_operador = eElement.getElementsByTagName("lbl_devueltos_operador").item(0).getTextContent();
					Idioma.txt_info_puertaSeleccionada_operador = eElement.getElementsByTagName("txt_info_puertaSeleccionada_operador").item(0).getTextContent();
					Idioma.aviso_ningun_bulto_seleccionado_operador = eElement.getElementsByTagName("aviso_ningun_bulto_seleccionado_operador").item(0).getTextContent();
					Idioma.aviso_bulto_preparado_operador = eElement.getElementsByTagName("aviso_bulto_preparado_operador").item(0).getTextContent();
					Idioma.aviso_pulse_ok_operador = eElement.getElementsByTagName("aviso_pulse_ok_operador").item(0).getTextContent();
					Idioma.aviso_cierre_puerta_operador = eElement.getElementsByTagName("aviso_cierre_puerta_operador").item(0).getTextContent();
					Idioma.aviso_preparando_operador = eElement.getElementsByTagName("aviso_preparando_operador").item(0).getTextContent();
					Idioma.aviso_guarde_en_armario_operador = eElement.getElementsByTagName("aviso_guarde_en_armario_operador").item(0).getTextContent();
					Idioma.aviso_abriendo_puerta_operador = eElement.getElementsByTagName("aviso_abriendo_puerta_operador").item(0).getTextContent();
					Idioma.colocar = eElement.getElementsByTagName("colocar").item(0).getTextContent();
					Idioma.abrir = eElement.getElementsByTagName("abrir").item(0).getTextContent();
					Idioma.tu_pedido = eElement.getElementsByTagName("tu_pedido").item(0).getTextContent();
					
					
					/*
					 * 
					 * CARGA DE DISEÑOS:
					 * 
					 * 		- IGUAL QUE LOS LITERALES
					 * 
					 */
					
					Idioma.completado = eElement.getElementsByTagName("completado").item(0).getTextContent();
					Idioma.ayuda = eElement.getElementsByTagName("ayuda").item(0).getTextContent();
					Idioma.panel_bienvenida = eElement.getElementsByTagName("panel_bienvenida").item(0).getTextContent();
					Idioma.key_borrar = eElement.getElementsByTagName("key_borrar").item(0).getTextContent();
					Idioma.label_CodigoApertura = eElement.getElementsByTagName("label_CodigoApertura").item(0).getTextContent();
					Idioma.label_CodigoApertura_dark = eElement.getElementsByTagName("label_CodigoApertura_dark").item(0).getTextContent();
					Idioma.key_validar_dark = eElement.getElementsByTagName("key_validar_dark").item(0).getTextContent();
					Idioma.key_validar = eElement.getElementsByTagName("key_validar").item(0).getTextContent();
					Idioma.espere = eElement.getElementsByTagName("espere").item(0).getTextContent();
					Idioma.pin_incorrecto = eElement.getElementsByTagName("pin_incorrecto").item(0).getTextContent();
					Idioma.intente_de_nuevo = eElement.getElementsByTagName("intente_de_nuevo").item(0).getTextContent();
					Idioma.paso1_light = eElement.getElementsByTagName("paso1_light").item(0).getTextContent();
					Idioma.paso1_dark = eElement.getElementsByTagName("paso1_dark").item(0).getTextContent();
					Idioma.paso2_light = eElement.getElementsByTagName("paso2_light").item(0).getTextContent();
					Idioma.paso2_dark = eElement.getElementsByTagName("paso2_dark").item(0).getTextContent();
					Idioma.paso2_light_ok = eElement.getElementsByTagName("paso2_light_ok").item(0).getTextContent();
					Idioma.paso3_dark = eElement.getElementsByTagName("paso3_dark").item(0).getTextContent();
					Idioma.paso3_light = eElement.getElementsByTagName("paso3_light").item(0).getTextContent();
					Idioma.key_comenzar = eElement.getElementsByTagName("key_comenzar").item(0).getTextContent();
					Idioma.fondo_general = eElement.getElementsByTagName("fondo_general").item(0).getTextContent();
					Idioma.pendiente_dark = eElement.getElementsByTagName("pendiente_dark").item(0).getTextContent();
					Idioma.pendiente_light = eElement.getElementsByTagName("pendiente_light").item(0).getTextContent();
					Idioma.encurso = eElement.getElementsByTagName("encurso").item(0).getTextContent();
					Idioma.entregado = eElement.getElementsByTagName("entregado").item(0).getTextContent();
					Idioma.logo_alcampo = eElement.getElementsByTagName("logo_alcampo").item(0).getTextContent();
					Idioma.flag = eElement.getElementsByTagName("flag").item(0).getTextContent();
					Idioma.trabajando = eElement.getElementsByTagName("trabajando").item(0).getTextContent();
					Idioma.max_intentos = eElement.getElementsByTagName("max_intentos").item(0).getTextContent();
					
				}	
				
			}
			
		    } catch (Exception e) {
			e.printStackTrace();
		    }
	
		  }

}
