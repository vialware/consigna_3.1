package utilities;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

public class Http
{
  private String urls;
  
  public void enviar(String envio)
  {
    this.urls = envio;
    try
    {
      URL url = new URL(this.urls);
      URLConnection conexion = url.openConnection();
      conexion.connect();
      
      InputStream is = conexion.getInputStream();
      BufferedReader br = new BufferedReader(new InputStreamReader(is));
      char[] buffer = new char['?'];
      int leido;
      while ((leido = br.read(buffer)) > 0)
      {
        
        System.out.println(new String(buffer, 0, leido));
      }
    }
    catch (MalformedURLException e)
    {
      e.printStackTrace();
    }
    catch (IOException e)
    {
      e.printStackTrace();
    }
  }
}
