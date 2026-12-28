package starter.strategy.comparator;

import java.util.* ;
public class CompareEmail extends Compare             {
	private boolean reverse;

    public CompareEmail(boolean reverse) {
        this.reverse = reverse;
    }

    @Override
    public int compare(User u1, User u2) {
        // Compare the emails
        int comparisonResult = u1.getEmail().compareTo(u2.getEmail());
        
        // If reverse is true, invert the result
        return reverse ? -comparisonResult : comparisonResult;
    }
}


