package controller;

/**
 * 
 * @author Martino De Simoni
 * 
 * Astratta degli slaveController. Ogni slave deve tenere traccia del suo master per comunicare con lui.
 * 
 */

public abstract class SlaveController implements ISlaveController{

	protected MasterPanelController master;
	
}
