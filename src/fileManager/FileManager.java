package fileManager;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;


/**
 * 
 * @author Martino De Simoni
 * 
 * La filosofia di questa classe è "un fileManager, un file"
 *
 */

public abstract class FileManager {

	final protected File file;
	
	
	public FileManager(String fileName){
			
			this.file = new File (fileName);
		
		}
	
	/**
	 * Trasforma un file di testo in array di stringhe.
	 * 
	 * @return
	 */
	protected String[] fileToStringArray(){
		
		FileReader fr= null;
		
		try {
		    
		      fr = new FileReader(file);
		      char[] in = new char[ (int) file.length() ];
		      fr.read(in);
		     
		      String s = new String(in);
		      
		      String z=s.replace("\n", " "); 
		     
		      String[] dati = z.split(" ");
		      return dati;
		    }
		    catch(IOException e) { 
		      e.printStackTrace();
		      return null;
		    } finally { try {
				fr.close();
			} catch (IOException e) {
				e.printStackTrace();
			} }
		
			
	}
	
}

