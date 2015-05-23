package controller;

import gui.MainFrame;

import java.util.HashMap;

/**
 * @author Martino De Simoni
 * 
 * Si intende il Master dei PanelController, che chiaramente gestisce una risorsa di tipo frame.
 * 
 * 
 */


public abstract class MasterPanelController implements IMasterController{

	@SuppressWarnings("rawtypes")
	protected HashMap<String,PanelController> slaves = new HashMap<>();
	protected MainFrame frame;
	
}
