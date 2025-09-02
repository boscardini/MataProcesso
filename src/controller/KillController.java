package controller;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.nio.charset.Charset;
import java.util.Scanner;
public class KillController {
	private String os () 
	{
		return System.getProperty ("os.name");
		
		}
	
	public String nomedosistemaoperacional () {
		return os();
		
	}
	
	public void listaProcessos () {
		
		String sistemaoperacional = os();
		String comando= null;
		
		if (sistemaoperacional.contains("Win")) {
			comando= "TASKLIST /FO TABLE";
		} else if (sistemaoperacional.contains("nux")) {
			comando= "ps -ef";
			}
		
		try {
			
			Process proc=Runtime.getRuntime().exec(comando);
			InputStream fluxo=proc.getInputStream();
			InputStreamReader leitor= new InputStreamReader(fluxo, Charset.forName("CP850"));
			BufferedReader buffer= new BufferedReader(leitor);
			String linha = buffer.readLine();
			
			while (linha!=null) {
				System.out.println (linha);
				linha = buffer.readLine();
			}
			
			buffer.close();
			leitor.close();
			fluxo.close();
			
		}catch (Exception e) {
			String msg=e.getMessage();
			System.err.println(msg);
			
		}
	
	}	
	
	public void mataPid (String Pid) {
		String sistemaoperacional = os();
		String comando = null;
	
		if (sistemaoperacional.contains("Win")) {
			comando= "TASKKILL /PID "+Pid;
		}else if (sistemaoperacional.contains("nux")){
		comando="kill -9 "+Pid;}
try {
			
			Process proc=Runtime.getRuntime().exec(comando);
            
			
		
		
	}catch (Exception e) {
		String msg=e.getMessage();
		System.err.println(msg);
	}
	}	
	
	public void mataNome (String nome) {
		String sistemaoperacional= os();
		String comando= null;
		if (sistemaoperacional.contains("Win")) {
			comando="TASKKILL /IM "+nome;
			
		}else if(sistemaoperacional.contains("nux")){
 
			comando="pkill-f"+nome;
		}
		
		try {
			Process proc= Runtime.getRuntime().exec(comando);
			
		
		}catch (Exception e) {
			String msg=e.getMessage ();
			System.err.println(msg);
		}
	}
}