package gui;


import java.awt.image.BufferedImage;


/**
 *  @author Martino De Simoni
 */
public class NessunImmagine extends BufferedImage {

	private static final NessunImmagine nessunImmagine = new NessunImmagine(); //pattern Singleton
	
	public static NessunImmagine getInstance(){
		return nessunImmagine;
		
	}
	
	 private NessunImmagine(){
		 super(1, 1, 2);
	 }

	public String toString(){
		
		return "no image to display"; //solo per debug => solo in inglese
		
	}
	
	
}
