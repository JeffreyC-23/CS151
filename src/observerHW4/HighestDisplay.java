package observerHW4;

// package headfirst.designpatterns.observer.course;

// import java.util.Observable;
// import java.util.Observer;
import java.util.ArrayList;
	
public class HighestDisplay implements Observer {
	ArrayList<Float> m_scores ;
	
	@Override
	public void update(Observable obs, Object arg) {
		// xxx your codes
		m_scores = (ArrayList<Float>) arg;
	}

    @Override
    public String toString() {
        // xxx your codes
        // xxx return "Highest: xx.x"
    	Float highScore = m_scores.get(0);
    	for (Float score : m_scores) {
    		if (score > highScore) {
    			highScore = score;
    		}
    	}
    	return String.format("Highest: %.1f", highScore);
    }
	
}
