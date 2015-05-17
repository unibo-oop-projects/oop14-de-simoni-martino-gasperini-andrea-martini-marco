package controller;

import java.util.HashSet;

public class Giocatore {
	
	String nome;
	int soldi=0;
	String livello="1";
	HashSet<String> pianteSbloccate = new HashSet<>();
	
	public Giocatore(String Nome){
		
		this.nome=Nome;
		
		}
	
	public String toString(){
		
		return "Nome:\t"+ this.nome+"\tLivello:\t"+this.livello+"\tSoldi:\t"+this.soldi+"\tPiante:\t"+ Utility.stringArrayToString(pianteSbloccate.toArray(new String[0]));
		
	}
	
}
