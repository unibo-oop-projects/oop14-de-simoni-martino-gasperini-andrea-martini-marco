package gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

/**
 * 
 * @author Martino De Simoni 
 *
 * Da questo pannello si decide una stringa fra una lista di stringhe.
 *
 */

public class MultipleChoicePanel extends JPanel implements IPanel{

	private String[] choices;
	private BufferedImage background;
	
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 * Metodo preso da http://www.simplesoft.it/background_image_per_componenti_java_swing.html
	 * 
	 */
	
	
	 protected void paintComponent(Graphics g) {

		    super.paintComponent(g);
		    
		    setOpaque(true);
		    g.drawImage(background, 0, 0, null);
		    g.setColor(Color.black);
		  }
	
	public MultipleChoicePanel (String[] choices, BufferedImage background){
        setPreferredSize(new Dimension(300, 300));

		this.choices=choices;
		this.update();
		this.background = background;
		
		setOpaque(true);
	}
	
	public Object update() {
		/*Far scegliere una stringa da box*/
		return null;
	} 

}
