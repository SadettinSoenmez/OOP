package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

import fileCreatorsSoenmez.ConcreteCsvReaderProductSoenmez;
import fileCreatorsSoenmez.ConcreteReaderCreatorSoenmez;
import fileCreatorsSoenmez.ReaderProductSoenmez;
import gui.ObserveableVonSoenmez;
import gui.ObserverVonSoenmez;

public class StadtfuerungModel implements ObserveableVonSoenmez {
	private static StadtfuerungModel instance;
	private ArrayList<Stadtfuehrung> stadtfuehrungen;
	private ArrayList<ObserverVonSoenmez> observers = new ArrayList<>();
	
	private StadtfuerungModel() {
		this.stadtfuehrungen = new ArrayList<>();
	}
	
	public static StadtfuerungModel getInstance() {
		if (instance == null) {
			instance = new StadtfuerungModel();
		}
		
		return instance;
	}

	public ArrayList<Stadtfuehrung> getStadtfuehrungen() {
		return this.stadtfuehrungen;
	}
	
	public void addStadtfuehrung(Stadtfuehrung stadtfuehrung) {
		this.stadtfuehrungen.add(stadtfuehrung);
		this.notifyObserversVonSoenmez();
	}

	public void leseStadtfuehrungAusDatei(String typ) throws IOException {
		ConcreteReaderCreatorSoenmez creator = new ConcreteReaderCreatorSoenmez();
		ReaderProductSoenmez product = creator.factoryMethod(typ);
		String[] zeile = product.leseAusDatei();
		product.schliesseDatei();

		this.addStadtfuehrung(new Stadtfuehrung(zeile[0],
				Integer.parseInt(zeile[1]),
				zeile[2],
				Float.parseFloat(zeile[3]),
				zeile[4].split("_")));
		
		this.notifyObserversVonSoenmez();
	}

	public void schreibeStadtfuehrungenInCsvDatei() throws IOException {
		try (BufferedWriter aus = new BufferedWriter(new FileWriter("StadtfuehrungenAusgabe.csv", true))) {
			for (Stadtfuehrung s : this.stadtfuehrungen) {
				aus.write(s.gibStadtfuehrungZurueck(';'));
			}
		}
	}

	@Override
	public void addObserverVonSoenmez(ObserverVonSoenmez observer) {
		this.observers.add(observer);
	}

	@Override
	public void removeObserverVonSoenmez(ObserverVonSoenmez observer) {
		this.observers.remove(observer);
	}

	@Override
	public void notifyObserversVonSoenmez() {
		for (ObserverVonSoenmez observer : this.observers) {
			observer.updateVonSoenmez();
		}
	}
}
