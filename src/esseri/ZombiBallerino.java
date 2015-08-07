package esseri;

import javax.swing.JPanel;

import controller.InsertionPanelController;

/*
 * Lo zombi ballerino viene evocato in gruppi di 4 quando entra in gioco disco zombi
 * ed è solo un po piu veloce di uno zombi normale.
 * 
 */




public class ZombiBallerino extends Zombi {

	
	

	public ZombiBallerino(final Posizione2D posizione,final InsertionPanelController<Azione,? extends JPanel> controller) {
	
		super(posizione,controller,"zombi_ballerino.jpg");
		super.tempo_richiesto = 1500;
	
	}

	public void faiRobe(int tempo_trascorso,InsertionPanelController<Azione, ? extends JPanel> controller){
		
		if(this.canAct(tempo_trascorso)){
		
        Attacco azioneDaImmettere = new Attacco( TipoEssere.PIANTA, new Posizione2D(-1,0),this.danno);
		
		azioneDaImmettere.inCasoDiFallimento = new Movimento( new Posizione2D(-2,0), this );
		
		this.controller.insert(azioneDaImmettere);
		
		}
	}
	
}

