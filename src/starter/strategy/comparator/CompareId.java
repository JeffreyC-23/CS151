package starter.strategy.comparator;

import java.util.* ;
public class CompareId extends Compare             {
	private boolean reverse;

    public CompareId(boolean reverse) {
        this.reverse = reverse;
    }

    @Override
    public int compare(User u1, User u2) {
        // Compare the emails
        int comparisonResult = Integer.compare(u1.getId() , u2.getId());
        
        // If reverse is true, invert the result
        return reverse ? -comparisonResult : comparisonResult;
    }

}

