package observerHW4;

import java.util.*;
	
public class  MyData extends ArrayList<Observer> implements   Observable {
	boolean m_haveChanged = false;

	public void setChanged () {
		m_haveChanged = true;
	}

	public boolean hasChanged () {
		return m_haveChanged ;
	}

	@Override
    public void addObserver(Observer o) {
		// xxx your code
		this.add(o);
	
    }

	@Override
    public void deleteObserver(Observer o) {
		// xxx your code
		this.remove(o);
    }

	@Override
    public void notifyObservers( Object args) {
		// xxx your code
		if(hasChanged()) {
			for (Observer observer :this) {
				observer.update(this, args);
			}
			m_haveChanged = false;
		}
    }

	@Override
    public int countObservers() {
		// xxx your code
		return this.size();
    }

	public void setMeasurements( ArrayList<Float> scores ) {
		// xxx your codes
		setChanged();
		notifyObservers(scores);
	}
	
}
