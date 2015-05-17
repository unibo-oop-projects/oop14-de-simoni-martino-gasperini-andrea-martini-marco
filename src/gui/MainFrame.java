package gui;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;

import javax.swing.JOptionPane;

public class MainFrame extends MyFrame {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public MainFrame(final String title, BufferedImage icon){
		
		super(title,icon);
		
		/*
		 * Stralcio di codice preso online
		 * 
		 * 
		 */
		
		this.addWindowListener(new WindowAdapter() {
			
			public void windowClosing(WindowEvent we)
			{ 
			 String ObjButtons[] = {"Chiudi","Annulla"};
			 int PromptResult = JOptionPane.showOptionDialog(null,"Sicuro di voler uscire (i dati non salvati andranno persi) ?","Piante contro Zombie",JOptionPane.DEFAULT_OPTION,JOptionPane.WARNING_MESSAGE,null,ObjButtons,ObjButtons[1]);
			  if(PromptResult==JOptionPane.YES_OPTION)
			  {
			    //System.exit(0);
				  dispose();
			  }
			}
			});

	}
	
}
