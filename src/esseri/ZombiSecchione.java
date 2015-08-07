package esseri;

import javax.swing.JPanel;

import controller.InsertionPanelController;

/*
 * Lo zombiSecchione ha la peculiarità di essere piu forte di uno zombi normale e piu resistente
 * 
 */

public class ZombiSecchione extends Zombi implements IZombi {

	
	int tempo_in_ms=0;
	private  double life;
	private  double danno;
	
	
	public ZombiSecchione(Posizione2D posizione,final InsertionPanelController<Azione,? extends JPanel> controller){
		
		super(posizione,controller,"zombiInformato.jpg");
		this.danno = Utility.PIANTA_DANNO_ALTO;
		this.life = Utility.PIANTA_VITA_ALTA;
		super.tempo_richiesto = 1300;
	}

	
    public double getlife(){
    	
    	return this.life;
    }
    	
	
    public void faiRobe(int tempo_trascorso,InsertionPanelController<Azione, ? extends JPanel> controller) {
		
    	
    	if(this.canAct(tempo_trascorso)){
    		
    	Attacco azioneDaImmettere = new Attacco( TipoEssere.PIANTA, new Posizione2D(-1,0),this.danno);
		
		azioneDaImmettere.inCasoDiFallimento = new Movimento( new Posizione2D(-1,0), this );
		
		this.controller.insert(azioneDaImmettere);
		
		
    	}
	}

}
