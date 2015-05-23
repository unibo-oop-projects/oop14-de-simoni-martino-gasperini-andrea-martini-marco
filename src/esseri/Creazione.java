package esseri;

/**
 * 
 * @author Martino De Simoni
 *
 * Comunica la creazione di un pallino, di un altro zombie..
 *
 */

/*
 * Non ci sono meccanismi di sicurezza per impedire al programmatore di far creare a una pianta uno zombie. Comunque il meccanismo
 * è così facile che bisogna proprio programmare ubriachi per sbagliare del tutto.
 */

public class Creazione extends Azione {

	Essere cosaCreare;	
	Posizione2D distanzaDalCreatore;
}
