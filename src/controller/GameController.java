package controller;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Vector;

import javax.swing.Timer;

import esseri.Attacco;
import esseri.Azione;
import esseri.Consumabili;
import esseri.Creazione;
import esseri.Essere;
import esseri.IEssere;
import esseri.Movimento;
import esseri.NessunAzione;
import esseri.NessunEssere;
import esseri.Pallino;
import esseri.Pianta;
import esseri.Posizione2D;
import esseri.Quadratino;
import esseri.TipoEssere;
import esseri.TipoTerreno;
import esseri.Zombi;
import fileManager.Giocatore;
import fileManager.LevelReader;
import fileManager.Livello;
import gui.GamePanel;
import gui.PlantButton;

/**
 * 
 * Controller del pannello di gioco. 
 * Le piante sono già state selezionate.
 * 
 * @author Martino De Simoni
 *
 */

@SuppressWarnings("unused")
public class GameController extends InsertionPanelController<Azione,GamePanel> implements ActionListener{

	
	
	private final Integer COLS = 9; //Per adesso impostato a valori di default. In una versione più sofisticata del gioco, il valore è specificato nel livello, e non è final
	private final Integer ROWS = 5; //Per adesso impostato a valori di default. In una versione più sofisticata del gioco, il valore è specificato nel livello, e non è final
	private final String shovel= "shovelMessage";
	private final String creation = "creationMessage";
	private final Giocatore g;
	private final Quadratino[][] zolle = new Quadratino[ROWS][COLS];
	private final Pallino[][] pallini = new Pallino[ROWS][COLS];
	private final Livello livello;
	private Timer timer;
	
	private String actionType;
	private String pianta;
	
	private boolean[] tosaerbaMangiato = new boolean[ROWS];
	private boolean perso = false;
	private boolean vinto = false;
	
	private Vector<PlantButton> plantButtons;
	private int soli= Utility.SOLI_A_INIZIO_LIVELLO;
	
	private int zombieRimasti;
	private int time_since_start=0;
	
	public GameController(final String filePathDatiLivelli, final Vector<PlantButton> _plantButtons,
			final MasterPanelController _master, final Giocatore _g, final String _panelID){
		
		livello = new LevelReader(filePathDatiLivelli).leggiDatiLivelli().get(_g.livello); 
		
		plantButtons = _plantButtons;

		master = _master;
		
		g = _g;
		
		this.panelID = _panelID;
		InsertionPanelController<Azione,?extends GamePanel> c = this;

		
	    controlledPanel = new GamePanel( plantButtons, COLS,ROWS,
				        			c, shovel, soli);

		

	}
	
	@Override
	public void slaveHasTerminated() {

		this.controlledPanel.setVisible(false); // questo pannello non resta in memoria
	
	}

	
	public void insert(Azione inserendum){
		
		super.insert(inserendum);
		
	}
	
	
	
	//TODO devo ricollegare questo metodo a quello sotto
	public void notifyController(String msg) {
		
		if(msg == shovel) notifyController( (Object) msg );
		//else if ( la stringa è una posizione ) fai il parse e passa la posizione
		else notifyController( (Object) msg); //altrimenti è il nome di una pianta
	}

	public void notifyController(Object msg) {
		
		if(msg instanceof String){
			
			boolean msgIsAPlantName=false;
			
			for(PlantButton p: this.plantButtons) {
				if( Boolean.logicalOr(msgIsAPlantName, p.getID().compareTo( (String) msg)==0 ) )
					 actionType = creation; //Se il messaggio corrisponde ad almeno uno dei nomi delle piante, allora dopo bisogna creare 
				if (p.getID().compareTo( (String) msg) == 0) pianta = (String) msg; 
			}
			
			if(msg == shovel) actionType = shovel;
		
		}
		else if(msg instanceof Posizione2D){
			
			Posizione2D pos = (Posizione2D) msg;
			int x = (int) pos.getX();
			int y = (int) pos.getY();
			if(actionType==creation ){
				//TODO crea una pianta, debug
				try {
					@SuppressWarnings("unchecked")
					Class<? extends Pianta> nuovaPianta = (Class<? extends Pianta>) Class.forName("esseri."+pianta); //Mette la pianta di cui ha preso prima il nome cliccando il bottone ( richiamando notifyController("Sparapallino"), tipo)
					Pianta pianta = (Pianta) nuovaPianta.newInstance();
					if(pianta.getSoliRichiesti()<=this.soli){
						zolle[y][x].setBeing( (Pianta) nuovaPianta.newInstance() );
						soli-=pianta.getSoliRichiesti();
					}
				
				} catch (Exception e) {
					e.printStackTrace();
				} 
				
			}
			else if (actionType==shovel){
				
				//TODO togli una pianta, debug
				if(zolle[y][x].getContainedBeing().getTipoEssere()==TipoEssere.PIANTA)
					eraseSquare(zolle[y][x]);
			}
		
		}
	}
	
