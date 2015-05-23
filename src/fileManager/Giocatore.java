package fileManager;

import java.util.HashSet;

import controller.Utility;

/**
 * 
 * 
 * @author Martino De Simoni
 *
 * Classe per i dati di ogni utente.
 *
 */

public class Giocatore {
	
	public String nome;
	public int soldi=0;
	public String livello="1";
	public HashSet<String> pianteSbloccate = new HashSet<>();
	
	public Giocatore(String Nome){
		
		this.nome=Nome;
		
		}
	
	public String toString(){
		
		return "Nome:\t"+ this.nome+"\tLivello:\t"+this.livello+"\tSoldi:\t"+this.soldi+"\tPiante:\t"+ Utility.stringArrayToString(pianteSbloccate.toArray(new String[0]));
		
	}
	
}
