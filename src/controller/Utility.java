package controller;

import java.io.File;

public class Utility {

	
		public final static String fileDatiUtenti = System.getProperty("user.dir")+File.separatorChar+"utenti.txt";
	
		
	/**
	 * 
	 * Un metodo lentissimo da usare con cura.
	 * 
	 * @param s
	 * @return
	 */
		public final static String stringArrayToString(String[] s){
				
				String daRitornare = new String("");
				for(String t: s) { 
					String nuovo = new String(daRitornare.concat(t+" "));
					daRitornare= nuovo;
				}
				
				return daRitornare;
			
			}
}
