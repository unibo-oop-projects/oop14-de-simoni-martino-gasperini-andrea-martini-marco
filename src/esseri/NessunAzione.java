package esseri;

/**
 * 
 * @author Martino De Simoni
 *
 */

public class NessunAzione extends Azione {
	
	public static NessunAzione nessunAzione = new NessunAzione(); //pattern Singleton
	public static NessunAzione niente = nessunAzione; //alias
	
	private NessunAzione(){
		
		this.animazione= 0; //Qui animazione è ancora un int.
		this.inCasoDiFallimento = nessunAzione;
		this.altraAzione = nessunAzione;
	}
	
}
