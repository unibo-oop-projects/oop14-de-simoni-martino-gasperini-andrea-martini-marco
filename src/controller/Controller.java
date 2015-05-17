package controller;

import java.util.HashSet;


public class Controller {

	
	public static void main(String[] args) {

		UserDataManager f = new UserDataManager(Utility.fileDatiUtenti);
		Giocatore Martino = new Giocatore("Martino");
		Giocatore Marco = new Giocatore("Marco");
		
		
		Martino.livello="31";
		HashSet<String> p= new HashSet<>();
		p.add("Pisello"); p.add("Girasole");
		Martino.pianteSbloccate=p;
		Martino.soldi=3950;
		Martino.pianteSbloccate.add("Chebishev");
		
		Marco.livello="41";
		Marco.pianteSbloccate.add("Girasole");
		Marco.pianteSbloccate.add("Cammello");
		Marco.soldi=4950;
		
		f.scriviDatiGiocatore(Marco);
		f.scriviDatiGiocatore(Martino);
		f.cancellaDatiGiocatore(Martino.nome);

		f.scriviDatiGiocatore(Marco);
		f.scriviDatiGiocatore(Martino);
		f.cancellaDatiGiocatore(Martino.nome);
	
		f.scriviDatiGiocatore(Marco);
		f.scriviDatiGiocatore(Martino);
		f.cancellaDatiGiocatore(Martino.nome);
	
		f.scriviDatiGiocatore(Marco);
		f.scriviDatiGiocatore(Martino);
		f.cancellaDatiGiocatore(Martino.nome);
	
		
		HashSet<Giocatore> g = f.leggiDatiGiocatori();
		
		for (Giocatore g1:g) System.out.println(g1.toString());
		
	
		
	}

}
