package esseri;

public class ZombiPorta extends Zombi {

	
	private double lifeOggetto = 40.0;
	
	public ZombiPorta(Posizione2D posizione) {
		super(posizione);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void prendiDanno(int danno) {
		// TODO Auto-generated method stub
		
		while(this.lifeOggetto !=0){
			
			this.lifeOggetto -= danno;
		}
			
		super.prendiDanno(danno);
	}
	
	public double getLifeOggetto(){
		
		return this.lifeOggetto;
	}

	@Override
	public void azione() {
		// TODO Auto-generated method stub
		
	}
	
}
