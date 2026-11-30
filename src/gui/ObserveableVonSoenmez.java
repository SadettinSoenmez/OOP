package gui;

public interface ObserveableVonSoenmez {
	void addObserverVonSoenmez(ObserverVonSoenmez observer);
	void removeObserverVonSoenmez(ObserverVonSoenmez observer);
	void notifyObserversVonSoenmez();
}
