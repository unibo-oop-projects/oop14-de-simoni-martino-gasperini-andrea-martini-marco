package esseri;

/**
 * 
 * @author Martino De Simoni
 *
 */

public class Attacco extends Azione {
	
	NomiEsseri chiAttaccare; //Piante? Zombie? Pallini? Uso le enum perchè sono più facili da usare. 
	Posizione2D distanzaDaAttaccante;
	
	double danno; 
	
}
