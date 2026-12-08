package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import factory.Creator;
import factory.GesamtCreator;
import factory.Product;
import ownUtil.ObservableErmis;
import ownUtil.ObserverErmis;

public class BahnhofModel implements ObservableErmis {
	private Set<ObserverErmis> observers; 
	private static BahnhofModel theInstance;
	
	
	private BahnhofModel() {
		observers =new HashSet<>();
	}
	
	public static BahnhofModel getInstance() {
		if(theInstance== null) {
			theInstance = new BahnhofModel(); 
		}
		return theInstance;
		
		
		
	}
	
	

	private Bahnhof bahnhof;
	
	
	public Bahnhof getBahnhof() {
		return bahnhof;
	}

	public void setBahnhof(Bahnhof bahnhof) {
		this.bahnhof = bahnhof;
		
		notifyObservers(); // einsetzten
	}

	
	public void leseAusDatei(String typ) throws Exception{
		
    	Creator creator= new GesamtCreator();
    	Product reader = creator.factoryMethode(typ);
      		
      			//BufferedReader ein = new BufferedReader(new FileReader("Bahnhof.csv"));
      			String[] zeile = reader.leseAusDatei();
      			this.bahnhof = new Bahnhof(zeile[0], zeile[1], Integer.parseInt(zeile[2]), Integer.parseInt(zeile[3]), zeile[4].split("_"));
      			
      			reader.schlisseDatei();
      	  
      			notifyObservers(); // einsetzten
	}
		
	public void schreibeBahnhoefeInCsvDatei() throws Exception{
		
		
			BufferedWriter aus 
				= new BufferedWriter(new FileWriter("BahnhoefeAusgabe.csv", true));
			aus.write(bahnhof.gibBahnhofZurueck(';'));
			aus.close();
   			
	}

	@Override
	public void addObserver(ObserverErmis obs) {
		observers.add(obs);
		
	}

	@Override
	public void removeObserver(ObserverErmis obs) {
		observers.remove(obs);
		
	}

	@Override
	public void notifyObservers() {
		
		for(ObserverErmis obs: observers) {
		obs.update();
		}
	}
	
}
