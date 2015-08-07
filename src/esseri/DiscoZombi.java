package esseri;

import javax.swing.JPanel;

import esseri.ZombiBallerino;
import controller.InsertionPanelController;

/*Lo zombi disco ha la peculiarita che quando viene evocato crea 4 zombiBallerini nel campo. 
 * 
 * 
 */

public class DiscoZombi extends Zombi {

	
	int tempo_in_ms=0;
	
	
	public DiscoZombi(Posizione2D posizione, final InsertionPanelController<Azione,? extends JPanel> controller) {
		super(posizione,controller,"disco_zombi");
		super.tempo_richiesto = 1500;
		// TODO Auto-generated constructor stub
	}


	public void faiRobe(int tempo_trascorso,InsertionPanelController<Azione, ? extends JPanel> controller) {
		
	
			controller.insert(new Creazione( new ZombiBallerino( this.posizione.sumPositions( new Posizione2D(0,1) ) ,this.controller)));
			controller.insert(new Creazione( new ZombiBallerino( this.posizione.sumPositions( new Posizione2D(0,-1) ) ,this.controller)));
			controller.insert(new Creazione( new ZombiBallerino( this.posizione.sumPositions( new Posizione2D(1,0) ) ,this.controller)));
			controller.insert(new Creazione( new ZombiBallerino( this.posizione.sumPositions( new Posizione2D(-1,0) ) ,this.controller)));
		
			
			if(this.canAct(tempo_trascorso)){
				
				Attacco azioneDaImmettere = new Attacco( TipoEssere.PIANTA, new Posizione2D(-1,0),this.danno);
				
				azioneDaImmettere.inCasoDiFallimento = new Movimento( new Posizione2D(-1,0), this );
				
				this.controller.insert(azioneDaImmettere);
				
			}
		
		
		
	}


	
	
}
