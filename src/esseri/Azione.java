package esseri;

/**
 * 
 * Le azioni sono lo strumento il modo tramite il quale gli enti del gioco effettivo comunicano con il controller.
 *
 *  @author Martino De Simoni
 */


public abstract class Azione {
	
	int animazione; // Metto un int, tanto le animazioni non le sappiamo fare
	
	public final Azione inCasoDiFallimento; //Se la prima azione fallisce, si esegue questo campo. 
	//Per le dinamiche del gioco, non dovrebbe esserci un richiamo a cascata, quindi di fatto non sarŕ mai usato come decoratore. Preferisco lasciare quest'evenienza sia per semplicitŕ di programmazione 
	
	public Azione(Azione incasodifallimento){
		
		this.inCasoDiFallimento = incasodifallimento;
	}
	
	public Azione(){
		
		this.inCasoDiFallimento = NessunAzione.getInstance();
		
	}
	
}