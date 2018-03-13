package utilities;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import javax.security.cert.X509Certificate;
import javax.swing.JOptionPane;
import javax.xml.bind.DatatypeConverter;


public class updateConsigmentStatus{
	
	private static String HOST = "";//PONER AQUI EL HOST CONTRA EL QUE SE QUIERE TRABAJAR (Ya lo pone cuando le pasamos los parámetros)
	private final static String USUARIO = "liferay";
	private final static String PASSWORD = "liferay";
	private final static String METHOD = "POST"; 
	
	public static void main(String[] args) {
		String resultado = "";
		
		if(args[0].equals("--help")){
			resultado = "<host> < numPedido> <estado> <fechaCambio> <horaCambio>"
						+ "\n ejemplo: int-web.alcampo.es 080325135 T 2016/03/16 12:55:00"
						+ "\n\t* host: nombre del dominio donde se ubica el WS"
						+ "\n\t* numPedido: cadena de texto con el número de pedido. El pedido no puede tener asignado un servicio de logística externo. El estado del pedido debe ser \"preparado y esperando para envÃ­o\""
						+ "\n\t* estado: Los valores posibles son \"T\" (en consigna) o \"R\" (fuera de consigna) si el estado enviado es \"R\" es subestado del pedido no puede ser \"ON_CONSIGMENT\""
						+ "\n\t* fechaCambio: es una cadena de texto con el formato \"yyyy/MM/dd\""
						+ "\n\t* HoraCambio: es una cadena de texto con el formato \"HH:mm:ss\""
						+ "\n\t* "
						+ "\n\t* Respuesta: "
						+ "\n\t* <html>"
						+ "\n\t*  	   <head>"
						+ "\n\t*    </head>"
						+ "\n\t*      <body>"
						+ "\n\t*		  [nÃºmero identificador del pedido o cÃ³digo de error]"
						+ "\n\t*    </body>"
						+ "\n\t* </thml>";
		}else if(args.length == 5){
		
			HOST = args[0];
			String numPedido = args[1];
			String estado = args[2];
			String fechaCambio = args[3] + " " + args[4];
			
			updateConsigmentStatus ws = new updateConsigmentStatus();
		
			try {
				resultado = ws.invokeWS(numPedido, estado, fechaCambio);
			} catch (IOException e) {
				e.printStackTrace();
				resultado = "Error de conexión";
			}
		}else{
			resultado = "Faltan parametros por informar o los parametros no estan informados correctamente.";
		}
		
		System.out.println(resultado);
	}
	
