package ownUtil;

public interface ObservableErmis {
	public  void addObserver(ObserverErmis obs);
	public void removeObserver (ObserverErmis obs);
	public void notifyObservers();
}
