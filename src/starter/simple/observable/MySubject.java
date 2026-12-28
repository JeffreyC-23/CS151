package starter.simple.observable;

import java.util.*;

public class MySubject extends ArrayList<Observer> implements Subject {
	private int value = 0;
	
	@Override
	public void registerObserver(Observer o) {
		// xxx your codes
		this.add(o);
	}
	
	@Override
	public void removeObserver(Observer o) {
		System.out.println ( "Remove " + o ) ;
		// xxx your codes
		this.remove(o);
		
	}
	
	@Override
	public void notifyObservers() {
		// xxx your codes
		for (Observer o : this){// xxx your codes
			o.update(this.value);
		}
	}

    @Override
    public String toString () {
        String name = this.getClass().getSimpleName();
        return  name ;
    }


	
	public void setValue(int value) { // when subject changes the state
		System.out.println ( this + " has value set to " + value ) ;
		// xxx your codes
		this.value = value;
		notifyObservers();
	}
}
