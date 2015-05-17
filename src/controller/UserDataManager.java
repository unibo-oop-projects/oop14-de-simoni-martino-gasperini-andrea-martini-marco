package controller;


import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;

/**
 * 
 * @author Martino De Simoni
 * 
 * La filosofia di questa classe è "un fileManager, un file"
 *
 */

public class UserDataManager extends FileManager{
	
	private final String inizioUtente = "Inizio_dati_utente"; //inizioUtente e fineUtente sono buoni per passare da un utente all'altro, in caso nel futuro ci sia bisogno
	private final String fineUtente = "Fine_dati_utente";     
	private final String nomeUtente = "Nome:"; 
	private final String livelloUtente = "Livello:"; 
	private final String pianteUtente = "Piante_sbloccate:"; 
	private final String finePiante = "fine_piante";
	private final String soldiUtente = "Soldi:"; 
	
	
	public UserDataManager(String fileName){
			
			super(fileName);
		
		}
	
	public void scriviDatiGiocatore (Giocatore g){
		
		FileWriter fw = null;
		try {
			fw = new FileWriter(file, true);
			fw.append(inizioUtente);
			fw.append("\n");
			fw.append(nomeUtente+" "+g.nome);
			fw.append("\n");
			fw.append(livelloUtente+" "+g.livello);
			fw.append("\n");
			fw.append(pianteUtente+" ");
			
			String[] daScrivere = g.pianteSbloccate.toArray(new String[0]);
			for(String s: daScrivere) { fw.append(s); fw.append(" ");}
	
			fw.append(finePiante);
			fw.append("\n");
			fw.append(soldiUtente+" "+g.soldi);
			fw.append("\n");
			fw.append(fineUtente);
			fw.append("\n");
			
		} catch (IOException e) {
			e.printStackTrace();
		} finally { try {
			fw.close();
		} catch (IOException e) {
			e.printStackTrace();
		} }
		
		
		
		}
	
	public HashSet<Giocatore> leggiDatiGiocatori (){

		String[] dati = fileToStringArray();

	      int contatore=0;
	      HashSet<Giocatore> giocatori = new HashSet<Giocatore>();
	      
	      while(contatore<dati.length-1){ //Lettura di tutti i giocatori
	    	  
	    	  Giocatore g = new Giocatore("");

	    	  while(!dati[contatore].matches(fineUtente)){ //Lettura di un singolo utente
	    		  
	    		 // if(dati[contatore]==nomeUtente) { g.nome=dati[contatore+1]; System.out.println(dati[contatore+1]);contatore++; break; }
	    		  switch(dati[contatore]){
	    		  	case nomeUtente:
	    		  		g.nome=dati[contatore+1]; contatore++;  break;
	    		  	
	    		  	case livelloUtente: 
	    		  		g.livello=dati[contatore+1]; contatore++; break;
	    		  	
	    		  	case pianteUtente: 
	    		  		contatore++; //cominciano le piante
	    		  		while(!dati[contatore].matches(finePiante) ) { 
	    		  			g.pianteSbloccate.add(dati[contatore]);
	    		  			contatore++;
	    		  		} 
	    		  		contatore++; //il while finisce quando dati[contatore]==finePiante, si passa alla prossima parola
	    		  		break;
	    		  	
	    		  	case soldiUtente:
	    		  		g.soldi=Integer.parseInt(dati[contatore+1]); contatore++; break;
	    		  		 
	    		  		
	    		  	case inizioUtente:
	    		  		contatore++;break; //Non mi viene in mente nessun utilizzo, fineUtente basta e avanza, addirittura si potrebbe lasciare semplicemente il nome come parola di blank fra un utente e l'altro
	    		  
	    		  	default: {  contatore++; break;}
	    		  }
	    		
	    	  }
	    	  contatore++; // sono su fineUtente, passo avanti
	    	  
	    	  
	    	  giocatori.add(g);
	      }
	     
	      return giocatori;
	    
		}

	/**
	 * 
	 *@author Martino 
	 * 
	 * La complessità del seguente metodo cresce all'aumentare degli utenti e della conseguente lunghezza del file associato. Gli utenti sono, secondo una mia personale esperienza, mai maggiori di 10 su pc personale.
	 * 
	 * 
	 */
	
		public boolean cancellaDatiGiocatore(String cancellando){
		
			FileWriter fw = null;
			try {
				
				HashSet<Giocatore> giocatori = leggiDatiGiocatori();
				
				
				fw = new FileWriter(file, false); //sovrascrive->cancella e scrive
				
				
				for (Giocatore g: giocatori){
					
					if(!g.nome.equals(cancellando) ) scriviDatiGiocatore(g);
					
					}
			
				return true;
		
			} catch (IOException e) {
				e.printStackTrace();
				return false;
			} finally { try {
				fw.close();
			} catch (IOException e) {
				e.printStackTrace();
			} }
			
			
		}
		
	
}