	/**
	 * metodo encargado de realizar la llamada al servicio 
	 * numPedido: cadena de texto con el número de pedido. El pedido no puede tener asignado un servicio de logística externo. El estado del pedido debe ser preparado y esperando para envío
	 * estado: Los valores posibles son "T" (en consigna) o "R" (fuera de consigna) si el estado enviado es "R" es subestado del pedido no puede ser "ON_CONSIGMENT"
	 * fechaCambio: es una cadena de texto con el formato "yyyy/MM/dd HH:mm:ss"
	 * 
	 * Respuesta: 
	 * <html>
	 *  	<head>
	 *    </head>
	 *      <body>
	 *		  [número identificador del pedido o código de error]
	 *    </body>
	 * </thml>
	 * @throws IOException 
	 * @throws JSONException 
	 */
	public String invokeWS(String numPedido, String estado, String fechaCambio) throws IOException
	{
		/**
		
		try {
			overridePKIXInfo();  //TODO !!!! NO USAR EN PRODUCCION !!! VER COMENTARIO DEL METODO
		} catch (KeyManagementException | NoSuchAlgorithmException e) {
			e.printStackTrace();
		}
		
		**/
		
		String token = getToken();
		
		StringBuffer urlStringUser = new StringBuffer();
		urlStringUser	.append("https")
						.append("://")
						.append(HOST) 
						.append("/api/v1/almiIntegration/updateConsigmentStatus?access_token=" + token); //url relativa del WS + token

		URL obj = new URL(urlStringUser.toString());
		HttpsURLConnection httpURLConnection = (HttpsURLConnection) obj.openConnection();
		
		//httpURLConnection.addRequestProperty("Authorization", "Bearer "	+ jsonObject);
		httpURLConnection.setRequestProperty( "Content-Type", "application/x-www-form-urlencoded"); 
		httpURLConnection.setRequestProperty( "charset", "utf-8");
		httpURLConnection.setRequestMethod(METHOD);
		httpURLConnection.setDoOutput(true);
		httpURLConnection.setDoInput(true);
		httpURLConnection.setUseCaches(false);

		//anadimos los parametros
		DataOutputStream wr = new DataOutputStream(httpURLConnection.getOutputStream());
		
		StringBuffer params = new StringBuffer();
		params.append("numPedido=");
		params.append(numPedido);
		params.append("&estado=");
		params.append(estado);
		params.append("&fechaCambio=");
		params.append(fechaCambio);
		
		wr.writeBytes(params.toString());

		wr.flush();
		wr.close();	
		
		// Obtenemos la respuesta
		InputStream secuenciaEntrada = httpURLConnection.getInputStream();
		BufferedReader bufer = new BufferedReader(new InputStreamReader(secuenciaEntrada));
		StringBuffer respuesta = new StringBuffer();
		String linea;
		while ((linea = bufer.readLine()) != null) {
			respuesta.append(linea);
			respuesta.append('\r');
		}
		
		bufer.close();
		secuenciaEntrada.close();
		return respuesta.toString();
	}
	
	
	/**
	 * Metodo encargado de obtener el token de seguridad
	 * @throws IOException 
	 */
	private String getToken() throws IOException
	{
		StringBuffer urlString = new StringBuffer();
		urlString	.append("https")
					.append("://")
					.append(HOST)
					.append("/api/oauth/token");
		
		URL url = new URL(urlString.toString());
		
		HttpURLConnection connection = (HttpURLConnection)url.openConnection();
		connection.setRequestMethod("POST");
		connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

		String credentials = PASSWORD + ":" + USUARIO;
		
		connection.setRequestProperty("Authorization", "Basic " + DatatypeConverter.printBase64Binary(credentials.getBytes()));

		connection.setUseCaches (false);
		connection.setDoInput(true);
		connection.setDoOutput(true);

		// Send request
		DataOutputStream wr = new DataOutputStream (connection.getOutputStream());
		wr.writeBytes ("grant_type=client_credentials");
		wr.flush ();
		wr.close ();

		// Get Response for receiving access token
		InputStream is = connection.getInputStream();
		BufferedReader rd = new BufferedReader(new InputStreamReader(is));
		String line;
		StringBuffer response = new StringBuffer();
		while((line = rd.readLine()) != null) {
			if(line.indexOf("access_token") != -1){
				String[] lineToken = line.split(":");
				response.append(lineToken[1].replaceAll("\"", "").replaceAll(",", "").trim());
			}
		}
		rd.close();
		is.close();
		return response.toString(); 
	}

	/**
	 * Metodo encargado de darnos acceso por SSL obteniendo un certificado autofirmado.
	 * !!!! NO USAR EN PRODUCCION !!!
	 * @throws NoSuchAlgorithmException
	 * @throws KeyManagementException
	 */
	private void overridePKIXInfo() throws NoSuchAlgorithmException, KeyManagementException
	{
        /* Start of Fix */
        TrustManager[] trustAllCerts = new TrustManager[] { new X509TrustManager() {
            public java.security.cert.X509Certificate[] getAcceptedIssuers() { return null; }
            @SuppressWarnings("unused")
			public void checkClientTrusted(X509Certificate[] certs, String authType) { }
            @SuppressWarnings("unused")
			public void checkServerTrusted(X509Certificate[] certs, String authType) { }
			@Override
			public void checkClientTrusted(
					java.security.cert.X509Certificate[] arg0, String arg1)
					throws CertificateException {
			}
			@Override
			public void checkServerTrusted(
					java.security.cert.X509Certificate[] arg0, String arg1)
					throws CertificateException {
			}

        } };

        SSLContext sc = SSLContext.getInstance("SSL");
        sc.init(null, trustAllCerts, new java.security.SecureRandom());
        HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());

        // Create all-trusting host name verifier
        HostnameVerifier allHostsValid = new HostnameVerifier() {
			@Override
			public boolean verify(String arg0, SSLSession arg1) {
				return true;
			}
        };
        // Install the all-trusting host verifier
        HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid);
        /* End of the fix*/		
	}
}