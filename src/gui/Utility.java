package gui;

import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

import javax.imageio.ImageIO;

/**
 * 
 * @author Martino De Simoni
 *	
 *	La seguente è una classettona di costanti public final static e di metodi static vari.
 *
 */

public class Utility {
	
	private static final String cartellaImmagini = System.getProperty("user.dir")+File.separatorChar+"img"+File.separatorChar;
	public static boolean FULLSCREEN = false;
	public static BufferedImage logo = initImg("logo.jpg");
	public static BufferedImage ultimaCena = initImg("ultima_cena.jpg"); //Per debug


	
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