package esseri;
/**
 * 
 * @author Martino De Simoni
 *	
 *	La seguente è una classettona di costanti public static e di metodi static vari.
 *
 *  A mio avviso, è meglio mettere qui le costanti relative alle piante e agli zombie, più altre entità che potrebbero in seguito essere aggiunte, piuttosto che nelle relative astratte, per semplicità di programmazione e per avere un confronto rapido sui cambiamenti in corso. Inoltre, le prestazioni sono le medesime.
 *
 *
 */
public class Utility {
	
	
	public final static int TRENTOTTO = 38; //usare con cura.
	
	//Zombie
	
	
	public final static double ZOMBIE_VITA_BASSA=10D;
	public final static double ZOMBIE_VITA_MEDIA=20D;
	public final static double ZOMBIE_VITA_ALTA=30D;
	
	public final static double ZOMBIE_DANNO_BASSO=1D;
	public final static double ZOMBIE_DANNO_MEDIO=2D;
	public final static double ZOMBIE_DANNO_ALTA=3D;
	
	
	//Piante
	
	
	public final static double PIANTA_VITA_BASSA=10D;
	public final static double PIANTA_VITA_MEDIA=20D;
	public final static double PIANTA_VITA_ALTA=30D;
	
	public final static double PIANTA_DANNO_BASSO=1D;
	public final static double PIANTA_DANNO_MEDIO=2D;
	public final static double PIANTA_DANNO_ALTO=3D;
}
