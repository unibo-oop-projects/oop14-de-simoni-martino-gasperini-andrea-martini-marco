package controller;

import fileManager.Giocatore;
import gui.MenuPanel;

/**
 * 
 * @author Martino De Simoni
 * 
 * Controller del pannello del menù.
 * 
 * La classe implementa il pattern mvc e compone la view.
 * La presente è una classe totalmente "stupida", che definisce la sola grafica relegando al controller quasi qualsiasi azione 
 * di logica.
 *
 * Nonostante sia stata disegnata ad hoc, la classe è in buona parte riutilizzabile.
 *
 */

public class MenuController extends PanelController<MenuPanel> {
		
	private final Giocatore g;
	
	
	//Stringhe per farsi notificare dal controlledPanel
	private final String gameMessage;
	private final String optionsMessage;
	private final String userChoiceMessage;
	private final String exitMessage;
	//Stringhe per notificare il master
	private final String slaveTermination;
	
	public MenuController(final Giocatore _g,final String termination,final String game,final String options,
											final String userChoice,final String exit, final  MasterPanelController _master ){
		
		g = _g;
		gameMessage = game;
		optionsMessage = options;
		userChoiceMessage = userChoice;
		slaveTermination = termination;
		exitMessage = exit;
		
		this.master = _master;
		
		controlledPanel = new MenuPanel( game, options, userChoice, exit, this, g );
	
	}

	
	@Override
	public void slaveHasTerminated(Object obj) {
		
		this.controlledPanel.setVisible(false); // questo pannello resta in memoria
		
	}

	@Override
	public void notifyController(String msg) {
		
		if( msg == gameMessage){
			
			master.notifyMaster(slaveTermination, gameMessage );
			
		}
		else if( msg == optionsMessage){
			
			master.notifyMaster(slaveTermination, optionsMessage );

		}
		else if( msg == userChoiceMessage){
			
			this.slaveHasTerminated(null);
			master.notifyMaster(slaveTermination, userChoiceMessage );

			
		}
		
		else if(msg == exitMessage){
			
			this.slaveHasTerminated(null);
			master.notifyMaster(slaveTermination, exitMessage );
		}
		
	}

	@Override
	public void run() {
		this.controlledPanel.setVisible(true);
	}
	
}
