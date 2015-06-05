package esseri;

public class ZombiInformato extends Zombi {
	
	public ZombiInformato(Posizione2D posizione) {
		super(posizione);
		// TODO Auto-generated constructor stub
	}

	private double lifeOggetto = 30.0;
	
	
	@Override
	public void prendiDanno(int danno) {
		
		while(this.lifeOggetto !=0){
			
		this.lifeOggetto -= danno;
		
		}
		
		super.prendiDanno(danno);
				
	}


	public double getLifeOggetto(){
		
		return this.lifeOggetto;
	}


	public void azione() {


		while(this.lifeOggetto !=0){
			
			super.movimento();
			
		}
		
		super.zombieGetForward(0);
		
		movimento();
		
	}

	/*
	 * 
	 * Override della funzione movimento della classe principale che mi serve perchè lo zombi 
	 * informato quando perde l'oggetto si ferma per un momento e poi viaggia sparato piu veloce
	 * degli altri zombi
	 * 
	 * 
	 * 
	 * @see esseri.iZombi#azione()
	 */
	@Override
	public void movimento(){
		
	     this.posizione = this.posizione.setX(2);
		
	}
			
}
