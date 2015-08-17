/**
 * 
 */
package esseri;

import java.awt.image.BufferedImage;

import javax.swing.JPanel;

import controller.InsertionPanelController;

/**
 * Interfaccia dell'astratta Essere
 * 
 * @author Martino
 * 
 */
public interface IEssere {
	
	//public double getLife();       //sarebbe meglio boolean isDead();  

	public BufferedImage getImg();
	public TipoEssere getTipoEssere();
	public TipoTerreno getTerreno();
	public void prendiDanno(double d);
	public void eseguireAllaMorte(); //principalmente, effettua l'animazione
	public int getTempoRichiesto();
	public int getTempoTrascorso();
	public boolean isDead();
	
	public void faiRobe(int tempo_trascorso,InsertionPanelController<Azione, ? extends JPanel > controller, Posizione2D pos);

}


