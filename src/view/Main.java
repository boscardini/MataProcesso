package view;

import java.util.Scanner;
import controller.KillController;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        KillController pkill= new KillController();
        Scanner scanner= new Scanner(System.in);
        int opção=0;
        
       
        	System.out.println ("\n Escolha uma opção:"+"\n 1-Listar processos"+"\n 2-Matar processo com PID"+"\n 3-Matar processo por Nome"+"\n 4-Finalizar a aplicação");
        	opção= scanner.nextInt();
        	scanner.nextLine();
        	if (opção==1) {
        		pkill.listaProcessos();}
        		
        	else if(opção==2){
        		
        		System.out.println ("Digite o PID do processo");
        		String pid= scanner.nextLine();
        		pkill.mataPid(pid);
        	}
        		
        	else if(opção==3){
        		
        		System.out.println ("Digite o nome do processo");
        		String Nome= scanner.nextLine();
        		pkill.mataNome(Nome);}
        	
        	else if(opção==4) {
        		System.out.println("Processo finalizado");}
        	else { 
        		System.out.println ("Opção Invalida");
        		
        	
        	
        }
        
       
	}

}