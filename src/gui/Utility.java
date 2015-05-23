package gui;

import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

import javax.imageio.ImageIO;

/*
 * I campi sono inizializzati in italiano. Sarebbe bello un metodo che, presa in input una lingua, li inizializzasse in tale lingua.
 * 
 */

/**
 * 
 * @author Martino De Simoni
 *	
 *	La seguente è una classettona di costanti public final static e di metodi static vari che possono essere usate, anche solo
 *  idealmente, in DUE O PIU' classi.
 *  
 *  La classe è ottima per il debug, la stesura del codice e per la traduzione da lingua a lingua.
 *  
 *  L'utilizzo di questa classe espone il programma a due problemi:
 *  
 *  - A tempo di run, un oggetto A potrebbe utilizzare un oggetto X qui definito, e B dovrebbe utilizzare lo stesso oggetto di A, 
 *  cambiando oggetto in uso al variare dell'oggetto di A, mentre invece utilizza lo stesso oggetto della classe utility.
 *  Nel caso A e B non cambino oggetto, il programmatore che mantiene il codice, dovendo cambiare solo quello di A o solo di B,
 *  dovrà fare attenzione.
 *  
 *  - Durante il mantenimento, nel caso in cui la stessa immagine abbia due funzioni diverso ( per esempio, usare il logo anche 
 *    come sfondo), utilizzando la stessa etichetta "logo", nel momento in cui si vorrà cambiare lo sfondo, si cambierà anche il 
 *    logo. Un po' come associare il contatore di un ciclo e quello dei thread utilizzati allo stesso int. Le variabili sono
 *    definite per semantica e non per valore.
 *
 *	In un ambiente di buona programmazione mi sento di raccomandare questa classe.
 *
 * */

public final class Utility {
	
	private Utility(){};
	
	private static final String cartellaImmagini = System.getProperty("user.dir")+File.separatorChar+"img"+File.separatorChar; //infallibile

	public static final boolean FULLSCREEN = false;
	public static final int razioWhenNotFullScreen = 2;
	
	public static final BufferedImage logo = initImg("logo.jpg");
	public static final BufferedImage sfondo = initImg("ultima_cena.jpg"); 
	public static final BufferedImage sfondoInCaricamento = initImg("loading.jpg"); 
	//Stringhe per i bottoni
	public static final String addUser = "Nuovo";
	public static final String removeUser = "Rimuovi";
	public static final String selectUser = "Seleziona";

	public final static String close= "Chiudi";
	public final static String cancel= "Annulla";
	public static final String exit = "Esci";
	public static final String saveAndExit = "Salva ed esci";
	
	public static final String playCampaign = "Campagna";
	public static final String options = "Opzioni";
	public static final String backToUserChoice = "Torna alla scelta utente";
	//Stringhe per il resto della gui
	public final static String title = "Piante contro Zombie";
	public final static String addUserQuestion = "Inserisci il nome del nuovo utente";
	public final static String messageForExit= "Sicuro di voler uscire (i dati non salvati andranno persi) ?";
	public final static String userAlreadyExistError= "Errore: nome utente già selezionato";
	
	
	
private static BufferedImage initImg(String fileName){
	
	BufferedImage img = null;
	try{
		img = ImageIO.read(Files.newInputStream(Paths.get(cartellaImmagini + fileName)));
	} catch(IOException e){
		System.out.println(e);
	}
	
	return img;
	}

}