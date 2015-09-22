package file_manager;

/**
 * 
 * Validissima alternativa che ha risparmiato nullPointException fastidiose fin dalle prime fasi di debug. Da passare di default 
 * al posto di null nelle variabili non final.
 *
 * @author Martino De Simoni
 */

public final class NessunGiocatore extends Giocatore {

	
	public final static Giocatore NESSUN_GIOCATORE = new NessunGiocatore(); //pattern Singleton

	
	private NessunGiocatore(){
			
			super("NessunGiocatore");
		
		}
	
}



