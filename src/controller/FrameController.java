package controller;

import fileManager.Giocatore;
import fileManager.NessunGiocatore;
import fileManager.UserDataManager;
import gui.MainFrame;
import gui.Utility;

import java.awt.EventQueue;

/**
 * 
 * @author Martino De Simoni
 * 
 * Controller del frame principale (e unico in questo progetto), e master dei vari panelController.
 *   
 * Classe disegnata ad hoc e difficilmente riutilizzabile.
 * 
 */



public class FrameController extends MasterPanelController implements Runnable {

	//Stringhe-ID che il frameController passa ai PanelController per riconoscerli. Non devono essere nè visualizzate nè tradotte
	private final String menuMessage = "menù";
	private final String userChoiceMessage = "userChoice";
	private final String gameMessage = "game";
	private final String optionsMessage = "options";
	private final String exitMessage = "exit";
	//Oggetti per operare su file
	private Giocatore g = NessunGiocatore.nessunGiocatore; //può cambiare a seconda della scelta utente. Importante non mettere questo campo a final
	private final UserDataManager dataManager;
	
	public FrameController(){
		
		frame = new MainFrame(gui.Utility.title,Utility.logo );
		dataManager = new UserDataManager( controller.Utility.fileDatiUtenti );

	}
	
	public void plantsVsZombies() {
		
		UserChoiceController userChoice = new UserChoiceController( dataManager , frame, userChoiceMessage,this);
		slaves.put(userChoiceMessage,userChoice);
		
		frame.setMainPanel(slaves.get(userChoiceMessage).getControlledPanel(), true);
		frame.setVisible(true);
		slaves.get(userChoiceMessage).run();
		
	}	

	/*
	 * Ogni blocco che comincia con un if descrive la logica relativa al controller definito nella clausola.
	 * Per esempio, nel blocco if (msg==MenuMessage){} si definisce il comportamento del Pannello del menù.
	 * 
	 * Lascio notare che le stringhe non devono solo fare match, ma devono proprio essere la stessa.
	 */
	/**
	 * Gli slave notificano al master la loro terminazione, tramite l'ID che il master consegna loro, dai costruttori.
	 * 
	 *  Primo argomento: ID, passato dal master, del PanelController-slave che richiama il metodo.
	 *  Secondo argomento: argomenti utili all'esecuzione.
	 */
	@Override
	public void notifyMaster(String msg, Object args) {
		
		if (msg==menuMessage){ 
			
			//Il secondo argomento è l'id del PanelController a cui si vuole passare
			if( (String) args == userChoiceMessage) {
				
				//cambio di utente: togli tutto
				slaves.clear(); 
				frame.removeAll();
				this.frame.setVisible(false);
				//ricomincia da capo 
				new FrameController().plantsVsZombies(); 
				
			}
				
			else if ( (String) args == optionsMessage) {}
			
			else if ( (String) args == gameMessage) {}
		
			else if ( (String) args == exitMessage) {
				
				dataManager.salvaGiocatore(g);
				System.exit(0);
				
			}
			
		} else if(msg==userChoiceMessage){ 
			//può andare solo al menu, il secondo argomento è il giocatore selezionato
			g = (Giocatore) args;
			
			MenuController menu = new MenuController( g, menuMessage,gameMessage, optionsMessage,userChoiceMessage,exitMessage,this);
			slaves.put(menuMessage, menu);
			
			frame.setMainPanel( slaves.get(menuMessage).getControlledPanel(), true);
			slaves.get(menuMessage).run();
			
		} else if(msg==gameMessage){
			
		} else if(msg==optionsMessage){
			
		}
		
	}

	/*
	 * Il frame non fa nulla di particolare..
	 */
	@Override
	public void notifyController(String msg) {
		
	}
	

	@Override
	public void run() { //alias di plantsVsZombies()
		
		this.plantsVsZombies(); 
		
	}

	public static void main(String args[]){
		
		 EventQueue.invokeLater(new Runnable(){
		     public void run(){
		         try{
		
		        	 new FrameController().run();
		
		}catch(Exception e){
		             e.printStackTrace();
		         }

		
		     
		
		     }});
		
	}
	
}
