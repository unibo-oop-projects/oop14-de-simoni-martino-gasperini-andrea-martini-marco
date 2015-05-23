package controller;

import gui.MyFrame;

import javax.swing.JPanel;

/**
 * 
 * @author Martino De Simoni
 *
 * Classe astratta che raccoglie a fattor comune alcune proprietà fondamentali dei PanelController. 
 * Si noti che ogni PanelController è sempre slave di un master dei PanelController, che controlla un frame.
 *
 * Ogni PanelController segue la filosofia dell'1 a 1: un controller per ogni pannello e viceversa.
 *
 * @param <X>
 */

public abstract class PanelController<X extends JPanel> implements ISlaveController {
	/**
	 * Filosofia dell'1 a 1: un controller per ogni pannello e viceversa.
	 * 
	 */
    protected X controlledPanel;
	protected MasterPanelController master;
	protected MyFrame frame;
	
	public JPanel getControlledPanel(){
		return controlledPanel;
	}
	
	
	
}
