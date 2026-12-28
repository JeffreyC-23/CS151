package observerHW4pt2;

import java.util.*;

import java.util.Observable;
	
public class  MyData extends  Observable {

	public void setMeasurements( ArrayList<Float> scores ) {
		// xxx your codes
        setChanged();              // xxx mark the state that has been changed
        notifyObservers(scores);    // xxx mark the state to be unchanged
	}
	
}
