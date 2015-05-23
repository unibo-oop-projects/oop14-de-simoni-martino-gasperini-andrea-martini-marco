package controller;


import java.util.HashSet;

import javax.swing.JPanel;

/**
 * 
 * @author Martin
 *
 * Astratta utile per i pannelli che hanno elementi da inserire e/o rimuovere. Utile solo un po'.
 *
 * @param <X>
 * @param <Y>
 */

public abstract class InsertionPanelController <X, Y extends JPanel> extends PanelController<Y>  {
	
	protected HashSet<X> set;
	
	protected void delete(X delendum) {
		
		set.remove(delendum);
	
	}

	protected void insert(X inserendum) {
		
		set.add(inserendum);
		
	}
	
}
