package esseri;

/**
 * 
 * @author Martino De Simoni
 *
 * Le azioni definiscono il modo tramite il quale gli enti del gioco effettivo comunicano con il controller.
 *	
 */


public abstract class Azione {
	
	int animazione; // Metto un int, tanto le animazioni non le sappiamo fare
	
	Azione altraAzione; //Campo per avere una lista di Azioni. Un esempio pratico, in piante contro zombie, è nel caso della pianta che spara due piselli deve creare due palline, il codice sarà del tipo: new Creazione ( altriparametri, new Pisello(), new Creazione(altriparametri, new Pisello()...); Similmente per lo Zombie della disco. Esistono altri modi per scrivere lo stesso codice.
	Azione inCasoDiFallimento; //Se la prima azione fallisce, si esegue questo campo. 
	//Per le dinamiche del gioco, non dovrebbe esserci un richiamo a cascata, quindi di fatto non sarà mai usato come decoratore. Preferisco lasciare quest'evenienza sia per semplicità di programmazione 
	
}
