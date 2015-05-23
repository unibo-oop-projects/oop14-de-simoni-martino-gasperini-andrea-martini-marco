package controller;

import fileManager.Giocatore;
import fileManager.UserDataManager;
import gui.MyFrame;
import gui.UserChoicePanel;

import java.util.HashSet;

/**
 * 
 * @author Martino De Simoni
 * 
 * Controller del pannello di scelta utente.
 * 
 * La classe implementa il pattern mvc e compone la view.
 * La presente è una classe totalmente "stupida", che definisce la sola grafica relegando al controller quasi qualsiasi azione 
 * di logica.
 *
 * La classe è difficilmente riutilizzabile. Sarebbe più semplice ricominciare da capo e prendere a modello gli altri controller.
 *
 */

public class UserChoiceController extends InsertionPanelController<String, UserChoicePanel> {

	private final UserDataManager dataManager;
	//Stringhe di notifica del controller
	private final String slaveTermination;
	private final String remove = "remove";
	private final String addByDialog = "addByDialog";
	
	public UserChoiceController( final UserDataManager _dataManager , final MyFrame frame, final String terminationString, 
																							final MasterPanelController master){
		
		this.master = master;
		this.slaveTermination = terminationString;
		this.frame = frame;
		dataManager = _dataManager;
		
		//Trasformare un HashSet<Giocatore> in un HashSet<String> con i nomi dei giocatori
		this.set = new HashSet<>();
		HashSet<Giocatore> giocatori = dataManager.leggiDatiGiocatori();
				
		for(Giocatore g: giocatori){
				this.set.add( Utility.tokenToName(g.nome) );
			}
		//Fine stralcio
		
		controlledPanel = new UserChoicePanel( this.set, this,slaveTermination,remove,addByDialog, frame.getSize() ); //Il pannello deve stare qui, altrimenti: o l'oggetto di questa classe viene mandato come thread, o viene chiesto l'inserimento da JDialog di un nome utente prima che il pannello faccia parte del frame associato.
		
	}

	/*
	 *  L'overload mi serve per programmare la GUI: il MultipleChoicePanel non sa neanche da dove bisogna togliere la stringa. 
	 *  Mi sembra più corretto nell'ottica di incapsulamento e MVC, ma non è affatto un must. Più una finezza.
	 * 
	 */
	
	/**
	 * 
	 *  playerNames, in delete e insert, è l'insieme di stringhe che la gui deve visualizzare, non le etichette dei giocatori.
	
	 *  
	 */

	/**
	 * @param playerName Nome del giocatore in forma di stringa
	 */
	
    public void delete(final String playerName) {
		
		super.delete( playerName );
		dataManager.cancellaDatiGiocatore( playerName );

	}

    /**
	 * @param playerName Nome del giocatore in forma di stringa
	 */
    
	public void insert(final String playerName) {

		super.insert( Utility.tokenToName( playerName ) );
		dataManager.scriviDatiGiocatore( new Giocatore ( playerName ) );

	}
	

	@Override
	public void slaveHasTerminated(final Object obj) {
			
		this.controlledPanel.setVisible(false);// questo pannello resta in memoria
			
	}

	/*
	 * Questo metodo non va usato dalla view.
	 * 
	 * Vedo la view come un insieme "stupido" di elementi grafici. Trovo perciò inopportuno lasciar passare da view degli elementi
	 * utili all'elaborazione, ma farli prelevare dal controller sull'oggetto controllato.
	 * 
	 */
	/**
	 * Notifica al controller quale azione intraprendere sull'oggetto controllato.
	 * 
	 * Primo argomento: ID del pulsante passato dal controller al pannello
	 * Secondo argomento: argomento utile all'esecuzione. Poco o mai utilizzato.
	 * 
	 * Gli oggetti della view usano preferibilmente notifyController(String msg);
	 * 
	 */
	
	@Override
	public void notifyController(final String msg) {
		
		if (msg==this.addByDialog) {
			
			String newPlayer = Utility.tokenToName( ( (UserChoicePanel) controlledPanel) .inputByDialog(gui.Utility.title,
																								gui.Utility.addUserQuestion) );
			
			if(newPlayer!=null){ 
				if (this.controlledPanel.getChoices().contains(newPlayer)) {
					this.controlledPanel.messageByDialog( gui.Utility.userAlreadyExistError );
					}
				else insert ( newPlayer );
			}
			
			this.controlledPanel.update( controlledPanel.getGraphics() );

		}
			
		else if (msg==this.remove) {
			
			delete( this.controlledPanel.getList().getSelectedValue());
			this.controlledPanel.update( controlledPanel.getGraphics() );

		}
		
		else if (msg==this.slaveTermination) {
			
			if( !this.controlledPanel.getList().isSelectionEmpty() ){ // se qualcosa è selezionato
				this.slaveHasTerminated(null);
				this.master.notifyMaster(slaveTermination, this.dataManager.cercaGiocatoreInFile( this.controlledPanel.getList().getSelectedValue() ));	
			}
			
		}
	}

/*
 * Lascio notare, che il set di Giocatore è vuoto solo in alcuni casi all'avvio. Altrimenti, per essere andati oltre
 * il pannello di inserimento utente, si deve aver creato un utente, quindi si ritorna senza l'inputDialog.
 * 
 * Questo risolve l'eventuale problema di una JDialog di input che compaia prima che il FrameController abbia selezionato 
 * il controlledPanel come mainPanel del frame associato. In alternativa, per dare sicurezza al codice, si potrebbe mandare
 * in esecuzione l'UserChoiceController come Thread, che è facile e veloce. Non mi sento di raccomandare l'utilizzo di thread
 * per questo gioco, che anche nella versione originale viene criticato per l'utilizzo grossolano delle prestazioni.
 * 
 */
	
public void run(){
		
		

		this.controlledPanel.setVisible(true);
		
		if(this.set.isEmpty()) this.notifyController(this.addByDialog);

	}


	
}
