/**
 * 
 */
package esseri;

import java.awt.image.BufferedImage;

import controller.AbstractInsertionPanelController;

/**
 * @author Andrea
 *
 */
public class NoceGigante extends Noce {
	
	BufferedImage img = initImg();
	
	private TipoTerreno terra=TipoTerreno.CORTILE;
	
	public NoceGigante(){
	}
	
	public void faiRobe(int tempo_trascorso,AbstractInsertionPanelController<Azione> controller){
		
	}

}