	protected void esaurisciAttacco(Attacco attacco){
		
		int x = (int) attacco.doveAttaccare.getX();
		int y = (int) attacco.doveAttaccare.getY();
		
		if( areLegalCoordinates(x,y) && zolle[y][x].getContainedBeing().getTipoEssere()==attacco.chiAttaccare) {
			
			zolle[y][x].getContainedBeing().prendiDanno( attacco.danno.doubleValue() );
			
			if(zolle[y][x].getContainedBeing().isDead() ) {

				zolle[y][x].getContainedBeing().eseguireAllaMorte();
				eraseSquare( zolle[x][y]); 
				
				}
			
			}
		else esaudisciRichiesta( attacco.inCasoDiFallimento );
		
	}
	
	/**
	 * Esaurimento di una richiesa di movimento in orizzontale o verticale
	 */
	protected void esaurisciMovimento(Movimento movimento){
		
		int x = (int) movimento.doveSpostarsi.getX();
		int y = (int) movimento.doveSpostarsi.getY();
		
		IEssere chiSiMuove = movimento.chiSiMuove;
		if( ! ( chiSiMuove instanceof Pallino ) ){
			
			if( areLegalCoordinates(x,y) && zolle[y][x].canContain( chiSiMuove) ){
				
			zolle[y][x].setBeing( zolle[(int) movimento.posizioneDiChiSiMuove.getY()][(int) movimento.posizioneDiChiSiMuove.getX()].getContainedBeing() );
			eraseSquare( zolle[(int) movimento.posizioneDiChiSiMuove.getY()][(int) movimento.posizioneDiChiSiMuove.getX()] );
		   
			}			
		//TODO debug
		else if( movimento.chiSiMuove instanceof Zombi && x<0 ){ //uno zombie arriva in fondo e si mangia un tosaerba

			if( !tosaerbaMangiato[(int) movimento.doveSpostarsi.getY()] ) 
				tosaerbaMangiato[(int) movimento.doveSpostarsi.getY()]=true; //Gnam
			else perso = true; //Tosaerba già mangiato
	
			eraseSquare( zolle[(int) movimento.posizioneDiChiSiMuove.getY()][(int) movimento.posizioneDiChiSiMuove.getX()] ); //Lo zombie esce di scena
			
		}
		else esaudisciRichiesta( movimento.inCasoDiFallimento );

	}
		
		else if(  chiSiMuove instanceof Pallino)  { //Un pallino si sta muovendo
			
			if( ! (zolle[(int) movimento.posizioneDiChiSiMuove.getY()][(int) movimento.posizioneDiChiSiMuove.getX()].getContainedBeing() 
					instanceof Zombi )){//Se non c'è uno zombie il pallino va avanti
				
				pallini[y][x] =  pallini[(int) movimento.posizioneDiChiSiMuove.getY()][(int) movimento.posizioneDiChiSiMuove.getX()];
				pallini[(int) movimento.posizioneDiChiSiMuove.getY()][(int) movimento.posizioneDiChiSiMuove.getX()] = null; //TODO mettere NessunEssere.getInstance() quando la classe pallino sarà a posto
				
			}
			else  esaudisciRichiesta( movimento.inCasoDiFallimento ); //Il pallino attacca lo zombie (?)
			
		}
	
		
		
	}

	protected void esaurisciCreazione(Creazione creazione){
		
		int x = (int) creazione.doveCreare.getX();
		int y = (int) creazione.doveCreare.getY();
		if ( ! (creazione.cosaCreare instanceof Pallino) ){
		if( areLegalCoordinates(x,y) && zolle[y][x].isEmpty() ){
		
			zolle[y][x].setBeing( (IEssere) creazione.cosaCreare) ;
		
			}
		//ma se è un pallino o un consumabile attacca comunque
		else if (areLegalCoordinates(x,y) && !zolle[y][x].isEmpty() && creazione.cosaCreare instanceof Consumabili ) {
			
			
				//Se non c'è spazio per il consumabile, questi comunque attacca, ma senza aspettare. Sarebbe tutto più logico con le animazioni
				creazione.cosaCreare.faiRobe( creazione.cosaCreare.getTempoRichiesto(), this, new Posizione2D(x,y) );
			
		}
		}
		else if(creazione.cosaCreare instanceof Pallino){
			
			if(pallini[y][x]==null) //Quando la classe Pallino sarà a posto, pallini[y][x]==NessunEssere.getInstance()
				pallini[y][x] = (Pallino) creazione.cosaCreare;
			
		}
			
		else esaudisciRichiesta( creazione.inCasoDiFallimento );

	}
		
	
	/**
	 * 
	 * Esaudisce la richiesta espressa tramite l'azione inserita come parametro.
	 * esseriSenzienti e Pallini devono avere taglia uguale.
	 * 
	 * @param azioneGenerica 
	 * @param zolle
	 * @param pallini
	 */
	/*
	 * Per implementare i minigiochi, è più facile sovrascrivere questa funzione che le subordinate rispettive
	 */
	protected void esaudisciRichiesta( Azione azioneGenerica){
			
			if( azioneGenerica instanceof NessunAzione){} // non fare nulla
			
			else if(azioneGenerica instanceof Attacco){
				esaurisciAttacco( (Attacco) azioneGenerica );
			}
			
			else if(azioneGenerica instanceof Movimento){
				esaurisciMovimento((Movimento) azioneGenerica);	
			}
			
			else if(azioneGenerica instanceof Creazione){
				esaurisciCreazione((Creazione) azioneGenerica);
			}
		
			
		
	}
	
