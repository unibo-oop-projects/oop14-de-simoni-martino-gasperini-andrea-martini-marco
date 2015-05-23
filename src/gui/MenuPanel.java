package gui;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

import controller.PanelController;
import fileManager.Giocatore;

/**
 * 
 * @author Martino De Simoni 
 *
 * Da questo pannello si decide a quale altro dei pannelli passare, come in qualsiasi menù di gioco.
 *
 * La classe implementa il pattern mvc e compone la view.
 * La presente è una classe totalmente "stupida", che definisce la sola grafica relegando al controller quasi qualsiasi azione 
 * di logica.
 *
 * Eccezion fatta per i bottoni, la classe è totalmente riutilizzabile.
 * 
 */

public class MenuPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private final Giocatore g;
	//Bottoni
	private final JButton campaign;
	private final JButton options = new JButton (Utility.options);
	private final JButton backToUserChoice = new JButton (Utility.backToUserChoice);
	private final JButton exit = new JButton (Utility.saveAndExit);
	//Stringhe per notificare il controller
	private final String gameMessage;
	private final String optionsMessage;
	private final String userChoiceMessage;
	private final String exitMessage;
	//Controller
	private final PanelController<MenuPanel> controller;
	
	public MenuPanel(final String _game, final String _options, final String _userChoice, final String _exit,
						final PanelController<MenuPanel> _controller, final Giocatore _g){
		
		//Inizializzazione campi
		gameMessage = _game;
		optionsMessage = _options;
		userChoiceMessage = _userChoice;
		exitMessage = _exit;
		
		controller = _controller;
		
		g=_g;
		
		this.setLayout( new FlowLayout() );
		//Inizializzazione bottoni
		campaign = new JButton (Utility.playCampaign+" Livello "+this.g.livello);
		
		this.add(campaign);
		this.add(options);
		this.add(backToUserChoice);
		this.add(exit);
		
		campaign.addActionListener(e-> {
		       this.controller.notifyController( gameMessage );
		      });
			
		options.addActionListener(e-> {
			   this.controller.notifyController( optionsMessage );
		});
			
		backToUserChoice.addActionListener(e-> {	
			   this.controller.notifyController( userChoiceMessage );
		});
	
		exit.addActionListener(e-> {	
			   this.controller.notifyController( exitMessage );
		});
		
		this.setPreferredSize( getMaximumSize() );
		
	}
	
}
