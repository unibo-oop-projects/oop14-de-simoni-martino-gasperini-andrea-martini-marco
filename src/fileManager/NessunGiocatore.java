package fileManager;

/**
 * 
 * @author Martino De Simoni
 *
 * Validissima alternativa che ha risparmiato nullPointException fastidiose fin dalle prime fasi di debug. Da passare di default 
 * al posto di null nelle variabili non final.
 *
 */

public class NessunGiocatore extends Giocatore {

	public final static Giocatore nessunGiocatore = new NessunGiocatore(); //pattern Singleton

	
	private NessunGiocatore(){
			
			super("NessunGiocatore");
		
		}
	
}



