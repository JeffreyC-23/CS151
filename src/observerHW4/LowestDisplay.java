package observerHW4;

// package headfirst.designpatterns.observer.course;

// import java.util.Observable;
// import java.util.Observer;
import java.util.ArrayList;
	
public class LowestDisplay implements Observer {
	ArrayList<Float> m_scores ;
	
	@Override
	public void update(Observable obs, Object arg) {
		// xxx your codes
		m_scores = (ArrayList<Float>) arg;
	}

    @Override
    public String toString() {
        // xxx return "Lowest: 99.2"
    	Float lowestScore = m_scores.get(0);
    	for (Float score : m_scores) {
    		if (score < lowestScore) {
    			lowestScore = score;
    		}
    	}
    	

        // Return the lowest score formatted as a string
        return String.format("Lowest: %.1f", lowestScore);
    }
	
}
