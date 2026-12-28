package observerHW4pt2;

import java.util.ArrayList;
import java.util.Observer;
import java.util.Observable;
	
public class AverageDisplay implements Observer, Display {
	ArrayList<Float> m_scores ;
	
	@Override
	public void update(Observable obs, Object arg) {
		// xxx your codes
		m_scores = (ArrayList<Float>) arg;
	}
	
    @Override
    public String toString() {
        // xxx your codes
        // xxx return "Average: xx.xxxxx"
    	float sum = 0; 
    	for (Float score : m_scores) {
    		sum += score;
    	}
    	float average = sum / m_scores.size();
    	
    	String newAverage = String.format("%.5f", average).replaceAll("0+$", "").replaceAll("\\.$", "");

        return "Average: " + newAverage;
    }

}
