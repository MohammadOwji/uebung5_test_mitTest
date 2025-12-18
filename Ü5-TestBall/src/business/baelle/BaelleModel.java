package business.baelle;

import java.io.*;
import java.util.Vector;

import business.SportartikelListe;
import ownUtil.Observable;
import ownUtil.Observer;

public class BaelleModel implements Observable {
 	
	private Vector<Observer> observers = new Vector<Observer>();
	
	private static BaelleModel baellemodel;
 		
//	private Ball[] baelle = new Ball[100];
//	private int anzahlBaelle;
	private SportartikelListe<Ball> baelle = new SportartikelListe<Ball>();
	
	
	private BaelleModel() {
	 		
	 	}
 	
	public static BaelleModel getInstance() {
 		if (baellemodel == null) {
 			baellemodel = new BaelleModel();
 		}
 		return baellemodel;
 	}
	
	public SportartikelListe<Ball> getBaelle() {
		return baelle;
	}

	public Ball gibBall(String einkaufsdatum) {
		Ball ball = null;
		int i = 0;
		while (ball == null && i < this.baelle.getAnzahlSportartikel()) {
			if(Integer.parseInt(einkaufsdatum) == this.baelle.getSportartikel(i).getEinkaufsdatum()){
				ball = this.baelle.getSportartikel(i);
			}
			i++;
		}
		return ball;
	}

	// Die Fabrik-Methode wurde zum Lesen aus der CsvDatei nicht angewendet
	public void leseBaelleAusDatei()
	    throws Exception{
	    BufferedReader ein = new BufferedReader(new FileReader("Baelle.csv"));
	    int anzahlBaelle = Integer.parseInt(ein.readLine());
	    String[] zeile;
	   	this.baelle.removeAllSportartikel();
	   	
	   	for(int i = 0; i < anzahlBaelle ; i++) {
	   		zeile = ein.readLine().split(";");
	   		this.baelle.addSportartikel(
	   				new Ball(
	   						Integer.parseInt(zeile[0]), 
	   						zeile[1],
	   						zeile[2],
	   						zeile[3],
	   						zeile[4], 
	   						Double.parseDouble(zeile[5]))
	   				);
	   	}
	    ein.close();
	    notifyObservers();
 	}

	@Override
	public void addObserver(Observer obs) {
		this.observers.addElement(obs);
	}

	@Override
	public void removeObserver(Observer obs) {
		this.observers.removeElement(obs);
	}

	@Override
	public void notifyObservers() {
		for (int k = 0 ; k < observers.size() ; k++) {
			observers.elementAt(k).update();
		}
	}

}