package starter.strategy.comparator;

import java.util.* ;
public class CompareFirstName extends Compare             {
	private boolean reverse;

    public CompareFirstName(boolean reverse) {
        this.reverse = reverse;
    }

    @Override
    public int compare(User u1, User u2) {
        // Compare the emails
        int comparisonResult = u1.getFirstName().compareTo(u2.getFirstName());
        
        // If reverse is true, invert the result
        return reverse ? -comparisonResult : comparisonResult;
    }
}

