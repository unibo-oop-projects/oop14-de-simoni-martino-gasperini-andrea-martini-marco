package esseri;

import javax.swing.JPanel;

import controller.InsertionPanelController;


/*
 * Zombi sommozzatore puo stare solo in un terreno in cui ce l'acqua ed è piu forte di uno zombi normale
 * 
 */

public class ZombiSommozzatore extends Zombi {

	private TipoTerreno tipoTerreno = TipoTerreno.ACQUA ;
	int tempo_in_ms=0;
		
	public ZombiSommozzatore(Posizione2D posizione,final InsertionPanelController<Azione,? extends JPanel> controller){
		
		super(posizione,controller,"zombiInformato.jpg");
		super.tipoTerreno = tipoTerreno;
		super.tempo_richiesto = 1400;
	}

	
	public void faiRobe(int tempo_trascorso,InsertionPanelController<Azione, ? extends JPanel> controller) {
		
		
		if(this.canAct(tempo_trascorso)){
					
        Attacco azioneDaImmettere = new Attacco( TipoEssere.PIANTA, new Posizione2D(-1,0),this.danno);
		
		azioneDaImmettere.inCasoDiFallimento = new Movimento( new Posizione2D(-4,0), this );
		
		this.controller.insert(azioneDaImmettere);
		
		 }
	 
  }
		
}

