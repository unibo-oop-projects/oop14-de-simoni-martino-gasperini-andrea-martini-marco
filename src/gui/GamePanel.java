package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Vector;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import controller.InsertionPanelController;
import controller.PanelController;
import esseri.Azione;
import esseri.NessunEssere;
import esseri.Posizione2D;

/**
 * 
 * Da questo pannello si gioca alla partita della campagna.
 *
 * @author Martino De Simoni 
 */
/*
 * La classe implementa il pattern mvc e compone la view.
 * La presente è una classe totalmente "stupida", che definisce la sola grafica relegando al controller quasi qualsiasi azione 
 * di logica.
 *
 * 
 * 
 */

@SuppressWarnings("unused")
public class GamePanel extends JPanel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final PlantButton[] plantButtons;
	private int suns = 0;
	private final Integer COLS;
	private final Integer ROWS;
	private final JPanel griglia;
	private final String shovelMessage;
	private final InsertionPanelController<Azione, ? extends GamePanel> controller;
	//private final Vector<BufferedImage> immaginiDelTerreno; //TODO
	private final Vector<JLabel> immaginiInGriglia; 
	
	
	  
	private void removeImagesFromGrid(){
	
		for(JLabel l : immaginiInGriglia) {
			griglia.remove(l);
		}

		immaginiInGriglia.removeAllElements();
	}
	
	//TODO in questa versione primitiva, c'è solo erba e l'erba è tutta di un colore. In una versione migliore, le immagini dei terreni viene passata in un vector al costruttore del pannello 
	private void colorGrid( final Vector<BufferedImage> nuoveImmagini, final Integer rows, final Integer cols ){
		
	    removeImagesFromGrid();
	    		
	    for (int i=0;i<nuoveImmagini.size();i++){
		
				final BufferedImage immagineDaInserire = nuoveImmagini.get( i );
				final JLabel immagineConSfondo;

				if( Utility.isAValidImage( immagineDaInserire ) ){ 
					immagineConSfondo=new JLabel( new ImageIcon( Utility.erba) ); 
				}else{
					immagineConSfondo=new JLabel( new ImageIcon ( Utility.mergeImage( Utility.erba,immagineDaInserire ) ) ) ;
				}

				griglia.add(immagineConSfondo);
				immaginiInGriglia.add(immagineConSfondo );
			
			}

	    griglia.revalidate();
	    griglia.repaint();
	    
		
	}
	
	/**
	 * Update del pannello di gioco.
	 * @param nuoveImmagini Nuove immagini degli esseri da visualizzare
	 * @param soli Soli spendibili da visualizzare
	 */
	public void updatePiante (final Vector<BufferedImage> nuoveImmagini,final Integer soli){
	//TODO la variabile soli non viene utilizzata ancora
		super.update(this.getGraphics());
		this.setSize(getPreferredSize());

		colorGrid(nuoveImmagini, ROWS,COLS);

		this.revalidate();
		this.repaint();
		
	}
	
	
	public GamePanel ( final PlantButton[] _plantButtons, int _cols, int _rows,
			final InsertionPanelController<Azione, ? extends GamePanel> _controller, final String _shovelMessage, int soliIniziali) {
		
		shovelMessage = _shovelMessage;
		controller = _controller;
		COLS = _cols;
		ROWS = _rows;
		suns = soliIniziali;
		plantButtons = _plantButtons;
	    immaginiInGriglia = new Vector<>(ROWS*COLS); 

	    this.setLayout(new BorderLayout() );
		//Inizializzo il pannello in alto. Per chiarimenti, guardare una schermata del gioco originale
		JPanel pannelloInAlto = new JPanel( new FlowLayout() ); 
			//Inizializzo il robo dei soli
		JLabel picLabel = new JLabel(Integer.toString(suns), 
				new ImageIcon(Utility.sole),JLabel.HORIZONTAL); //riga presa da http://stackoverflow.com/questions/299495/how-to-add-an-image-to-a-jpanel
		pannelloInAlto.add(picLabel);
		
			//Inizializzo i bottoni delle piante
		int i=1;
		int things=plantButtons.length+1+1; //Nel pannello ci stanno nell'ordine: il sole, i bottoni delle piante, e il bottone della pala 
		for(PlantButton p: plantButtons){
		
			p.addActionListener(
					e-> {
						this.controller.notifyController(p.getID());
					});
			
			p.setBounds(i*pannelloInAlto.getWidth()/things, 0, 
				pannelloInAlto.getWidth()/things, pannelloInAlto.getHeight());
			pannelloInAlto.add(p);
			i++;
		}
			//Inizializzo il bottone della pala
		JButton pala = new JButton();
		pala.setIcon( new ImageIcon( Utility.pala) );
		pala.setVerticalAlignment(SwingConstants.BOTTOM);
		pala.setBackground(Color.orange);
		
		pala.addActionListener(
				e-> {
					
					this.controller.notifyController( shovelMessage);
				});
		
		pannelloInAlto.add(pala);
			//Add del pannello
		this.add(pannelloInAlto,BorderLayout.NORTH);		
		
		//Griglia di sotto da aggiungere a BorderLayout.CENTER. Poi basta, si va avanti cogli actionListener
		griglia = new JPanel( new GridLayout(ROWS,COLS) );
	//	colorGrid(ROWS,COLS);
		
		this.add(griglia, BorderLayout.CENTER);

		/*
		 * Ora sembrerà che stia violentando il pattern mvc mettendo un pizzico di logica nella view, ma non è così:
		 * 
         *  se viene cliccato un bottone, notifica il controller (già implementato)
		 * 	se viene cliccata la griglia, notifica il controller
		 *  non fare nulla altrimenti.
		 *  
		 *  Per capire che è stata la griglia ad essere cliccata, devo mettere dei controlli. Questo non danneggia per davvero
		 *  il pattern mvc, si rende solo la griglia un sistema di input più intelligente come lo sono i bottoni.
		 * 
		 */
		
		//Notifica il controller se viene cliccata la griglia
		 this.addMouseListener(new MouseAdapter() {
		     @Override
		     public void mouseClicked(MouseEvent e) {
		    	 
		    	 
		        Point mouse = getMousePosition();
		       
		        //Se si è fuori dai limiti, non fare niente.
		        if(mouse!= null && (mouse.x<griglia.getX() || mouse.y<griglia.getY() || mouse.x>griglia.getX()+griglia.getWidth()
		        		|| mouse.y>griglia.getY()+griglia.getHeight() ) )
		        	return; 
		        else {
		        	
		        	//Il codice che segue sembra complicato, ma un disegno può aiutare molto.
		        	controller.notifyController( new String
		        			( Integer.toString( ( mouse.x-griglia.getX() ) / (griglia.getWidth()/COLS) ).concat(" "
		        			+ Integer.toString( ( mouse.y-griglia.getY() ) / (griglia.getHeight()/ROWS) )
		        					) ) );
		        }
		     }
		  });
		 
		 griglia.setOpaque(false);
		 griglia.setVisible(true);
		 pannelloInAlto.setOpaque(false);
		 pannelloInAlto.setVisible(true);
		 
		 this.setVisible(true);
		 super.update(this.getGraphics());
		
	}
	
	
	
}
