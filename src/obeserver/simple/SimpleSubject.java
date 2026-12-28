package obeserver.simple;

import java.util.*;

public class SimpleSubject implements Subject {
	private List<Observer> observers;
	private int value = 0;
	
	public SimpleSubject() {
		// xxx your codes
		
		observers = new ArrayList<Observer>();
	}
	
	public void registerObserver(Observer o) {
		observers.add(o);// xxx your codes
		
	}
	
	public void removeObserver(Observer o) {
		observers.remove(o);// xxx your codes
	}
	
	public void notifyObservers() {
		for (Observer o : observers){// xxx your codes
			o.update(this.value);
		}
	}
	public void setValue(int value) {
		// xxx your codes
		this.value = value;
		notifyObservers();
	}
}