	private void esaudisciRichieste(){
		//TODO le richieste vanno ordinate (col comparator) e esaudite in ordine per evitare bug
		for(Azione azioneGenerica : this.set){
			
			esaudisciRichiesta(azioneGenerica);

			
			}
			
		
		
		set.clear();
	}
	
	@Override
	public void run() {


			
		this.controlledPanel.setVisible(true);


		for(int i=0;i<ROWS;i++)
			for(int j=0;j<COLS;j++){
				zolle[i][j] = new Quadratino(TipoTerreno.CORTILE, gui.Utility.erba); //Solo il livello del cortile per adesso
				zolle[i][j].setBeing( NessunEssere.getInstance() );
				
			}
		zombieRimasti = livello.numero_zombie;
		
	    timer = new Timer(Utility.TICK,this);
		timer.setRepeats(true);
		timer.start();
	}

	protected void eraseSquare( Quadratino q ){
		
		if( q.getContainedBeing().isDead() && q.getContainedBeing() instanceof Zombi) zombieRimasti--; 
		if(zombieRimasti<=0 && !perso) vinto=true;
		q.makeEmpty();
		
	}
	
	
	protected boolean areLegalCoordinates(int x, int y){
		
		return y<ROWS && y>=0 && x<COLS && x>=0;
	}
	
	private void updatePlayerData(Giocatore g){
		
		//TODO cambiare il livello, mettere piante disponibili in più se bisogna..
		//Metodo vuoto per questa implementazione con un solo livello.

	}

	@Override
	public void actionPerformed(ActionEvent arg0) {
		// TODO Auto-generated method stub
		Vector<BufferedImage> immagini = new Vector<>(COLS*ROWS);

		/*
		 * Per ogni partita:
		 * All'inizio:
		 * Metto gli zombi all'inizio se devo
		 * Aspetto un tick
		 * Per ogni turno successivo:
		 * Metto gli zombi se ce ne sono
		 * Accolgo le richieste degli esseri se ce ne sono
		 * Aggiorno la GUI
		 * Aspetto un tick
		 * 
		 * Intanto:
		 * accolgo le richieste della GUI
		 */
		
		
	//	int time_since_start=0;
		
		
		if( !vinto && !perso ){

			int start_turn_time = (int) System.currentTimeMillis();
			boolean zombieNonAggiunto;
			immagini = new Vector<>();
			for(int y=0;y<ROWS;y++)
				for(int x=0;x<COLS;x++){
					zolle[y][x].getContainedBeing().faiRobe(Utility.TICK, this, new Posizione2D(x,y) );
				}
					
			
			do{ //metti altri zombie se è il momento
			
				if( !livello.zombie.isEmpty() && livello.zombie.get(0).tempoInMs<= time_since_start) {
					
					try {
						@SuppressWarnings("unchecked")
						Class<? extends Zombi> nuovoZombie = (Class<? extends Zombi>) Class.forName("esseri."+livello.zombie.get(0).nomeZombie);
						zolle[livello.zombie.get(0).laneId-1][COLS-1].setBeing( (Zombi) nuovoZombie.newInstance() );

					} catch (Exception e) {
						e.printStackTrace();
					} 
					livello.zombie.removeElementAt(0);
					zombieNonAggiunto=false;
				}
				
				else 
					zombieNonAggiunto=true;
			
			}while(!zombieNonAggiunto);
			
			
			
			esaudisciRichieste();
			//Aggiorno la GUI
			int i =0;
			for(int y=0;y<ROWS;y++)
				for(int x=0;x<COLS;x++){
					immagini.add(i, zolle[y][x].getContainedBeing().getImg() );	
				    i++;
				}
			this.controlledPanel.updatePiante(immagini, this.soli);
			
			int end_turn_time = (int) System.currentTimeMillis();
			int turn_time = end_turn_time - start_turn_time; 
			
			if(Utility.TICK-turn_time>0){ //se non sono in ritardo
			 //mi fermo per un tick, se non c'ho messo niente a eseguire. altrimenti mi fermo un po' di meno
				//TODO impalla la GUI
			   Utility.Delay( Utility.TICK.longValue()-turn_time);
				
			    
			}else ; //Siamo in ritardo, passiamo oltre
			
			time_since_start+=Utility.TICK;//C'abbiamo messo un tick, idealmente. Facciamo finta di niente nel remoto caso contrario mi sembra il miglior modo di garantire il buon gameplay
		}
		else{
		timer.setRepeats(false);
		timer.stop();
		updatePlayerData(g);
		vinto = !perso; //Questo protegge il codice nel caso particolare in cui L'ULTIMO ZOMBIE arriva in fondo a tosaerba già mangiato, quindi il programma segna sia che si è vinto che si è perso. Il codice è protetto anche in altri modi.
		this.master.notifyMaster(this.panelID, vinto );
		
		}
	}
	
}
