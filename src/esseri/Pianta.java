package esseri;



import java.io.File;




/**
 * @author Andrea     
 *Pianta è un essere come Pallino e Zombie ,è un'astratta che contiene i metodi utili a tutte le piante del programma.   
 *      
 */                   
public abstract class Pianta extends Essere implements IPianta {

	public double life;
	public int tempo_in_ms;
	public int costo; // costo della piante
	private TipoTerreno terra;
	boolean attaccato=false;
	
	public TipoEssere tipo = TipoEssere.PIANTA;
	
	protected static final String cartellaImmagini = System.getProperty("user.dir")+File.separatorChar+"img"+File.separatorChar
			+"Piante"+File.separatorChar; //infallibile
	
	public Pianta(final String path, final Double _life, final Double _danno, 
			final Integer _tempo_richiesto, final TipoTerreno _terreno){
		
		super( cartellaImmagini+path,TipoEssere.PIANTA,  _life, _danno,
				 _tempo_richiesto,   _terreno);
	
	}

	public double getLife(){
		return this.life;		
	}
	
	public TipoTerreno getTerrenoAccettabile(){		
		return this.terra;			
	}
	
	public void cambia_immagine(){	
	}
	
	 public void muore(){
	}
	
	public int getCosto() {
		return costo;
	}
	
	public void prendiDanno(double d){
		
		 attaccato=true;
		 
		 super.life -= danno;
		
	}

}