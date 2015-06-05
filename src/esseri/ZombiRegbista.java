package esseri;



public class ZombiRegbista extends Zombi {

	
	private int tempo_richiesto;
	private double life;
	
	
	public ZombiRegbista(Posizione2D posizione){
		
		super(posizione);
		this.life = Utility.PIANTA_DANNO_ALTO;
		
	}
		
	@Override
    public void faiRobe(int tempo_trascorso, InsertionPanelController<Azione> controller) {
		// TODO 
		
		if(this.canAct(tempo_trascorso)){
			
			Azione miaAzione = new Attacco(this.danno,Pianta);
			miaAzione.setAltraAzione(new Posizione2D());
			
			//controller.insert(new Attacco(this.danno,Pianta,new Movimento(this.posizione,new Posizione2D(1,0))));
			
			
			
			//controller.inser(new Movimento(this.posizione,new Posizione2D(1,0)));
		}
				
	}
	
}
