package esseri;

/**
 * 
 * @author Martino De Simoni
 *
 * Azione di attacco comunicata dagli enti al controller.
 *
 */

public class Attacco extends Azione {
	
	NomiEsseri chiAttaccare; //Piante? Zombie? Pallini? Uso le enum perchè sono più facili da usare. 
	Posizione2D distanzaDaAttaccante;
	
	double danno; 
	
}
