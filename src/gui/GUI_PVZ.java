package gui;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.FlowLayout;

/**
 * 
 * 
 *  @author Martino De Simoni
 * 
 */


@SuppressWarnings("unused")
public class GUI_PVZ {
	
	private void sceltaUtente(){
		
		
	}
	
	/**
	 * Appunto: il vero main contiene:
	 * 
	 * sceltaUtente();
	 * Menu();
	 * 
	 * 
	 * Menu() contiene, fra le altre cose, Gioco() e il ritorno alla finestra di sceltaUtente(), che non deve essere cancellata.
	 * 
	 * Si salva usciti da Gioco(), e, se li mettiamo, da Market() e da Minigiochi(). Tanto non li mettiamo
	 * 
	 * @param args
	 */
	
	
	
	
	
	
	public static void main(String[] args){

		 EventQueue.invokeLater(new Runnable(){
		     public void run(){
		         try{
		
		MyFrame mainFrame = new MainFrame("Piante contro Zombie",Utility.logo );
		mainFrame.setVisible(true); //tecnicamente si fa quando si è finito..
		
		String[] ciao = {"ciao"};
		MultipleChoicePanel userChoice = new MultipleChoicePanel( ciao, Utility.ultimaCena);
		mainFrame.changeMainPanel(userChoice, true);
		
		
		}catch(Exception e){
		             e.printStackTrace();
		         }

		
		     
		
		     }});}

	}